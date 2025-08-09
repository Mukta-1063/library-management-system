package library;

import javafx.beans.property.*;

public class AvailableBook {
    private IntegerProperty id;
    private StringProperty title;
    private StringProperty author;
    private IntegerProperty year;
    private IntegerProperty pages;

    public AvailableBook(int id, String title, String author, int year, int pages) {
        this.id = new SimpleIntegerProperty(id);
        this.title = new SimpleStringProperty(title);
        this.author = new SimpleStringProperty(author);
        this.year = new SimpleIntegerProperty(year);
        this.pages = new SimpleIntegerProperty(pages);
    }

    public int getId() { return id.get(); }
    public void setId(int id) { this.id.set(id); }
    public IntegerProperty idProperty() { return id; }

    public String getTitle() { return title.get(); }
    public void setTitle(String title) { this.title.set(title); }
    public StringProperty titleProperty() { return title; }

    public String getAuthor() { return author.get(); }
    public void setAuthor(String author) { this.author.set(author); }
    public StringProperty authorProperty() { return author; }

    public int getYear() { return year.get(); }
    public void setYear(int year) { this.year.set(year); }
    public IntegerProperty yearProperty() { return year; }

    public int getPages() { return pages.get(); }
    public void setPages(int pages) { this.pages.set(pages); }
    public IntegerProperty pagesProperty() { return pages; }

    
}
