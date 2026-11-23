public class VendingMachine {

    private Inventory inventory;
    private double amount;

    private State noCoinState;
    private State hasCoinState;
    private State dispenseState;

    private State curVendingMachineState;

    public VendingMachine(Inventory inventory) {
        this.inventory = inventory;
        this.amount = 0;

        this.noCoinState = new NoCoinState(this);
        this.hasCoinState = new HasCoinState(this);
        this.dispenseState = new DispenseState(this);

        this.curVendingMachineState = noCoinState;
    }

    public void insertCoin(double amount) {
        curVendingMachineState.insertCoin(amount);
    }

    public void selectItem(int aisleNumber) {
        curVendingMachineState.selectItem(aisleNumber);
    }

    public void dispense(int aisleNumber) {
        curVendingMachineState.dispense(aisleNumber);
    }

    public Inventory getInventory() {
        return inventory;
    }

    public double getAmount() {
        return amount;
    }

    public State getNoCoinState() {
        return noCoinState;
    }

    public State getHasCoinState() {
        return hasCoinState;
    }

    public State getDispenseState() {
        return dispenseState;
    }
    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setCurVendingMachineState(State state) {
        this.curVendingMachineState = state;
    }

    public boolean hasSufficientAmount(double price) {
        return amount >= price;
    }
}