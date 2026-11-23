public class NoCoinState implements State{
    VendingMachine vendingMachine;

    public NoCoinState(VendingMachine vendingMachine){
        this.vendingMachine = vendingMachine; 
    }

    public void insertCoin(double amount){
        vendingMachine.setAmount(amount);
        vendingMachine.setCurVendingMachineState(vendingMachine.getHasCoinState());

    }
    public void selectItem(int aisleNumber){
        throw new IllegalStateException("No coin inserted");
    }
    public void dispense(int aisleNumber){
        throw new IllegalStateException("insert coin");
    }


     
}