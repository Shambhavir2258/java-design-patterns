interface paymentService {

}

public class ParkingLotDemo {

}

class ParkingLot{
    private list<Level> levels;
    private list<EntryGate> entryGates;
    private list<ExitGate> exitGates;
    Map <String, slots> parkedVehicles;

    SlotAssignmentStrategy slot_strategy;
    public synchronized Slot parkVehicle(Vehicle vehicle){
        Slot slot = slot_strategy(levels, vehicle.type);
        if(slot != null){
            slot.parkVehicle(vehicle);
            map.put(vehicle.licensePlateNumber, vehicle);
            return true;
        }else{
            return false;
            
        }
        
    }
    public synchronized boolean releaseSlot(){
        if(slot != null){
            slot.release();
        }else{
            return false;
        }
        return true;

    }

}

class Level{
    List<slot> slots;

}
enum VehicleType{
    SMALL, MEDIUM, LARGE
}
class Slot{
    String id;
    Vehicle vehicle;
    VehicleType type;
    boolean isFree = true;

    void parkVehicle(Vehicle vehicle){
        this.vehicle = vehicle;
        isFree = false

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
    Map <ticketId, ticket> tickets;
    void registerVehicle(){
        Vehicle vehicle = new Vehicle();  // factory design pattern
        boolean success = parkingLotManager.parkVehicle(vehicle);
        if(success){
            Ticket ticket = new Ticket(vehicle);
            tickets.put(ticketId, ticket);
        }
    }
}

class ExitGate {
    String id;
    ParkingLot parkingLotManager;

}

interface FeesCalculationSrategy{

}

class SlotAssignmentStrategy {
    Slot getSlot(List<Level> levels, VehicleType type){

    } 

}
class FirstAvailableStrategy implements SlotAssignmentStrategy{
    Slot getSlot(List<Level> levels, VehicleType type){
        for(level:levels){
            for(slot:level.getSlots()){
                // check vailablle and vehicle type
            }
        }

    } 

}

class Ticket {
    id;
    vehicle;
    Time entryTime;

}