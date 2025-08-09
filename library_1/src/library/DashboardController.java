package library;

import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.scene.Node;

import java.io.IOException;
import java.sql.*;
import javafx.scene.Scene;

public class DashboardController {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/data";
    private static final String USER = "root";
    private static final String PASS = "";

    @FXML private TableView<Book> availableBooks_table;
    @FXML private TableColumn<Book, Integer> colId, colYear, colPages;
    @FXML private TableColumn<Book, String> colTitle, colAuthor;

    @FXML private TextField tfId, tfTitle, tfAuthor, tfYear, tfPages;

    @FXML private ImageView book_imageView;
    @FXML private Label bookTitle_label, bookAuthor_label, available_label;
    @FXML private Label studentNumber_label, currentForm_label;

    @FXML private AnchorPane contentPane;

    @FXML private Button insertBtn, updateBtn, deleteBtn, save_btn, take_btn;
    @FXML private Button availableBooks_btn, issueBooks_btn, returnBooks_btn, savedBooks_btn, adminstudentProfile_btn, logout_btn;

    private ObservableList<Book> bookList = FXCollections.observableArrayList();

    public void initialize() {
        colId.setCellValueFactory(cell -> cell.getValue().idProperty().asObject());
        colTitle.setCellValueFactory(cell -> cell.getValue().titleProperty());
        colAuthor.setCellValueFactory(cell -> cell.getValue().authorProperty());
        colYear.setCellValueFactory(cell -> cell.getValue().yearProperty().asObject());
        colPages.setCellValueFactory(cell -> cell.getValue().pagesProperty().asObject());

        loadBooksFromDB();

        clearBookDetails();

        studentNumber_label.setText("123456");  // লগইন ইউজার আইডি সিমুলেশন
    }

