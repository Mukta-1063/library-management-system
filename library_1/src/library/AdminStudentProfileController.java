package library;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class AdminStudentProfileController {

    @FXML
    private TableView<Student> studentTable;
    @FXML
    private TableColumn<Student, String> colStudentId;
    @FXML
    private TableColumn<Student, String> colName;
    @FXML
    private TableColumn<Student, String> colEmail;
    @FXML
    private TableColumn<Student, String> colPhone;

    @FXML
    private TextField tfStudentId;
    @FXML
    private TextField tfName;
    @FXML
    private TextField tfEmail;
    @FXML
    private TextField tfPhone;

    private ObservableList<Student> studentList;

    @FXML
    public void initialize() {
        // Setup columns
        colStudentId.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));

        // Initialize list & load data
        studentList = FXCollections.observableArrayList();
        loadStudents();

        studentTable.setItems(studentList);

        // When row selected, populate text fields
        studentTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                tfStudentId.setText(newSel.getStudentId());
                tfName.setText(newSel.getName());
                tfEmail.setText(newSel.getEmail());
                tfPhone.setText(newSel.getPhone());
            }
        });
    }

    private void loadStudents() {
        studentList.addAll(
            new Student("S001", "Rahim", "rahim@example.com", "0123456789"),
            new Student("S002", "Karim", "karim@example.com", "0987654321")
        );
    }

    @FXML
    private void handleAddStudent() {
        String id = tfStudentId.getText();
        String name = tfName.getText();
        String email = tfEmail.getText();
        String phone = tfPhone.getText();

        if (id.isEmpty() || name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            showAlert("Error", "Please fill all fields.");
            return;
        }

        // Check for duplicate ID (optional)
        for (Student s : studentList) {
            if (s.getStudentId().equals(id)) {
                showAlert("Error", "Student ID already exists.");
                return;
            }
        }

        studentList.add(new Student(id, name, email, phone));
        clearFields();
        showAlert("Success", "Student added successfully.");
    }

    @FXML
    private void handleUpdateStudent() {
        Student selected = studentTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Error", "Select a student to update.");
            return;
        }

        selected.setStudentId(tfStudentId.getText());
        selected.setName(tfName.getText());
        selected.setEmail(tfEmail.getText());
        selected.setPhone(tfPhone.getText());

        studentTable.refresh();
        clearFields();
        showAlert("Success", "Student updated successfully.");
    }

    @FXML
    private void handleDeleteStudent() {
        Student selected = studentTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Error", "Select a student to delete.");
            return;
        }

        studentList.remove(selected);
        clearFields();
        showAlert("Success", "Student deleted successfully.");
    }

    @FXML
    private void clearFields() {
        tfStudentId.clear();
        tfName.clear();
        tfEmail.clear();
        tfPhone.clear();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // Inner Student class (POJO)
    public static class Student {
        private String studentId;
        private String name;
        private String email;
        private String phone;

        public Student(String studentId, String name, String email, String phone) {
            this.studentId = studentId;
            this.name = name;
            this.email = email;
            this.phone = phone;
        }

        public String getStudentId() { return studentId; }
        public void setStudentId(String studentId) { this.studentId = studentId; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }
    }
}
