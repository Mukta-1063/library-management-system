package library;

import javafx.beans.property.*;

public class Student {
    private final StringProperty studentNumber;
    private final StringProperty fullName;
    private final StringProperty email;

    public Student(String studentNumber, String fullName, String email) {
        this.studentNumber = new SimpleStringProperty(studentNumber);
        this.fullName = new SimpleStringProperty(fullName);
        this.email = new SimpleStringProperty(email);
    }

    public String getStudentNumber() { return studentNumber.get(); }
    public void setStudentNumber(String studentNumber) { this.studentNumber.set(studentNumber); }
    public StringProperty studentNumberProperty() { return studentNumber; }

    public String getFullName() { return fullName.get(); }
    public void setFullName(String fullName) { this.fullName.set(fullName); }
    public StringProperty fullNameProperty() { return fullName; }

    public String getEmail() { return email.get(); }
    public void setEmail(String email) { this.email.set(email); }
    public StringProperty emailProperty() { return email; }

    void studentIdProperty() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void nameProperty() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
