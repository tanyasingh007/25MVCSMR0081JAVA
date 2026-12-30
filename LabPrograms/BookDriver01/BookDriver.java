package LabPrograms.BookDriver01;

class Book {

    //Instance Variables
    int bookId;
    String bookName;
    String author;
    double price;

    // 1. Default Constructor
    Book() {
        bookId = 101;
        bookName = "The Housemaid";
        author = "Frieda ";
        price = 245.0;
    }

    // 2. Parameterized Constructor (4 Parameters)
    Book(int bookId, String bookName, String author, double price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }

    // 3. Overload Constructor (2 Parameters)
    Book(int bookId, String bookName) {

        this.bookId = bookId;
        this.bookName = bookName;
        this.author = "Not Assigned";
        this.price = 0.0;

    }

    // 4. Overload Constructor (3 Parameters)
    Book(int bookId, String bookName, String author) {

        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = 0.0;
    }

    //Display Method
    void display() {
        System.out.println("Book ID   : " + bookId);
        System.out.println("Book Name : " + bookName);
        System.out.println("Author    : " + author);
        System.out.println("Price     : " + price);
        System.out.println("-----------------------");
    }


}


public class BookDriver {
    static void main(String[] args) {
        // 1. Calling Default Constructor
        Book b1 = new Book();
        Book b2 = new Book(102, "Java Programming", "James Gosling", 650.50);
        Book b3 = new Book(103, "Java Programming");
        Book b4 = new Book(104, "Effective Java", "Joshua Bloch");

        //Display Objects
        b1.display();
        b2.display();
        b3.display();
        b4.display();
    }

}