    private void loadBooksFromDB() {
        bookList.clear();
        String sql = "SELECT * FROM books";
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Book b = new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("year"),
                        rs.getInt("pages"),
                        rs.getString("image_url")
                );
                bookList.add(b);
            }
            availableBooks_table.setItems(bookList);

        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "DB Error", "Error loading books: " + e.getMessage());
        }
    }

    @FXML
    private void handleTableClick(MouseEvent event) {
        Book selected = availableBooks_table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            tfId.setText(String.valueOf(selected.getId()));
            tfTitle.setText(selected.getTitle());
            tfAuthor.setText(selected.getAuthor());
            tfYear.setText(String.valueOf(selected.getYear()));
            tfPages.setText(String.valueOf(selected.getPages()));

            bookTitle_label.setText(selected.getTitle());
            bookAuthor_label.setText(selected.getAuthor());
            available_label.setText("Available: Yes");

            if (selected.getImageUrl() != null && !selected.getImageUrl().isEmpty()) {
                try {
                    Image img = new Image(selected.getImageUrl(), 140, 180, true, true);
                    book_imageView.setImage(img);
                } catch (Exception e) {
                    book_imageView.setImage(null);
                }
            } else {
                book_imageView.setImage(null);
            }
        }
    }

    @FXML
    private void handleInsert(ActionEvent event) {
        if (isInputInvalid()) return;

        String sql = "INSERT INTO books (title, author, year, pages) VALUES (?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tfTitle.getText());
            ps.setString(2, tfAuthor.getText());
            ps.setInt(3, Integer.parseInt(tfYear.getText()));
            ps.setInt(4, Integer.parseInt(tfPages.getText()));

            int inserted = ps.executeUpdate();
            if (inserted > 0) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Book inserted successfully.");
                loadBooksFromDB();
                clearBookDetails();
            }

        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Insert Failed", e.getMessage());
        }
    }

    @FXML
    private void handleUpdate(ActionEvent event) {
        if (tfId.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "No Selection", "Select a book to update.");
            return;
        }
        if (isInputInvalid()) return;

        String sql = "UPDATE books SET title=?, author=?, year=?, pages=? WHERE id=?";
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tfTitle.getText());
            ps.setString(2, tfAuthor.getText());
            ps.setInt(3, Integer.parseInt(tfYear.getText()));
            ps.setInt(4, Integer.parseInt(tfPages.getText()));
            ps.setInt(5, Integer.parseInt(tfId.getText()));

            int updated = ps.executeUpdate();
            if (updated > 0) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Book updated successfully.");
                loadBooksFromDB();
                clearBookDetails();
            }

        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Update Failed", e.getMessage());
        }
    }

    @FXML
    private void handleDelete(ActionEvent event) {
        if (tfId.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "No Selection", "Select a book to delete.");
            return;
        }

        String sql = "DELETE FROM books WHERE id=?";
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(tfId.getText()));

            int deleted = ps.executeUpdate();
            if (deleted > 0) {
                showAlert(Alert.AlertType.INFORMATION, "Deleted", "Book deleted successfully.");
                loadBooksFromDB();
                clearBookDetails();
            }

        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Delete Failed", e.getMessage());
        }
    }

    @FXML
    private void saveBooks(ActionEvent event) {
        handleStudentBookAction("saved_books", "Book saved successfully.");
    }

    @FXML
    private void takeBook(ActionEvent event) {
        handleStudentBookAction("issued_books", "Book issued successfully.");
    }

    private void handleStudentBookAction(String tableName, String successMessage) {
        if (tfId.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "No Book Selected", "Please select a book first.");
            return;
        }
        String studentId = studentNumber_label.getText();
        if (studentId == null || studentId.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "No Student ID", "Student not logged in.");
            return;
        }

        String sql = "INSERT INTO " + tableName + " (book_id, student_id) VALUES (?, ?)";
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(tfId.getText()));
            ps.setString(2, studentId);

            int inserted = ps.executeUpdate();
            if (inserted > 0) {
                showAlert(Alert.AlertType.INFORMATION, "Success", successMessage);
            }

        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Operation Failed", e.getMessage());
        }
    }

    @FXML
    private void navButtonDesign(ActionEvent event) {
         Object source = event.getSource();

    if (source == adminstudentProfile_btn) {
        try {
            // Load the AdminStudentProfile.fxml
            FXMLLoader loader = new FXMLLoader(getClass().getResource("AdminStudentProfile.fxml"));
            Parent root = loader.load();

            // Option 1: Replace the entire window
            Stage stage = new Stage();
            stage.setTitle("Admin - Student Profiles");
            stage.setScene(new Scene(root));
            stage.show();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

        Button btn = (Button) event.getSource();
        String fxmlFile = null;
        boolean openInNewWindow = false;

        switch (btn.getId()) {
            case "availableBooks_btn":
                fxmlFile = "availableBooks.fxml";
                break;
            case "issueBooks_btn":
                fxmlFile = "issueBooks.fxml";
                openInNewWindow = true;
                break;
            case "returnBooks_btn":
                fxmlFile = "returnBooks.fxml";
                openInNewWindow = true;
                break;
            case "savedBooks_btn":  // Add Book
                fxmlFile = "addBooks.fxml";
                openInNewWindow = true;
                break;
                          default:
                return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Parent root = loader.load();

            if (openInNewWindow) {
                Stage stage = new Stage();
                stage.setScene(new javafx.scene.Scene(root));
                stage.setTitle(btn.getText());
                stage.show();
            } else {
                AnchorPane.setTopAnchor(root, 0.0);
                AnchorPane.setBottomAnchor(root, 0.0);
                AnchorPane.setLeftAnchor(root, 0.0);
                AnchorPane.setRightAnchor(root, 0.0);
                contentPane.getChildren().setAll(root);

                currentForm_label.setText(btn.getText());
            }
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Load Failed", "Cannot load form: " + e.getMessage());
        }
    }

    @FXML
    private void logout(ActionEvent event) {
        try {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.close();

            Parent root = FXMLLoader.load(getClass().getResource("Login.fxml"));
            Stage loginStage = new Stage();
            loginStage.setScene(new javafx.scene.Scene(root));
            loginStage.setTitle("Library Login");
            loginStage.show();
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Logout Failed", "Cannot load login screen.");
        }
    }

    private void clearBookDetails() {
        tfId.clear();
        tfTitle.clear();
        tfAuthor.clear();
        tfYear.clear();
        tfPages.clear();

        bookTitle_label.setText("Book Title");
        bookAuthor_label.setText("Author");
        available_label.setText("");
        book_imageView.setImage(null);
    }

    private boolean isInputInvalid() {
        if (tfTitle.getText().isEmpty() || tfAuthor.getText().isEmpty()
                || tfYear.getText().isEmpty() || tfPages.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Invalid Input", "Please fill all fields.");
            return true;
        }
        try {
            Integer.parseInt(tfYear.getText());
            Integer.parseInt(tfPages.getText());
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.WARNING, "Invalid Input", "Year and Pages must be numbers.");
            return true;
        }
        return false;
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    public static class Book {
        private final IntegerProperty id;
        private final StringProperty title;
        private final StringProperty author;
        private final IntegerProperty year;
        private final IntegerProperty pages;
        private final String imageUrl;

        public Book(int id, String title, String author, int year, int pages, String imageUrl) {
            this.id = new SimpleIntegerProperty(id);
            this.title = new SimpleStringProperty(title);
            this.author = new SimpleStringProperty(author);
            this.year = new SimpleIntegerProperty(year);
            this.pages = new SimpleIntegerProperty(pages);
            this.imageUrl = imageUrl;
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

        public String getImageUrl() { return imageUrl; }
    }
}
