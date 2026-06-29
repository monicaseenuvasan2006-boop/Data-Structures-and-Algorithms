package InventoryManagementSystem;

public class InventoryApplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		InventoryService service = new InventoryService();
		service.addProduct(new Product(101, "Laptop", 10, 55000));
	    service.addProduct(new Product(102, "Mouse", 25, 500));
	    service.addProduct(new Product(103, "Keyboard", 15, 1200));

	    service.displayProducts();

	    Product search = service.searchProduct(102);

	    if (search != null)
	        System.out.println(search);
	    else
	        System.out.println("Product not found");
	    

	    service.updateProduct(new Product(102, "Mouse", 40, 500));
	    
	    service.displayProducts();

	    service.deleteProduct(103);
	    
	    service.displayProducts();

	}

}
