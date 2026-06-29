package Ecommerce_Platform_Search_Function;


public class SearchApplication {

    public static void main(String[] args) {

        SearchService service = new SearchService();

        System.out.println("Linear Search");

        Product product1 = service.linearSearch("Phone");

        if (product1 != null)
            System.out.println(product1);
        else
            System.out.println("Product not found");

        System.out.println();

        System.out.println("Binary Search");

        Product product2 = service.binarySearch("Phone");

        if (product2 != null)
            System.out.println(product2);
        else
            System.out.println("Product not found");

    }

}