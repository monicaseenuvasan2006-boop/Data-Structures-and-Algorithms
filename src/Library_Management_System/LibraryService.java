package Library_Management_System;

public class LibraryService {

    // Unsorted array for Linear Search
    Book[] linearBooks = {

            new Book(103, "Python", "Mark"),
            new Book(101, "Java", "James"),
            new Book(105, "C++", "Bjarne"),
            new Book(102, "Data Structures", "Narasimha Karumanchi"),
            new Book(104, "Operating Systems", "Galvin")

    };

    // Sorted array for Binary Search 
    Book[] binaryBooks = {

            new Book(105, "C++", "Bjarne"),
            new Book(102, "Data Structures", "Narasimha Karumanchi"),
            new Book(101, "Java", "James"),
            new Book(104, "Operating Systems", "Galvin"),
            new Book(103, "Python", "Mark")

    };

    // Linear Search
    public Book linearSearch(String title) {

        for (Book book : linearBooks) {

            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }

        }

        return null;
    }

    // Binary Search
    public Book binarySearch(String title) {

        int low = 0;
        int high = binaryBooks.length - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            int result = binaryBooks[mid].getTitle().compareToIgnoreCase(title);//y we use becoz equals will return true r false alone but it will return int 

            if (result == 0) {
                return binaryBooks[mid];
            } else if (result < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }

        }

        return null;
    }
}