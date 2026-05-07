package lab2.v2;

import java.io.Serializable;
import java.time.LocalDate;

public class Rental implements Serializable {
    private static final long serialVersionUID = 1L;

    private transient Reader reader;
    private transient Book book;
    private LocalDate issueDate;
    private LocalDate returnDate;

    public Rental() {
        this(new Reader(), new Book(), LocalDate.now(), null);
    }

    public Rental(Reader reader, Book book, LocalDate issueDate, LocalDate returnDate) {
        this.reader = reader;
        this.book = book;
        this.issueDate = issueDate;
        this.returnDate = returnDate;
    }

    public boolean isActive() {
        return returnDate == null;
    }

    public void closeRental() {
        this.returnDate = LocalDate.now();
    }

    public Reader getReader() {
        return reader;
    }

    public void setReader(Reader reader) {
        this.reader = reader;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }


    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    @Override
    public String toString() {
        return "Rental{reader=" + (reader == null ? "null" : reader.getFullName())
                + ", book='" + (book == null ? "null" : book.getTitle())
                + "', issueDate=" + issueDate
                + ", returnDate=" + returnDate + "}";
    }
}
