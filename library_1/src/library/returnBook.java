/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library;


import java.sql.Date;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
/**
 *
 * @author Hp
 */
public class returnBook {
    private IntegerProperty returnId;
    private StringProperty bookTitle;
    private StringProperty studentId;

    public returnBook(int returnId, String bookTitle, String studentId) {
        this.returnId = new SimpleIntegerProperty(returnId);
        this.bookTitle = new SimpleStringProperty(bookTitle);
        this.studentId = new SimpleStringProperty(studentId);
    }

    public IntegerProperty returnIdProperty() { return returnId; }
    public StringProperty bookTitleProperty() { return bookTitle; }
    public StringProperty studentIdProperty() { return studentId; }

    public int getReturnId() { return returnId.get(); }
    public String getBookTitle() { return bookTitle.get(); }
    public String getStudentId() { return studentId.get(); }
}
