package Library_Management_System;

public class LibraryApplication {

    public static void main(String[] args) {

        LibraryService service = new LibraryService();

        System.out.println("===== Linear Search =====");

        Book book1 = service.linearSearch("Java");

        if (book1 != null)
            System.out.println(book1);
        else
            System.out.println("Book Not Found");

        System.out.println();

        System.out.println("===== Binary Search =====");

        Book book2 = service.binarySearch("Java");

        if (book2 != null)
            System.out.println(book2);
        else
            System.out.println("Book Not Found");

    }

}