package InventoryManagementSystem;

import java.util.HashMap;
import java.util.Map;

public class InventoryService {
    private HashMap<Integer, Product> inventory = new HashMap<>();
    
    public void addProduct(Product pro) {
    	inventory.put(pro.getProductId(), pro);
    }
    
    public Product searchProduct(int productId) {
        return inventory.get(productId);
    }
    
    public Product searchProductByName(String productName) {
        for (Product product : inventory.values()) {
            if (product.getProductName().equalsIgnoreCase(productName)) {
                return product;
            }
        }
        return null;
    }
    
    public void deleteProduct(int productId) {
     	inventory.remove(productId);
    }
    
    public void deleteProduct(Product product) {
        inventory.remove(product.getProductId());
    }
    
    public void updateProduct(Product product) {
        if (inventory.containsKey(product.getProductId())) {
            inventory.put(product.getProductId(), product);
        } else {
            System.out.println("Product not found.");
        }
    }
    
    public void displayProducts() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }

        for (Product product : inventory.values()) {
            System.out.println(product);
        }
    }


}
