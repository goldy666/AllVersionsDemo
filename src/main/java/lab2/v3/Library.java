package lab2.v3;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Library implements Externalizable {
    private String name;
    private Bookcase bookcase;
    private List<Reader> readers;
    private List<Rental> rentals;

    public Library() {
        readers = new ArrayList<>();
        rentals = new ArrayList<>();
        bookcase = new Bookcase();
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

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeUTF(name);
        out.writeObject(bookcase);

        out.writeInt(readers.size());
        for (Reader reader : readers) {
            out.writeObject(reader);
        }

        out.writeInt(rentals.size());
        for (Rental rental : rentals) {
            out.writeObject(rental);
        }
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        name = in.readUTF();
        bookcase = (Bookcase) in.readObject();

        readers = new ArrayList<>();
        int readerCount = in.readInt();
        for (int i = 0; i < readerCount; i++) {
            readers.add((Reader) in.readObject());
        }

        rentals = new ArrayList<>();
        int rentalCount = in.readInt();
        for (int i = 0; i < rentalCount; i++) {
            rentals.add((Rental) in.readObject());
        }
    }

    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }

    public Bookcase getBookcase() {
        return bookcase;
    }


    public void setBookcase(Bookcase bookcase) {
        this.bookcase = bookcase;
    }

    public List<Reader> getReaders() {
        return readers;
    }


    public void setReaders(List<Reader> readers) {
        this.readers = readers;
    }

    public List<Rental> getRentals() {
        return rentals;
    }


    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    @Override
    public String toString() {
        return "Library{name='" + name + "'\n"
                + "bookcase=" + bookcase + "\n"
                + "readers=" + readers + "\n"
                + "rentals=" + rentals + "\n}";
    }
}
