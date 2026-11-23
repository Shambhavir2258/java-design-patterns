public class HasCoinState implements State {
     VendingMachine vendingMachine;

     public HasCoinState(VendingMachine vendingMachine){
        this.vendingMachine = vendingMachine;
     }

     public void insertCoin(double amount){
        vendingMachine.setAmount(vendingMachine.getAmount() + amount);
     }
     public void dispense(int aisleNumber) {
         throw new IllegalStateException("Select item first");
      }

     public void selectItem(int aisleNumber){
        Inventory inventory = vendingMachine.getInventory();
        Product product = inventory.getProductAt(aisleNumber);

        if(!vendingMachine.hasSufficientAmount(product.getPrice())){
            throw new IllegalStateException("Insufficient amount");
        }
        if (!inventory.checkIfProductAvailable(aisleNumber)) {
            throw new IllegalStateException("product not available");
         }
        vendingMachine.setCurVendingMachineState(vendingMachine.getDispenseState());

     }
}