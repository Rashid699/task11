package LibraryCatalogue;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LibraryCatalogue {

    private Scanner input = new Scanner(System.in);

    // One List can store both Book and Magazine
    private List<LibraryItem> catalogue = new ArrayList<>();

    public static void main(String[] args) {
        LibraryCatalogue library = new LibraryCatalogue();
        library.testFirstBook();
        library.run();
    }

    // Step 7: Create one Book, use setters, and print it
    public void testFirstBook() {

        Book book = new Book();

        book.setTitle("Java Programming");
        book.setAuthor("John Smith");
        book.setPages(300);

        book.printAllInfo();

        // Step 8: Add the Book to the catalogue
        catalogue.add(book);
    }

    // Step 9: Add a Book
    public Book addBook() {

        Book book = new Book();

        System.out.print("Enter book title: ");
        String title = input.nextLine();
        book.setTitle(title);

        System.out.print("Enter author: ");
        String author = input.nextLine();
        book.setAuthor(author);

        System.out.print("Enter number of pages: ");
        int pages = input.nextInt();
        input.nextLine();
        book.setPages(pages);

        return book;
    }

    // Step 9: Add a Magazine
    public Magazine addMagazine() {

        Magazine magazine = new Magazine();

        System.out.print("Enter magazine name: ");
        String name = input.nextLine();
        magazine.setName(name);

        System.out.print("Enter issue number: ");
        int issueNumber = input.nextInt();
        input.nextLine();
        magazine.setIssueNumber(issueNumber);

        System.out.print("Enter month: ");
        String month = input.nextLine();
        magazine.setMonth(month);

        return magazine;
    }

    // Step 10: Menu
    public void run() {

        boolean exit = false;

        while (exit == false) {

            System.out.println();
            System.out.println("===== LIBRARY MENU =====");
            System.out.println("1. Add Book");
            System.out.println("2. Add Magazine");
            System.out.println("3. Print All");
            System.out.println("4. Count Items");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    catalogue.add(addBook());
                    System.out.println("Book added successfully.");
                    break;

                case 2:
                    catalogue.add(addMagazine());
                    System.out.println("Magazine added successfully.");
                    break;

                case 3:
                    printAll();
                    break;

                case 4:
                    System.out.println("Total items: " + catalogue.size());
                    break;

                case 5:
                    exit = true;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // Step 12: Print every item
    public void printAll() {

        if (catalogue.isEmpty()) {
            System.out.println("Catalogue is empty.");
            return;
        }

        System.out.println();
        System.out.println("===== ALL LIBRARY ITEMS =====");

        for (LibraryItem item : catalogue) {
            item.printAllInfo();
            System.out.println();
        }
    }
}


