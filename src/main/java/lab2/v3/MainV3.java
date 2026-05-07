package lab2.v3;

public class MainV3 {
    public static void main(String[] args) {
        try {
            String fileName = "library-v3.ser";

            Library library = new Library("Library V3");

            Author author = new Author("Ray", "Bradbury");
            Book book = new Book("Fahrenheit 451", author, 1953);
            Reader reader = new Reader(1, "Nazar Kovalenko");

            library.addBook(book);
            library.addReader(reader);
            library.issueBook(book, reader);

            System.out.println("===== V3 CURRENT STATE =====");
            System.out.println(library);

            library.saveToFile(fileName);

            Library restored = Library.loadFromFile(fileName);
            System.out.println("\n===== V3 RESTORED STATE =====");
            System.out.println(restored);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
