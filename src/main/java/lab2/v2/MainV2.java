package lab2.v2;

public class MainV2 {
    public static void main(String[] args) {
        try {
            String fileName = "library-v2.ser";

            Library library = new Library("Library V2");

            Author author = new Author("George", "Orwell");
            Book book = new Book("1984", author, 1949);
            Reader reader = new Reader(1, "Oleh Bondarenko");

            library.addBook(book);
            library.addReader(reader);
            library.issueBook(book, reader);

            System.out.println("===== V2 CURRENT STATE =====");
            System.out.println(library);

            library.saveToFile(fileName);

            Library restored = Library.loadFromFile(fileName);
            System.out.println("\n===== V2 RESTORED STATE =====");
            System.out.println(restored);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
