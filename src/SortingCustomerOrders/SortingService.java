package SortingCustomerOrders;

public class SortingService {
	private Order[] orders = {

		    new Order(101, "Monii", 2500),
		    new Order(102, "Rahul", 1200),
		    new Order(103, "Priya", 5000),
		    new Order(104, "Arun", 1800),
		    new Order(105, "Kavi", 3200)

		};
	public int getSize() {
	    return orders.length;
	}
	public void bubbleSort() {

	    for (int i = 0; i < orders.length - 1; i++) {

	        for (int j = 0; j < orders.length - 1 - i; j++) {

	            if (orders[j].getTotalPrice() > orders[j + 1].getTotalPrice()) {

	                Order temp = orders[j];
	                orders[j] = orders[j + 1];
	                orders[j + 1] = temp;

	            }

	        }

	    }

	}
	
	public void quickSort(int low, int high) {

        if (low < high) {

            int pivotIndex = partition(low, high);

            quickSort(low, pivotIndex - 1);
            quickSort(pivotIndex + 1, high);

        }

    }

    // Partition Method
    private int partition(int low, int high) {

        double pivot = orders[high].getTotalPrice();

        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (orders[j].getTotalPrice() < pivot) {

                i++;

                Order temp = orders[i];
                orders[i] = orders[j];
                orders[j] = temp;

            }

        }

        Order temp = orders[i + 1];
        orders[i + 1] = orders[high];
        orders[high] = temp;

        return i + 1;

    }
    
	public void displayOrders() {
		for(Order o:orders)
			System.out.println(o);
	}

}
