package library;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;

import java.sql.*;

public class IssueBookController {

    @FXML
    private TableView<IssueBook> issueTable;
    @FXML
    private TableColumn<IssueBook, Integer> colIssueId;
    @FXML
    private TableColumn<IssueBook, String> colStudentId;
    @FXML
    private TableColumn<IssueBook, String> colBookId;
    @FXML
    private TableColumn<IssueBook, String> colIssueDate;
    @FXML
    private TableColumn<IssueBook, String> colReturnDate;

    @FXML
    private TextField tfIssueId, tfStudentId, tfBookId, tfIssueDate, tfReturnDate;

    private ObservableList<IssueBook> issueBookList = FXCollections.observableArrayList();

    private final String DB_URL = "jdbc:mysql://localhost:3306/data";
    private final String DB_USER = "root";
    private final String DB_PASSWORD = "";

    @FXML
    public void initialize() {
        setupTableColumns();
        loadIssueBooks();

        issueTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                showIssueDetails(newSelection);
            }
        });
    }

    private void setupTableColumns() {
        colIssueId.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getIssueId()).asObject());
        colStudentId.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getStudentId()));
        colBookId.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getBookId()));
        colIssueDate.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getIssueDate()));
        colReturnDate.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getReturnDate()));

        issueTable.setItems(issueBookList);
    }

    private Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");  // MySQL JDBC Driver
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    private void loadIssueBooks() {
        issueBookList.clear();
        String query = "SELECT * FROM issued_books";   // <-- table name fixed here
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                IssueBook ib = new IssueBook(
                        rs.getInt("issue_id"),
                        rs.getString("student_id"),
                        rs.getString("book_id"),
                        rs.getString("issue_date"),
                        rs.getString("return_date")
                );
                issueBookList.add(ib);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Error loading issued books: " + e.getMessage());
        }
    }

    private void showIssueDetails(IssueBook ib) {
        tfIssueId.setText(String.valueOf(ib.getIssueId()));
        tfStudentId.setText(ib.getStudentId());
        tfBookId.setText(ib.getBookId());
        tfIssueDate.setText(ib.getIssueDate());
        tfReturnDate.setText(ib.getReturnDate());
    }

    @FXML
    private void handleAddIssue() {
        String studentId = tfStudentId.getText().trim();
        String bookId = tfBookId.getText().trim();
        String issueDate = tfIssueDate.getText().trim();
        String returnDate = tfReturnDate.getText().trim();

        if (studentId.isEmpty() || bookId.isEmpty() || issueDate.isEmpty() || returnDate.isEmpty()) {
            showAlert("Please fill all the fields.");
            return;
        }

        String query = "INSERT INTO issued_books (student_id, book_id, issue_date, return_date) VALUES (?, ?, ?, ?)"; // fixed here too

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, studentId);
            ps.setString(2, bookId);
            ps.setString(3, issueDate);
            ps.setString(4, returnDate);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                showAlert("Book issued successfully.");
                loadIssueBooks();
                clearFields();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Failed to issue book: " + e.getMessage());
        }
    }

    @FXML
    private void handleUpdateIssue() {
        String issueIdStr = tfIssueId.getText().trim();
        if (issueIdStr.isEmpty()) {
            showAlert("Select an issue record to update.");
            return;
        }

        String studentId = tfStudentId.getText().trim();
        String bookId = tfBookId.getText().trim();
        String issueDate = tfIssueDate.getText().trim();
        String returnDate = tfReturnDate.getText().trim();

        if (studentId.isEmpty() || bookId.isEmpty() || issueDate.isEmpty() || returnDate.isEmpty()) {
            showAlert("Please fill all the fields.");
            return;
        }

        String query = "UPDATE issued_books SET student_id=?, book_id=?, issue_date=?, return_date=? WHERE issue_id=?";  // fixed here

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, studentId);
            ps.setString(2, bookId);
            ps.setString(3, issueDate);
            ps.setString(4, returnDate);
            ps.setInt(5, Integer.parseInt(issueIdStr));

            int rows = ps.executeUpdate();
            if (rows > 0) {
                showAlert("Issue record updated successfully.");
                loadIssueBooks();
                clearFields();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Failed to update issue record: " + e.getMessage());
        }
    }

    @FXML
    private void handleDeleteIssue() {
        String issueIdStr = tfIssueId.getText().trim();
        if (issueIdStr.isEmpty()) {
            showAlert("Select an issue record to delete.");
            return;
        }

        String query = "DELETE FROM issued_books WHERE issue_id=?";  // fixed here

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, Integer.parseInt(issueIdStr));

            int rows = ps.executeUpdate();
            if (rows > 0) {
                showAlert("Issue record deleted successfully.");
                loadIssueBooks();
                clearFields();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Failed to delete issue record: " + e.getMessage());
        }
    }

    @FXML
    private void clearFields() {
        tfIssueId.clear();
        tfStudentId.clear();
        tfBookId.clear();
        tfIssueDate.clear();
        tfReturnDate.clear();
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Issue Book");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    // Model class for IssueBook
    public static class IssueBook {
        private final int issueId;
        private final String studentId;
        private final String bookId;
        private final String issueDate;
        private final String returnDate;

        public IssueBook(int issueId, String studentId, String bookId, String issueDate, String returnDate) {
            this.issueId = issueId;
            this.studentId = studentId;
            this.bookId = bookId;
            this.issueDate = issueDate;
            this.returnDate = returnDate;
        }

        public int getIssueId() { return issueId; }
        public String getStudentId() { return studentId; }
        public String getBookId() { return bookId; }
        public String getIssueDate() { return issueDate; }
        public String getReturnDate() { return returnDate; }
    }
}
