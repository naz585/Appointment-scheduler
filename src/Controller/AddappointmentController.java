/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controller;

import DBaccess.DBappointments;
import DBaccess.DBcontacts;
import DBaccess.DBcustomers;
import DBaccess.DBusers;
import Model.Contact;
import Model.Customer;
import Model.User;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * FXML Controller class
 * 
 * Controls the "add appointment" window and buttons
 * 
 * @author oldsk
 */
public class AddappointmentController implements Initializable {

    Stage stage;
    Parent scene;
    @FXML
    private TextField AppID;

    @FXML
    private ComboBox<Contact> Con;

    @FXML
    private ComboBox<Customer> CustID;

    @FXML
    private TextField Desc;

    @FXML
    private DatePicker EndDate;

    @FXML
    private TextField EndTime;

    @FXML
    private TextField Loc;

    @FXML
    private DatePicker StarDate;

    @FXML
    private TextField StartTime;

    @FXML
    private TextField Title;

    @FXML
    private TextField Type;

    @FXML
    private Label User;

    @FXML
    private ComboBox<User> UserID;

    @FXML
    private Label bizhours;
    @FXML
    private Label MyTimeZone;

    Alert alert = new Alert(Alert.AlertType.NONE);
    
    /**
     * add appointment button that collects user input from
     * all fields with validation. Uses the AddAppointment
     * method from the DBappointments class to insert the data
     * into the sql table.
     * 
     * @param event Adds appointment to the table
     * @throws IOException
     */
    @FXML
    public void OnAddappointment(ActionEvent event) throws IOException {

        //add alerts for null combo boxes and time
        //remove end date
        //try catch for unparsable text to time
        //go to DBappointments for overlapping check
        String DateTimeS = StarDate.getValue().format(DateTimeFormatter.ISO_DATE) + "T"
                + StartTime.getText();
        String DateTimeE = EndDate.getValue().format(DateTimeFormatter.ISO_DATE) + "T"
                + EndTime.getText();

        //use try catch for validation
        if (Title.getText().isEmpty()) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Enter a title");
            alert.showAndWait();
        } else if (Loc.getText().isEmpty()) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Enter a location");
            alert.showAndWait();
        } else if (Desc.getText().isEmpty()) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Enter a description");
            alert.showAndWait();
        } else if (Type.getText().isEmpty()) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Enter a type");
            alert.showAndWait();
        } else if (StarDate.getValue() == null) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Select a date");
            alert.showAndWait();
        } else if (StartTime.getText().isEmpty()
                || !DBappointments.isTime(DateTimeS)) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Select a start time in HH:mm format");
            alert.showAndWait();
        } else if (EndTime.getText().isEmpty()
                || !DBappointments.isTime(DateTimeE)) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Select a end time in HH:mm format");
            alert.showAndWait();
        } else if (UserID.getSelectionModel().getSelectedItem() == null) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Select a User ID");
            alert.showAndWait();
        } else if (CustID.getSelectionModel().getSelectedItem() == null) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Select a Customer ID");
            alert.showAndWait();
        } else if (Con.getSelectionModel().getSelectedItem() == null) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Select a Contact");
            alert.showAndWait();
        } else {

            LocalDateTime parsedDateTimeS = LocalDateTime.parse(DateTimeS);

            LocalDateTime parsedDateTimeE = LocalDateTime.parse(DateTimeE);

            if (DBappointments.apptOutsidehours(parsedDateTimeS, parsedDateTimeE)) {
                alert.setAlertType(Alert.AlertType.ERROR);
                alert.setContentText("outside of office hours");
                alert.showAndWait();
            } else if (DBappointments.apptOverlap(parsedDateTimeS, parsedDateTimeE,
                    CustID.getSelectionModel().getSelectedItem().getCustomerId())) {
                alert.setAlertType(Alert.AlertType.ERROR);
                alert.setContentText("Scheduling overlap, please choose different hours.");
                alert.showAndWait();
            } else {

                DBappointments.AddAppointment(Title.getText(), Desc.getText(), Loc.getText(), Type.getText(),
                        parsedDateTimeS, parsedDateTimeE, UserID.getSelectionModel().getSelectedItem().getUserName(),
                        CustID.getSelectionModel().getSelectedItem().getCustomerId(),
                        UserID.getSelectionModel().getSelectedItem().getId(),
                        Con.getSelectionModel().getSelectedItem().getContactId());
                DBappointments.findAllappointments();
                stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
                scene = FXMLLoader.load(getClass().getResource("/View/ScheduleMenu.fxml"));
                stage.setScene(new Scene(scene));
                stage.setTitle("Schedule");
                stage.show();

            }
        }
    }

    /**
     * Cancel button that returns the user back the schedule menu window.
     * @param event returns to schedule menu
     * @throws IOException
     */
    @FXML
    public void OnCancel(ActionEvent event) throws IOException {
        stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
        scene = FXMLLoader.load(getClass().getResource("/View/ScheduleMenu.fxml"));
        stage.setScene(new Scene(scene));
        stage.setTitle("Schedule");
        stage.show();

    }

    /**
     * Initializes the controller class.
     * sets text and values to the add appointment window labels
     * initializes and sets business hour labels
     * @param url
     * @param rb
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        bizhours.setText("" + DBappointments.getOfficeOpenhour(LocalDate.now()) + " - "
                + (DBappointments.getOfficeClosehour(LocalDate.now())));

        MyTimeZone.setText("" + ZoneId.systemDefault());

        StarDate.setValue(LocalDate.now());
        EndDate.setValue(LocalDate.now());

        Con.setItems(DBcontacts.getContactlist());
        CustID.setItems(DBcustomers.getCustomerlist());
        UserID.setItems(DBusers.getUserList());
        // TODO
    }

}
