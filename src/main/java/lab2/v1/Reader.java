package lab2.v1;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Reader implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String fullName;
    private List<Book> borrowedBooks;

    public Reader() {
        this(0, "Unknown Reader");
    }

    public Reader(int id, String fullName) {
        this.id = id;
        this.fullName = fullName;
        this.borrowedBooks = new ArrayList<>();
    }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<Book> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    @Override
    public String toString() {
        return "Reader{id=" + id + ", fullName='" + fullName
                + "', borrowedBooks=" + borrowedBooks + "}";
    }
}
