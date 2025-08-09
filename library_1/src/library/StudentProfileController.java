package library;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.util.ArrayList;
import java.util.List;

public class StudentProfileController {

    @FXML
    private Label studentNameLabel;

    @FXML
    private Label studentIdLabel;

    @FXML
    private Label studentDeptLabel;

    @FXML
    private TableView<Book> bookTable;

    @FXML
    private TableColumn<Book, ImageView> colImage;

    @FXML
    private TableColumn<Book, String> colTitle;

    @FXML
    private TableColumn<Book, String> colAuthor;

    @FXML
    private TableColumn<Book, Integer> colYear;

    @FXML
    private TableColumn<Book, Integer> colPages;

    @FXML
    private TextArea adminMessageArea;

    @FXML
    private TextArea studentMessageArea;

    @FXML
    private Label replyLabel;

    /**
     * এই মেথডটি login বা অন্য জায়গা থেকে call করে student এর নাম ও আইডি সেট করবেন
     */
    public void setStudentInfo(String name, String id) {
        studentNameLabel.setText("Name: " + name);
        studentIdLabel.setText("ID: " + id);

        // department ডাটাবেজ থেকে আনলে সেটাও এখানে দিতে পারেন
        // studentDeptLabel.setText("Department: CSE");
    }

    // Book class for table data
    public static class Book {
        private final ImageView imageView;
        private final String title;
        private final String author;
        private final Integer year;
        private final Integer pages;

        public Book(Image image, String title, String author, int year, int pages) {
            this.imageView = new ImageView(image);
            this.imageView.setFitHeight(60);
            this.imageView.setFitWidth(40);
            this.title = title;
            this.author = author;
            this.year = year;
            this.pages = pages;
        }

        public ImageView getImageView() { return imageView; }
        public String getTitle() { return title; }
        public String getAuthor() { return author; }
        public Integer getYear() { return year; }
        public Integer getPages() { return pages; }
    }

    public void initialize() {
        // Initialize table columns
        colImage.setCellValueFactory(new PropertyValueFactory<>("imageView"));
        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colAuthor.setCellValueFactory(new PropertyValueFactory<>("author"));
        colYear.setCellValueFactory(new PropertyValueFactory<>("year"));
        colPages.setCellValueFactory(new PropertyValueFactory<>("pages"));

        // উদাহরণ ডেটা (ডাটাবেজ থেকে আনবেন)
        List<Book> books = new ArrayList<>();
        books.add(new Book(new Image("file:src/resources/book1.jpg"), "Java Programming", "Author A", 2020, 350));
        books.add(new Book(new Image("file:src/resources/book2.jpg"), "Data Structures", "Author B", 2019, 450));

        bookTable.getItems().addAll(books);

        // উদাহরণ admin মেসেজ
        adminMessageArea.setText("Welcome! You can request books here.");

        // শুরুতে reply label খালি রাখুন
        replyLabel.setText("");
    }

    @FXML
    private void handleViewDetails() {
        Book selectedBook = bookTable.getSelectionModel().getSelectedItem();
        if (selectedBook != null) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Book Details");
            alert.setHeaderText(selectedBook.getTitle());
            alert.setContentText(
                "Author: " + selectedBook.getAuthor() + "\n" +
                "Year: " + selectedBook.getYear() + "\n" +
                "Pages: " + selectedBook.getPages()
            );
            alert.showAndWait();
        } else {
            showAlert("Please select a book to view details.");
        }
    }

    @FXML
    private void handleRequestBook() {
        Book selectedBook = bookTable.getSelectionModel().getSelectedItem();
        String message = studentMessageArea.getText();

        if (selectedBook == null) {
            showAlert("Please select a book to request.");
            return;
        }
        if (message == null || message.trim().isEmpty()) {
            showAlert("Please write a message for the request.");
            return;
        }

        // TODO: ডাটাবেজে রিকুয়েস্ট insert করবেন

        replyLabel.setText("Request sent successfully!");
        studentMessageArea.clear();
    }

    @FXML
    private void handleSendMessage() {
        String message = studentMessageArea.getText();

        if (message == null || message.trim().isEmpty()) {
            showAlert("Please write a message before sending.");
            return;
        }

        // TODO: ডাটাবেজে মেসেজ পাঠাবেন

        replyLabel.setText("Message sent successfully!");
        studentMessageArea.clear();
    }

    @FXML
    private void handleLogout() {
        // TODO: Login ফর্ম বা অন্য UI তে ফিরিয়ে দিবে
        System.out.println("Logging out...");
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Warning");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
