
public class DispenseState implements State{
    VendingMachine vendingMachine;

    public DispenseState(VendingMachine vendingMachine){
        this.vendingMachine = vendingMachine;
    }

    public void insertCoin(double amount){
        throw new IllegalStateException("Product getting dispensed");
    }
    
    public void selectItem(int aisleNumber){
        throw new IllegalStateException("Product getting dispensed");
    }
    @Override
    public void dispense(int aisleNumber) {
        Inventory inventory = vendingMachine.getInventory();

        if (!inventory.checkIfProductAvailable(aisleNumber)) {
            throw new IllegalStateException("Product unavailable");
        }

        Product product = inventory.getProductAt(aisleNumber);

        if (!vendingMachine.hasSufficientAmount(product.getPrice())) {
            throw new IllegalStateException("Insufficient amount");
        }

        inventory.deductProductCount(aisleNumber);

        double change = vendingMachine.getAmount() - product.getPrice();

        System.out.println("Dispensed product: " + product.getId());
        System.out.println("Change returned: " + change);

        vendingMachine.setAmount(0);
        vendingMachine.setCurVendingMachineState(
            vendingMachine.getNoCoinState()
        );
    }
}