import java.util.Map;
import java.util.HashMap;

public class Inventory {
    private Map<Integer, Product> products = new HashMap<>();

    public void addProduct(int aisle, Product product) {
        products.put(aisle, product);
    }

    public Product getProductAt(int aisle) {
        return products.get(aisle);
    }

    public boolean checkIfProductAvailable(int aisle) {
        Product p = products.get(aisle);
        return p != null && p.getQuantity() > 0;
    }

    public void deductProductCount(int aisle) {
        Product p = products.get(aisle);
        p.setQuantity(p.getQuantity() - 1);
    }
}