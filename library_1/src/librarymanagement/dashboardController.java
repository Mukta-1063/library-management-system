/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package librarymanagement;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Circle;

/**
 * FXML Controller class
 *
 * @author Hp
 */
public class dashboardController implements Initializable {

    @FXML
    private Button close;
    @FXML
    private Button minimize;
    @FXML
    private Button bars_btn;
    @FXML
    private Button arrow_btn;
    @FXML
    private Label currentForm_label;
    @FXML
    private AnchorPane halfNav_form;
    @FXML
    private Circle smallCircle_image;
    @FXML
    private Button halfNav_availableBtn;
    @FXML
    private Button halfNav_takeBtn;
    @FXML
    private Button halfNav_returnBtn;
    @FXML
    private Button halfNav_saveBtn;
    @FXML
    private AnchorPane nav_form;
    @FXML
    private Circle circle_image;
    @FXML
    private Label studentNumber_label;
    @FXML
    private Button availableBooks_btn;
    @FXML
    private Button issueBooks_btn;
    @FXML
    private Button returnBooks_btn;
    @FXML
    private Button savedBooks_btn;
    @FXML
    private Button edit_btn;
    @FXML
    private Button logout_btn;
    @FXML
    private AnchorPane mainCenter_form;
    @FXML
    private AnchorPane availableBooks_form;
    @FXML
    private TableView<?> availableBooks_tableView;
    @FXML
    private ImageView availableBooks_imageView;
    @FXML
    private Button save_btn;
    @FXML
    private Label availableBooks_title;
    @FXML
    private Button take_btn;
    @FXML
    private AnchorPane issue_form;
    @FXML
    private Label take_StudentNumber;
    @FXML
    private TextField take_FirstName;
    @FXML
    private TextField take_LastName;
    @FXML
    private ComboBox<?> take_Gender;
    @FXML
    private TextField take_BookTitle;
    @FXML
    private Label take_IssuedDate;
    @FXML
    private ImageView take_imageView;
    @FXML
    private Label take_titleLabel;
    @FXML
    private Label take_authorLabel;
    @FXML
    private Label take_genreLabel;
    @FXML
    private Label take_dateLabel;
    @FXML
    private Button take_clearBtn;
    @FXML
    private Button take_takeBtn;
    @FXML
    private AnchorPane returnBook_form;
    @FXML
    private TableView<?> return_tableView;
    @FXML
    private ImageView return_imageView;
    @FXML
    private Button return_button;
    @FXML
    private AnchorPane savedBook_form;
    @FXML
    private TableView<?> save_tableView;
    @FXML
    private ImageView save_imageView;
    @FXML
    private Button unsaveBtn;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void exit(ActionEvent event) {
    }

    @FXML
    private void minimize(ActionEvent event) {
    }

    @FXML
    private void sliderBars(ActionEvent event) {
    }

    @FXML
    private void sliderArrow(ActionEvent event) {
    }

    @FXML
    private void sideNavButtonDesign(ActionEvent event) {
    }

    @FXML
    private void navButtonDesign(ActionEvent event) {
    }

    @FXML
    private void insertImage(ActionEvent event) {
    }

    @FXML
    private void logout(ActionEvent event) {
    }

    @FXML
    private void selectAvailableBooks(MouseEvent event) {
    }

    @FXML
    private void saveBooks(ActionEvent event) {
    }

    @FXML
    private void abTakeButton(ActionEvent event) {
    }

    @FXML
    private void gender(ActionEvent event) {
    }

    @FXML
    private void findBook(ActionEvent event) {
    }

    @FXML
    private void clearTakeData(ActionEvent event) {
    }

    @FXML
    private void takeBook(ActionEvent event) {
    }

    @FXML
    private void selectReturnBook(MouseEvent event) {
    }

    @FXML
    private void returnBooks(ActionEvent event) {
    }

    @FXML
    private void selectSavedBooks(MouseEvent event) {
    }

    @FXML
    private void unsaveBooks(ActionEvent event) {
    }
    
}
