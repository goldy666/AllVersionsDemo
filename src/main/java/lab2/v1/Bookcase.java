package lab2.v1;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Bookcase implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private List<Book> books;

    public Bookcase() {
        this("Default bookcase");
    }

    public Bookcase(String name) {
        this.name = name;
        this.books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public boolean contains(Book book) {
        return books.contains(book);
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
