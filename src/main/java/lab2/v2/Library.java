package lab2.v2;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Library implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private Bookcase bookcase;
    private transient List<Reader> readers;
    private transient List<Rental> rentals;

    public Library() {
        this("Unnamed library");
    }

    public Library(String name) {
        this.name = name;
        this.bookcase = new Bookcase("Main bookcase");
        this.readers = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    public void addBook(Book book) {
        bookcase.addBook(book);
    }

    public void addReader(Reader reader) {
        readers.add(reader);
    }

    public void issueBook(Book book, Reader reader) {
        if (!book.isAvailable()) {
            throw new IllegalStateException("Book is already borrowed: " + book.getTitle());
        }

        book.markBorrowed();
        reader.borrowBook(book);
        rentals.add(new Rental(reader, book, LocalDate.now(), null));
    }

    public void saveToFile(String fileName) throws IOException {
        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(fileName))) {
            output.writeObject(this);
        }
    }

    public static Library loadFromFile(String fileName) throws IOException, ClassNotFoundException {
        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(fileName))) {
            return (Library) input.readObject();
        }
    }

    private void writeObject(ObjectOutputStream output) throws IOException {
        output.defaultWriteObject();

        output.writeInt(bookcase.getBooks().size());
        for (Book book : bookcase.getBooks()) {
            writeBook(output, book);
        }

        output.writeInt(readers.size());
        for (Reader reader : readers) {
            output.writeInt(reader.getId());
            output.writeUTF(reader.getFullName());

            output.writeInt(reader.getBorrowedBooks().size());
            for (Book borrowedBook : reader.getBorrowedBooks()) {
                output.writeUTF(borrowedBook.getTitle());
            }
        }

        output.writeInt(rentals.size());
        for (Rental rental : rentals) {
            output.writeInt(rental.getReader().getId());
            output.writeUTF(rental.getBook().getTitle());
            output.writeObject(rental.getIssueDate());
            output.writeObject(rental.getReturnDate());
        }
    }

    private void readObject(ObjectInputStream input) throws IOException, ClassNotFoundException {
        input.defaultReadObject();

        bookcase.setBooks(new ArrayList<>());
        readers = new ArrayList<>();
        rentals = new ArrayList<>();

        int bookCount = input.readInt();
        for (int i = 0; i < bookCount; i++) {
            bookcase.addBook(readBook(input));
        }

        int readerCount = input.readInt();
        for (int i = 0; i < readerCount; i++) {
            int id = input.readInt();
            String fullName = input.readUTF();

            Reader reader = new Reader(id, fullName);

            int borrowedCount = input.readInt();
            for (int j = 0; j < borrowedCount; j++) {
                String title = input.readUTF();
                Book book = findBookByTitle(title);
                if (book != null) {
                    reader.borrowBook(book);
                }
            }

            readers.add(reader);
        }

        int rentalCount = input.readInt();
        for (int i = 0; i < rentalCount; i++) {
            int readerId = input.readInt();
            String bookTitle = input.readUTF();
            LocalDate issueDate = (LocalDate) input.readObject();
            LocalDate returnDate = (LocalDate) input.readObject();

            Reader reader = findReaderById(readerId);
            Book book = findBookByTitle(bookTitle);

            if (reader != null && book != null) {
                rentals.add(new Rental(reader, book, issueDate, returnDate));
            }
        }
    }

    private void writeBook(ObjectOutputStream output, Book book) throws IOException {
        output.writeUTF(book.getTitle());
        output.writeUTF(book.getAuthor().getFirstName());
        output.writeUTF(book.getAuthor().getLastName());
        output.writeInt(book.getYear());
        output.writeBoolean(book.isAvailable());
    }

    private Book readBook(ObjectInputStream input) throws IOException {
        String title = input.readUTF();
        String authorFirstName = input.readUTF();
        String authorLastName = input.readUTF();
        int year = input.readInt();
        boolean available = input.readBoolean();

        Book book = new Book(title, new Author(authorFirstName, authorLastName), year);
        book.setAvailable(available);
        return book;
    }

    private Book findBookByTitle(String title) {
        for (Book book : bookcase.getBooks()) {
            if (book.getTitle().equals(title)) {
                return book;
            }
        }
        return null;
    }

    private Reader findReaderById(int id) {
        for (Reader reader : readers) {
            if (reader.getId() == id) {
                return reader;
            }
        }
        return null;
    }

    public String getName() {
        return name;
    }


    public Bookcase getBookcase() {
        return bookcase;
    }

    public List<Reader> getReaders() {
        return readers;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    @Override
    public String toString() {
        return "Library{name='" + name + "'\n"
                + "bookcase=" + bookcase + "\n"
                + "readers=" + readers + "\n"
                + "rentals=" + rentals + "\n}";
    }
}
