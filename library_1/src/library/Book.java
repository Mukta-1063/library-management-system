package library;

import javafx.beans.property.*;

public class Book {
    private IntegerProperty id;
    private StringProperty title;
    private StringProperty author;
    private IntegerProperty year;
    private IntegerProperty pages;
    private String imagePath;
    private IntegerProperty available;

    public Book(int id, String title, String author, int year, int pages, String imagePath, int available) {
        this.id = new SimpleIntegerProperty(id);
        this.title = new SimpleStringProperty(title);
        this.author = new SimpleStringProperty(author);
        this.year = new SimpleIntegerProperty(year);
        this.pages = new SimpleIntegerProperty(pages);
        this.imagePath = imagePath;
        this.available = new SimpleIntegerProperty(available);
    }

    public int getId() { return id.get(); }
    public IntegerProperty idProperty() { return id; }

    public String getTitle() { return title.get(); }
    public StringProperty titleProperty() { return title; }

    public String getAuthor() { return author.get(); }
    public StringProperty authorProperty() { return author; }

    public int getYear() { return year.get(); }
    public IntegerProperty yearProperty() { return year; }

    public int getPages() { return pages.get(); }
    public IntegerProperty pagesProperty() { return pages; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String path) { this.imagePath = path; }

    public int getAvailable() { return available.get(); }
    public IntegerProperty availableProperty() { return available; }
    public void setAvailable(int avail) { this.available.set(avail); }

    String getAvailableQty() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    Object getImageUrl() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
