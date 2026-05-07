package lab2.v3;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.time.LocalDate;

public class Rental implements Externalizable {
    private Reader reader;
    private Book book;
    private LocalDate issueDate;
    private LocalDate returnDate;

    public Rental() {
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
        returnDate = LocalDate.now();
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeObject(reader);
        out.writeObject(book);
        out.writeObject(issueDate);
        out.writeObject(returnDate);
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        reader = (Reader) in.readObject();
        book = (Book) in.readObject();
        issueDate = (LocalDate) in.readObject();
        returnDate = (LocalDate) in.readObject();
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
        return "Rental{reader=" + reader.getFullName()
                + ", book='" + book.getTitle()
                + "', issueDate=" + issueDate
                + ", returnDate=" + returnDate + "}";
    }
}
