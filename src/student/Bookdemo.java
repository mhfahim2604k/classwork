package student;
class Book {
    String title, author;
    Book() { // no-arg constructor
        this("Untitled", "Unknown");
    }
    Book(String title) { // parameterised (1 arg)
        this(title, "Unknown");
    }
    Book(String title, String author) { // parameterised (2 args)
        this.title = title;
        this.author = author;
    }
}
// new Book(); new Book("Java"); new Book("Java", "Schildt");


public class Bookdemo {
    public static void main(String[] args) {
        Book book = new Book();
    }
}
