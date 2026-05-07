package lab2.v1;

import java.io.Serializable;

public class Book implements Serializable {
    private static final long serialVersionUID = 1L;

    private String title;
    private Author author;
    private int year;
    private boolean available;

    public Book() {
        this("Untitled", new Author(), 0);
    }

    public Book(String title, Author author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.available = true;
    }

    public void markBorrowed() {
        available = false;
    }

    public void markReturned() {
        available = true;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "Book{title='" + title + "', author=" + author.getFullName()
                + ", year=" + year + ", available=" + available + "}";
    }
}
