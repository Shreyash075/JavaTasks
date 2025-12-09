package session2;

import java.util.Scanner;

public class Book {

    private String title;
    private String author;

    // Constructor to initialize fields
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

      // Getter for title
    public String getTitle() {
        return title;
    }

    // Setter for title
    public void setTitle(String title) {
        this.title = title;
    }


    // Method to display book information
    public void displayInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }

    // Main method for testing
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Book book = new Book("The Great Gatsby", "F. Scott Fitzgerald");
        book.displayInfo();
        System.out.println("Book Title : "+book.getTitle());
        System.out.println("Enter the title you want to set :");
        String newTitle= sc.nextLine();
        book.setTitle(newTitle);
        System.out.println("The new title is :"+book.getTitle());
    }
}

