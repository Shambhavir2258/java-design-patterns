import java.util.UUID;
import java.util.*;
import java.time.*;

interface PaymentService {
    boolean isPaymentDone(int fees);
}
class upi implements PaymentService{
    public boolean isPaymentDone(int fees){
        return fees >= 0;
    }
}

public class ParkingLotDemo {

    public static void main(String[] args){

        // 1. Create parking slots
        List<Slot> slots1 = new ArrayList<>();

        slots1.add(new Slot("S1", VehicleType.SMALL));
        slots1.add(new Slot("S2", VehicleType.MEDIUM));
        slots1.add(new Slot("S3", VehicleType.LARGE));

        List<Slot> slots2 = new ArrayList<>();

        slots2.add(new Slot("S4", VehicleType.SMALL));
        slots2.add(new Slot("S5", VehicleType.MEDIUM));
        slots2.add(new Slot("S6", VehicleType.LARGE));

        // 2. Create levels
        Level level1 = new Level(slots1);
        Level level2 = new Level(slots2);

        List<Level> levels = new ArrayList<>();
        levels.add(level1);
        levels.add(level2);

        // 3. Initialize ParkingLot
        ParkingLot parkingLot = new ParkingLot(
            levels, new FirstAvailableStrategy()
        );

        // 4. Register entry and exit gates
        parkingLot.registerEntryGates(2);

        parkingLot.registerExitGates(
            2, new CalulateFees(), new upi()
        );

        // 5. Retrieve gates
        EntryGate entryGate = parkingLot.getEntryGates().get(0);
        ExitGate exitGate = parkingLot.getExitGates().get(0);

        // 6. Park vehicles
        Ticket ticket1 = entryGate.registerVehicle(
            VehicleType.MEDIUM, "KA01AB1234"
        );

        Ticket ticket2 = entryGate.registerVehicle(
            VehicleType.MEDIUM, "KA02AB5678"
        );

        if(ticket1 != null){
            System.out.println("Car 1 parked at: " + ticket1.slot.id);
            System.out.println("Ticket ID: " + ticket1.id);
        }

        if(ticket2 != null){
            System.out.println("Car 2 parked at: " + ticket2.slot.id);
        }

        // 7. Test parking unavailable
        Ticket ticket3 = entryGate.registerVehicle(
            VehicleType.MEDIUM, "KA03AB9012"
        );

        if(ticket3 == null){
            System.out.println("No available slot for Car 3");
        }

        // 8. Release Car 1
        if(ticket1 != null){

            // Simulate two hours of parking
            ticket1.entryTime = LocalDateTime.now().minusHours(2);

            exitGate.releaseVehicle(ticket1.id);

            System.out.println(
                "Slot S2 is free: " + ticket1.slot.isFree()
            );

            System.out.println(
                "Ticket removed: " +
                (parkingLot.getTicket(ticket1.id) == null)
            );
        }

        // 9. Try parking Car 3 again
        ticket3 = entryGate.registerVehicle(
            VehicleType.MEDIUM, "KA03AB9012"
        );

        if(ticket3 != null){
            System.out.println(
                "Car 3 parked at: " + ticket3.slot.id
            );
        }
    }
}

class ParkingLot{
    private List<Level> levels;
    private List<EntryGate> entryGates;
    private List<ExitGate> exitGates;
    Map <String, Slot> parkedVehicles = new HashMap<>();
    Map<String, Ticket> tickets = new HashMap<>();

    SlotAssignmentStrategy slot_strategy;
    public ParkingLot(List<Level> levels, 
                  SlotAssignmentStrategy slot_strategy){

        this.levels = levels;
        this.slot_strategy = slot_strategy;
        this.entryGates = new ArrayList<>();
        this.exitGates = new ArrayList<>();
    }
    public void registerEntryGates(int count){
        for(int i = 0; i < count; i++){
            EntryGate entryGate = new EntryGate("ENTRY-" + i, this);
            entryGates.add(entryGate);
        }
    }
    public void registerExitGates(
        int count,
        FeesCalculationSrategy feesStrategy,
        PaymentService payment){

        for(int i = 0; i < count; i++){
            ExitGate exitGate = new ExitGate(
                "EXIT-" + i, this, feesStrategy, payment
            );

            exitGates.add(exitGate);
        }
    }
    public Ticket getTicket(String ticketId){
        return tickets.get(ticketId);
    }
    public void releaseTicket(String ticketId){
        tickets.remove(ticketId);
    }
    public synchronized Slot parkVehicle(Vehicle vehicle){
        Slot slot = slot_strategy.getSlot(levels, vehicle.getType());
        if(slot != null){
            slot.parkVehicle(vehicle);
            parkedVehicles.put(vehicle.getLicensePlateNumber(), slot);
            return slot;
        }else{
            return null;
            
        }        
    }
    public synchronized Ticket assignTicket(Vehicle vehicle, Slot slot){
        Ticket ticket = new Ticket(vehicle, slot);
        tickets.put(ticket.id, ticket);
        return ticket;
    }
    public synchronized boolean releaseSlot(Vehicle vehicle){
        Slot slot = parkedVehicles.get(vehicle.getLicensePlateNumber());
        if(slot != null){
            slot.releaseSlot();
            parkedVehicles.remove(vehicle.getLicensePlateNumber());
        }else{
            return false;
        }
        return true;

    }
    public List<EntryGate> getEntryGates(){
        return entryGates;
    }

