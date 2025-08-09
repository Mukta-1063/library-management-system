package library;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AddBooksController {

    @FXML
    private TextField tfTitle, tfAuthor, tfYear, tfPages;

    private final String DB_URL = "jdbc:mysql://localhost:3306/data";
    private final String DB_USER = "root";
    private final String DB_PASSWORD = "";

    private Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");  // MySQL JDBC Driver
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    @FXML
    private void handleAddBook() {
        String title = tfTitle.getText().trim();
        String author = tfAuthor.getText().trim();
        String yearStr = tfYear.getText().trim();
        String pagesStr = tfPages.getText().trim();

        if (title.isEmpty() || author.isEmpty() || yearStr.isEmpty() || pagesStr.isEmpty()) {
            showAlert("Please fill all the fields.");
            return;
        }

        int year, pages;
        try {
            year = Integer.parseInt(yearStr);
            pages = Integer.parseInt(pagesStr);
        } catch (NumberFormatException e) {
            showAlert("Year and Pages must be valid numbers.");
            return;
        }

        String sql = "INSERT INTO books (title, author, year, pages, available_qty) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, title);
            ps.setString(2, author);
            ps.setInt(3, year);
            ps.setInt(4, pages);
            ps.setInt(5, 1);  // Default available quantity

            int rows = ps.executeUpdate();

            if (rows > 0) {
                showAlert("Book added successfully.");
                clearFields();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Failed to add book: " + e.getMessage());
        }
    }

    @FXML
    private void clearFields() {
        tfTitle.clear();
        tfAuthor.clear();
        tfYear.clear();
        tfPages.clear();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Add Book");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
