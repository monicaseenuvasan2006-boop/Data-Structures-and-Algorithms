package Ecommerce_Platform_Search_Function;

public class SearchService {

    // Unsorted array for Linear Search
    Product[] linearProducts = {

            new Product(103, "Mouse", "Electronics"),
            new Product(101, "Laptop", "Electronics"),
            new Product(105, "Speaker", "Electronics"),
            new Product(102, "Keyboard", "Electronics"),
            new Product(104, "Phone", "Electronics")

    };

    // Sorted array for Binary Search
    Product[] binaryProducts = {

            new Product(102, "Keyboard", "Electronics"),
            new Product(101, "Laptop", "Electronics"),
            new Product(103, "Mouse", "Electronics"),
            new Product(104, "Phone", "Electronics"),
            new Product(105, "Speaker", "Electronics")

    };

    // Linear Search
    public Product linearSearch(String productName) {

        for (Product product : linearProducts) {

            if (product.getProductName().equalsIgnoreCase(productName)) {
                return product;
            }

        }

        return null;
    }

    // Binary Search
    public Product binarySearch(String productName) {

        int low = 0;
        int high = binaryProducts.length - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            int result = binaryProducts[mid].getProductName().compareToIgnoreCase(productName);//equalsIgnoreCase() only tells us whether two strings are equal or not.
            // compareToIgnoreCase() tells  whether the target is before, after, or equal to the middle element.so that y v use it here

            if (result == 0) {
                return binaryProducts[mid];
            } else if (result < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }

        }

        return null;
    }

}