    public List<ExitGate> getExitGates(){
        return exitGates;
    }

}

class Level{
    List<Slot> slots;
    // Level()
    Level(List<Slot> slots){
        this.slots=slots;
    }
    public List<Slot> getSlots(){
        return slots;
    }

}
enum VehicleType{
    SMALL, MEDIUM, LARGE
}
class Slot{
    String id;
    Vehicle vehicle;
    VehicleType type;
    boolean isFree = true;
    Slot(String id, VehicleType type){
        this.id = id;
        this.vehicle = null;
        this.type = type;
    }

    void parkVehicle(Vehicle vehicle){
        this.vehicle = vehicle;
        isFree = false;

    }
    void releaseSlot(){
        this.vehicle = null;
        isFree = true;
        
    }
    boolean isFree(){
        return isFree;
    }
}

class EntryGate{
    String id;
    ParkingLot parkingLotManager;
    EntryGate(String id, ParkingLot parkingLotManager){
        this.id = id;
        this.parkingLotManager=parkingLotManager;

    }
    Ticket registerVehicle(VehicleType type, String licensePlate){
        Vehicle vehicle = VehicleFactory.createVehicle(type, licensePlate);

        Slot slot = parkingLotManager.parkVehicle(vehicle);

        if(slot != null){
            Ticket ticket = parkingLotManager.assignTicket(vehicle, slot);
            return ticket;
        }

        return null;
    }
}

class ExitGate {
    String id;
    ParkingLot parkingLotManager;
    FeesCalculationSrategy feesStrategy;
    PaymentService payment;
    ExitGate(String id, ParkingLot parkingLotManager, FeesCalculationSrategy feesStrategy, PaymentService payment){
        this.id = id;
        this.parkingLotManager=parkingLotManager;
        this.feesStrategy=feesStrategy;
        this.payment=payment;
    }
    
    void releaseVehicle(String ticketId){

        Ticket ticket = parkingLotManager.getTicket(ticketId);

        if(ticket == null){
            System.out.println("Invalid ticket");
            return;
        }

        int fees = feesStrategy.calculate(ticket);

        if(payment.isPaymentDone(fees)){
            boolean released =
                parkingLotManager.releaseSlot(ticket.vehicle);

            if(released){
                parkingLotManager.releaseTicket(ticketId);
            }
        }
    }


}

interface FeesCalculationSrategy{
   int calculate(Ticket ticket);
}

class CalulateFees implements FeesCalculationSrategy{
    @Override
    public int calculate(Ticket ticket){
           long seconds = Duration.between(ticket.entryTime, LocalDateTime.now()).toSeconds();

            long hours = (seconds + 3599) / 3600;
            // cost 50-truck 30-car 10-bike
            if(ticket.vehicle.getType() == VehicleType.SMALL){
                return (int) hours * 10;
            }else if(ticket.vehicle.getType() == VehicleType.MEDIUM){
                return (int) hours * 30;
            }else if(ticket.vehicle.getType() == VehicleType.LARGE){
                return (int) hours * 50;
            }

            throw new IllegalArgumentException("Invalid vehicle type");
    }
}


interface SlotAssignmentStrategy {
    Slot getSlot(List<Level> levels, VehicleType type);
}

class FirstAvailableStrategy implements SlotAssignmentStrategy{
   public Slot getSlot(List<Level> levels, VehicleType type){
        for(Level level:levels){
            for(Slot slot:level.getSlots()){
                if(slot.isFree() && slot.type==type){
                    return slot;              
            }
        }
    }
       return null; 
}
}

class Ticket {
    String id;
    Vehicle vehicle;
    LocalDateTime entryTime;
    Slot slot;

    Ticket( Vehicle vehicle, Slot slot){
        this.id = UUID.randomUUID().toString();
        this.vehicle = vehicle;
        this.entryTime = LocalDateTime.now();
        this.slot = slot;
    }

}

interface Vehicle {
    String getLicensePlateNumber();
    VehicleType getType();
}

class Car implements Vehicle{
    String licensePlateNumber;
    Car(String licensePlateNumber){
        this.licensePlateNumber = licensePlateNumber;
    }
    public String getLicensePlateNumber(){
        return licensePlateNumber;
    }
    public VehicleType getType(){
        return VehicleType.MEDIUM;
    }
}

class Bike implements Vehicle{
    String licensePlateNumber;
    Bike(String licensePlateNumber){
        this.licensePlateNumber = licensePlateNumber;
    }
    public String getLicensePlateNumber(){
        return licensePlateNumber;
    }
    public VehicleType getType(){
        return VehicleType.SMALL;
    }
}

class Truck implements Vehicle{
    String licensePlateNumber;
    Truck(String licensePlateNumber){
        this.licensePlateNumber = licensePlateNumber;
    }
    public String getLicensePlateNumber(){
        return licensePlateNumber;
    }
    public VehicleType getType(){
        return VehicleType.LARGE;
    }
}

class VehicleFactory {
    public static Vehicle createVehicle( VehicleType type, String licensePlate) {
        if(type == VehicleType.SMALL){
            return new Bike(licensePlate);
        }else if(type == VehicleType.MEDIUM){
            return new Car(licensePlate);
        }else if (type == VehicleType.LARGE){
            return new Truck(licensePlate);
        }

        throw new IllegalArgumentException("Invalid vehicle type");
    }
}