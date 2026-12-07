import java.util.Scanner;

class Book {
    private String title;
    private String author;
    private boolean issued;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.issued = false;
    }

    void issueBook() {
        if (!issued) {
            issued = true;
            System.out.println("Book issued successfully.");
        } else {
            System.out.println("Book is already issued.");
        }
    }

    void returnBook() {
        if (issued) {
            issued = false;
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("Book was not issued.");
        }
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Status: " + (issued ? "Issued" : "Available"));
    }
}

public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter book title: ");
        String title = sc.nextLine();
        System.out.print("Enter author name: ");
        String author = sc.nextLine();

        Book book = new Book(title, author);
        int choice;
        do {
            System.out.println("1. Display  2. Issue  3. Return  0. Exit");
            choice = sc.nextInt();
            switch (choice) {
                case 1: book.display(); break;
                case 2: book.issueBook(); break;
                case 3: book.returnBook(); break;
                case 0: System.out.println("Thank you."); break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 0);
        sc.close();
    }
}
