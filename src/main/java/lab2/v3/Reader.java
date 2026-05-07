package lab2.v3;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;
import java.util.List;

public class Reader implements Externalizable {
    private int id;
    private String fullName;
    private List<Book> borrowedBooks;

    public Reader() {
        borrowedBooks = new ArrayList<>();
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

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeInt(id);
        out.writeUTF(fullName);
        out.writeInt(borrowedBooks.size());
        for (Book book : borrowedBooks) {
            out.writeObject(book);
        }
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        id = in.readInt();
        fullName = in.readUTF();
        borrowedBooks = new ArrayList<>();

        int count = in.readInt();
        for (int i = 0; i < count; i++) {
            borrowedBooks.add((Book) in.readObject());
        }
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
