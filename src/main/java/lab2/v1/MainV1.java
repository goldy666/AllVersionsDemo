package lab2.v1;

public class MainV1 {
    public static void main(String[] args) {
        try {
            String fileName = "library-v1.ser";

            Author rowling = new Author("Joanne", "Rowling");
            Author tolkien = new Author("John", "Tolkien");

            Book book1 = new Book("Harry Potter and the Philosopher's Stone", rowling, 1997);
            Book book2 = new Book("The Hobbit", tolkien, 1937);
            Book book3 = new Book("The Lord of the Rings", tolkien, 1954);

            Reader reader1 = new Reader(1, "Ivan Petrenko");
            Reader reader2 = new Reader(2, "Anna Shevchenko");

            Library library = new Library("Karazin University Library");
            library.addBook(book1);
            library.addBook(book2);
            library.addBook(book3);
            library.addReader(reader1);
            library.addReader(reader2);

            library.issueBook(book1, reader1);
            library.issueBook(book2, reader2);

            System.out.println("===== CURRENT LIBRARY STATE =====");
            System.out.println(library);

            library.saveToFile(fileName);
            System.out.println("\nSystem was serialized to file: " + fileName);

            Library restoredLibrary = Library.loadFromFile(fileName);
            System.out.println("\n===== RESTORED LIBRARY STATE =====");
            System.out.println(restoredLibrary);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
