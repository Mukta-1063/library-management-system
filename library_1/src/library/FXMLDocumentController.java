package library;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.*;

public class FXMLDocumentController {

    @FXML
    private TextField studentNumber;

    @FXML
    private PasswordField password;

    @FXML
    private Button btnLogin;

    @FXML
    public void login(ActionEvent event) {
        String id = studentNumber.getText().trim();
        String pass = password.getText().trim();

        if (id.isEmpty() || pass.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Error", "Please fill all fields");
            return;
        }

        try (Connection conn = DBConnector.connect()) {
            if (conn == null) {
                showAlert(Alert.AlertType.ERROR, "Error", "Database connection failed.");
                return;
            }

            String adminQuery = "SELECT * FROM users WHERE student_id = ? AND password = ?";
            try (PreparedStatement stmt = conn.prepareStatement(adminQuery)) {
                stmt.setString(1, id);
                stmt.setString(2, pass);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        openUI("Dashboard.fxml", "Dashboard", btnLogin);
                        return;
                    }
                }
            }

            String studentQuery = "SELECT * FROM students WHERE student_id = ? AND password = ?";
            try (PreparedStatement stmt = conn.prepareStatement(studentQuery)) {
                stmt.setString(1, id);
                stmt.setString(2, pass);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/library/studentProfile.fxml"));
                        Parent root = loader.load();

                        StudentProfileController spc = loader.getController();
                        spc.setStudentInfo(rs.getString("name"), rs.getString("student_id"));

                        Stage stage = (Stage) btnLogin.getScene().getWindow();
                        stage.setScene(new Scene(root));
                        stage.setTitle("Student Profile");
                        stage.show();
                    } else {
                        showAlert(Alert.AlertType.ERROR, "Login Failed", "Invalid credentials");
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error", "An error occurred during login.");
        }
    }

    private void openUI(String fxmlFile, String title, Button button) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/library/" + fxmlFile));
            Stage stage = (Stage) button.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle(title);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error", "Unable to load UI.");
        }
    }

    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
