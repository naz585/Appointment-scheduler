/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controller;

import DBaccess.DBappointments;
import DBaccess.DBcontacts;
import DBaccess.DBcountries;
import DBaccess.DBcustomers;
import DBaccess.DBdivision;
import DBaccess.DBusers;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Locale;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.control.Alert;

/**
 * FXML Controller class
 * 
 * controls the "Login form" window and buttons
 *
 * @author oldsk
 */
public class LoginformController implements Initializable {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label password;

    @FXML
    private Label username;

    @FXML
    private Button Login;

    @FXML
    private Label location;

    @FXML
    private Label Locationlabel;

    Stage stage;
    Parent scene;
    Alert alert = new Alert(Alert.AlertType.NONE);

    /**
     * Login button that retrieves username and password from text fields. 
     * uses the passAuthenticator method from DBusers to validate user info.
     * on login success, all database table data is retrieved and stored in
     * observable list as objects. 
     * Shows the schedule menu.
     * 
     * 
     * @param event opens the schedule menu window on successful login.
     * @throws IOException
     */
    @FXML
    public void onLogin(ActionEvent event) throws IOException {
        FileWriter fwriter = new FileWriter("login_activity.txt", true);
        String userName = usernameField.getText();
        String password = passwordField.getText();

        if (DBusers.passAuthenticator(userName, password)) {
            fwriter.append("\nUser: " + userName + ", Successfully Logged in at: " + LocalDateTime.now());
            fwriter.close();
            alert.setAlertType(Alert.AlertType.INFORMATION);
            alert.setContentText(DBusers.rb.getString("Login Successful"));
            alert.showAndWait();
            DBappointments.findAllappointments();
            DBcontacts.findAllcontacts();
            DBcustomers.findAllcustomers();
            DBcountries.findAllCountries();
            DBdivision.findAllDivision();
            if (DBappointments.apptAlert()) {
                alert.setAlertType(Alert.AlertType.INFORMATION);
                alert.setContentText("Appointment : " + DBappointments.apptComingup().getAppointmentId()
                        + ", at " + DBappointments.apptComingup().getStart() + " Starting soon");
                alert.showAndWait();
            } else {
                alert.setAlertType(Alert.AlertType.INFORMATION);
                alert.setContentText("no upcoming appointments");
                alert.showAndWait();
            }
            stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
            scene = FXMLLoader.load(getClass().getResource("/View/ScheduleMenu.fxml"));
            stage.setScene(new Scene(scene));
            stage.setTitle("Schedule");
            stage.show();

        } else if (!DBusers.nameAuthenticator(userName)) {

            fwriter.append("\nUser: " + userName + ", failed to log-in at: " + LocalDateTime.now());
            fwriter.close();
            System.out.println("username incorrect");
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText(DBusers.rb.getString("Username incorrect"));
            alert.showAndWait();

        } else {
            fwriter.append("\nUser: " + userName + ", failed to log-in at: " + LocalDateTime.now());
            fwriter.close();
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText(DBusers.rb.getString("Password incorrect"));
            alert.showAndWait();
        }

    }

    /**
     * Initializes the controller class.
     * 
     * sets label text based on users device language
     * checks timezone on users device.
     * 
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        username.setText(DBusers.rb.getString("Username"));
        password.setText(DBusers.rb.getString("Password"));
        Login.setText(DBusers.rb.getString("Login"));
        Locationlabel.setText(DBusers.rb.getString("Location"));

        ZoneId zone = ZoneId.systemDefault();
        location.setText(zone.toString());
        location.setAlignment(Pos.CENTER);
        // TODO
    }

}
