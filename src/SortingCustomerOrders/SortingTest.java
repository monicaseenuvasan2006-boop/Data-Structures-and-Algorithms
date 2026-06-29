package SortingCustomerOrders;

public class SortingTest {
public static void main(String[] args) {
	SortingService service = new SortingService();

    System.out.println("Before Sorting\n");
    service.displayOrders();

    service.bubbleSort();

    System.out.println("\nAfter Bubble Sort\n");
    service.displayOrders();
    
    SortingService quickService = new SortingService();

    System.out.println("Before Sorting\n");

    quickService.displayOrders();

    quickService.quickSort(0, quickService.getSize() - 1);

    System.out.println("\nAfter Quick Sort");

    quickService.displayOrders();
    
    
}
}
