package model;

public class Book {
    private final String id;
    private final String title;
    private final String author;
    private final String category;
    private final int publishedYear;
    private final int quantity;   // all copies the library owns
    private int available;        // copies that are not borrowed right now

    public Book(String id, String title, String author, String category, int publishedYear, int quantity) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.publishedYear = publishedYear;
        this.quantity = quantity;
        this.available = quantity;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public int getPublishedYear() { return publishedYear; }
    public int getQuantity() { return quantity; }
    public int getAvailable() { return available; }
    public void setAvailable(int available) { this.available = available; }

    // Text shown in the ComboBox
    @Override
    public String toString() {
        return id + " - " + title;
    }
}
