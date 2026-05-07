package lab2.v3;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;
import java.util.List;

public class Bookcase implements Externalizable {
    private String name;
    private List<Book> books;

    public Bookcase() {
        books = new ArrayList<>();
    }

    public Bookcase(String name) {
        this.name = name;
        this.books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeUTF(name);
        out.writeInt(books.size());
        for (Book book : books) {
            out.writeObject(book);
        }
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        name = in.readUTF();
        books = new ArrayList<>();

        int count = in.readInt();
        for (int i = 0; i < count; i++) {
            books.add((Book) in.readObject());
        }
    }

    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }

    public List<Book> getBooks() {
        return books;
    }


    public void setBooks(List<Book> books) {
        this.books = books;
    }

    @Override
    public String toString() {
        return "Bookcase{name='" + name + "', books=" + books + "}";
    }
}
