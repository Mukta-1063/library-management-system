package library;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.StringProperty;

public class IssueBook {

    private IntegerProperty issueId;
    private StringProperty bookTitle;
    private StringProperty studentId;

    // Constructor
    public IssueBook(int issueId, String bookTitle, String studentId) {
        this.issueId = new SimpleIntegerProperty(issueId);
        this.bookTitle = new SimpleStringProperty(bookTitle);
        this.studentId = new SimpleStringProperty(studentId);
    }

    // issueId property
    public int getIssueId() {
        return issueId.get();
    }

    public void setIssueId(int issueId) {
        this.issueId.set(issueId);
    }

    public IntegerProperty issueIdProperty() {
        return issueId;
    }

    // bookTitle property
    public String getBookTitle() {
        return bookTitle.get();
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle.set(bookTitle);
    }

    public StringProperty bookTitleProperty() {
        return bookTitle;
    }

    // studentId property
    public String getStudentId() {
        return studentId.get();
    }

    public void setStudentId(String studentId) {
        this.studentId.set(studentId);
    }

    public StringProperty studentIdProperty() {
        return studentId;
    }
}
