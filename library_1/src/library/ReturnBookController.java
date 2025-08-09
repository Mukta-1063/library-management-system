package library;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;

import java.sql.*;

public class ReturnBookController {

    @FXML
    private TableView<ReturnBook> returnBookTable;
    @FXML
    private TableColumn<ReturnBook, Integer> colReturnId;
    @FXML
    private TableColumn<ReturnBook, String> colStudentId;
    @FXML
    private TableColumn<ReturnBook, String> colBookId;
    @FXML
    private TableColumn<ReturnBook, String> colReturnDate;
    @FXML
    private TableColumn<ReturnBook, String> colStatus;

    @FXML
    private TextField tfReturnId, tfStudentId, tfBookId, tfReturnDate;

    private ObservableList<ReturnBook> returnBookList = FXCollections.observableArrayList();

    private final String DB_URL = "jdbc:mysql://localhost:3306/data";
    private final String DB_USER = "root";
    private final String DB_PASSWORD = "";

    @FXML
    public void initialize() {
        setupTableColumns();
        loadReturnBooks();

        returnBookTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if(newSelection != null) {
                showReturnBookDetails(newSelection);
            }
        });
    }

    private void setupTableColumns() {
        colReturnId.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getReturnId()).asObject());
        colStudentId.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getStudentId()));
        colBookId.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getBookId()));
        colReturnDate.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getReturnDate()));
        colStatus.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getStatus()));

        returnBookTable.setItems(returnBookList);
    }

    private Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // MySQL Driver
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    private void loadReturnBooks() {
        returnBookList.clear();
        String query = "SELECT * FROM returned_books";  // changed here
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                ReturnBook rb = new ReturnBook(
                        rs.getInt("return_id"),
                        rs.getString("student_id"),
                        rs.getString("book_id"),
                        rs.getString("return_date"),
                        rs.getString("status")
                );
                returnBookList.add(rb);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Error loading returned books: " + e.getMessage());
        }
    }

    private void showReturnBookDetails(ReturnBook rb) {
        tfReturnId.setText(String.valueOf(rb.getReturnId()));
        tfStudentId.setText(rb.getStudentId());
        tfBookId.setText(rb.getBookId());
        tfReturnDate.setText(rb.getReturnDate());
    }

    @FXML
    private void handleAddReturn() {
        String studentId = tfStudentId.getText().trim();
        String bookId = tfBookId.getText().trim();
        String returnDate = tfReturnDate.getText().trim();

        if (studentId.isEmpty() || bookId.isEmpty() || returnDate.isEmpty()) {
            showAlert("All fields except Return ID must be filled.");
            return;
        }

        String query = "INSERT INTO returned_books (student_id, book_id, return_date, status) VALUES (?, ?, ?, ?)"; // changed here

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, studentId);
            ps.setString(2, bookId);
            ps.setString(3, returnDate);
            ps.setString(4, "Returned");

            int rows = ps.executeUpdate();
            if (rows > 0) {
                showAlert("Return record added successfully.");
                loadReturnBooks();
                clearFields();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Failed to add return record: " + e.getMessage());
        }
    }

    @FXML
    private void handleUpdateReturn() {
        String returnIdStr = tfReturnId.getText().trim();
        if (returnIdStr.isEmpty()) {
            showAlert("Select a return record to update.");
            return;
        }

        String studentId = tfStudentId.getText().trim();
        String bookId = tfBookId.getText().trim();
        String returnDate = tfReturnDate.getText().trim();

        if (studentId.isEmpty() || bookId.isEmpty() || returnDate.isEmpty()) {
            showAlert("All fields must be filled.");
            return;
        }

        String query = "UPDATE returned_books SET student_id=?, book_id=?, return_date=?, status=? WHERE return_id=?"; // changed here

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, studentId);
            ps.setString(2, bookId);
            ps.setString(3, returnDate);
            ps.setString(4, "Returned");
            ps.setInt(5, Integer.parseInt(returnIdStr));

            int rows = ps.executeUpdate();
            if (rows > 0) {
                showAlert("Return record updated successfully.");
                loadReturnBooks();
                clearFields();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Failed to update return record: " + e.getMessage());
        }
    }

    @FXML
    private void handleDeleteReturn() {
        String returnIdStr = tfReturnId.getText().trim();
        if (returnIdStr.isEmpty()) {
            showAlert("Select a return record to delete.");
            return;
        }

        String query = "DELETE FROM returned_books WHERE return_id=?";  // changed here

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, Integer.parseInt(returnIdStr));

            int rows = ps.executeUpdate();
            if (rows > 0) {
                showAlert("Return record deleted successfully.");
                loadReturnBooks();
                clearFields();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Failed to delete return record: " + e.getMessage());
        }
    }

    @FXML
    private void clearFields() {
        tfReturnId.clear();
        tfStudentId.clear();
        tfBookId.clear();
        tfReturnDate.clear();
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Return Book");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    // ReturnBook model class
    public static class ReturnBook {
        private final int returnId;
        private final String studentId;
        private final String bookId;
        private final String returnDate;
        private final String status;

        public ReturnBook(int returnId, String studentId, String bookId, String returnDate, String status) {
            this.returnId = returnId;
            this.studentId = studentId;
            this.bookId = bookId;
            this.returnDate = returnDate;
            this.status = status;
        }

        public int getReturnId() { return returnId; }
        public String getStudentId() { return studentId; }
        public String getBookId() { return bookId; }
        public String getReturnDate() { return returnDate; }
        public String getStatus() { return status; }
    }
}
