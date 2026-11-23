public class Main {
    public static void main(String[] args) {

        Product coke = new Product(101, 40.0, 5);
        Product chips = new Product(102, 20.0, 10);

        Inventory inventory = new Inventory();

        inventory.addProduct(1, coke);
        inventory.addProduct(2, chips);

        VendingMachine vendingMachine = new VendingMachine(inventory);

        vendingMachine.insertCoin(50);
        vendingMachine.selectItem(1);
        vendingMachine.dispense(1);
    }
}