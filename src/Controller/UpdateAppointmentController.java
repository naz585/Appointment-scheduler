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
 * Controls the "update appointment" window and buttons
 *
 * @author oldsk
 */
public class UpdateAppointmentController implements Initializable {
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
    private Label MyTimeZone;
    
    @FXML
    private Label bizhours;
    
     Alert alert = new Alert(Alert.AlertType.NONE);

    /**
     * Update button that collects data from all fields
     * with validation. Uses the updateAppointment method
     * from DBappointments class to update the data in the
     * sql table.
     * 
     * @param event updates appointment on the table
     * @throws IOException
     */
    @FXML
    public void OnUpdateappointment(ActionEvent event) throws IOException {
      
        String DateTimeS = StarDate.getValue().format(DateTimeFormatter.ISO_DATE) + "T"
                    + StartTime.getText();        
      String DateTimeE = EndDate.getValue().format(DateTimeFormatter.ISO_DATE) + "T"
                    + EndTime.getText();
    
           if (Title.getText().isEmpty()){
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Enter a title");
            alert.showAndWait();
        }
         else if (Loc.getText().isEmpty()) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Enter a location");
            alert.showAndWait();
        }
         else if (Desc.getText().isEmpty()) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Enter a description");
            alert.showAndWait();
        }
          
         else if (Type.getText().isEmpty()) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Enter a type");
            alert.showAndWait();
        }
        
         else if (StarDate.getValue() == null) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Select a date");
            alert.showAndWait();
        } else if (StartTime.getText().isEmpty() || 
                !DBappointments.isTime(DateTimeS)) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Select a start time in HH:mm format");
            alert.showAndWait();
        } else if (EndTime.getText().isEmpty() || 
                !DBappointments.isTime(DateTimeE)) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Select a end time in HH:mm format");
            alert.showAndWait();
        }
       else if (StarDate.getValue() == null) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Select a date");
            alert.showAndWait();
        } else if (StartTime.getText().isEmpty()) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Select a start time");
            alert.showAndWait();
        } else if (EndTime.getText().isEmpty()) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Select a end time");
            alert.showAndWait();
        } else {

       
            LocalDateTime parsedDateTimeS = LocalDateTime.parse(DateTimeS);

           
            LocalDateTime parsedDateTimeE = LocalDateTime.parse(DateTimeE);
            
             if(DBappointments.apptOutsidehours(parsedDateTimeS, parsedDateTimeE)){
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("outside of office hours");
            alert.showAndWait();
         }else if (DBappointments.apptOverlap(parsedDateTimeS, parsedDateTimeE, 
                 CustID.getSelectionModel().getSelectedItem().getCustomerId())){
             alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Scheduling overlap, please choose different hours.");
            alert.showAndWait();
         }
         else{

            DBappointments.updateAppointment(ScheduleMenuController.selectedapp.getAppointmentId(),
                    Title.getText(), Desc.getText(), Loc.getText(), Type.getText(),
                    parsedDateTimeS, parsedDateTimeE,
                    UserID.getSelectionModel().getSelectedItem().getUserName(),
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
        DBappointments.findAllappointments();
         stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
        scene = FXMLLoader.load(getClass().getResource("/View/ScheduleMenu.fxml"));
        stage.setScene(new Scene(scene));
        stage.setTitle("Schedule");
        stage.show();

    }
    /**
     *  Initializes the controller class.
     * 
     *  sets text and values to the update appointment window labels
     *  initializes and sets business hour labels
     * 
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        bizhours.setText(""+DBappointments.getOfficeOpenhour(LocalDate.now())+ " - "
        + (DBappointments.getOfficeClosehour(LocalDate.now())));
        
        MyTimeZone.setText(""+ZoneId.systemDefault());
        
        Con.setItems(DBcontacts.getContactlist());
        CustID.setItems(DBcustomers.getCustomerlist());
        UserID.setItems(DBusers.getUserList());
        
        Contact ConName = DBcontacts.contactName(ScheduleMenuController.selectedapp.getContactName());
        Customer getCust = DBcustomers.customerid(ScheduleMenuController.selectedapp.getCustomerId());
        User getUser = DBusers.userName(ScheduleMenuController.selectedapp.getUserId());
        // TODO
        AppID.setText(""+ScheduleMenuController.selectedapp.getAppointmentId());
        Title.setText(ScheduleMenuController.selectedapp.getTitle());
        Desc.setText(ScheduleMenuController.selectedapp.getDescription());
        Loc.setText(ScheduleMenuController.selectedapp.getLocation());
        Type.setText(ScheduleMenuController.selectedapp.getType());
        StarDate.setValue(ScheduleMenuController.selectedapp.getStart().toLocalDate());
        StartTime.setText(ScheduleMenuController.selectedapp.getStart().toLocalTime().toString());
        EndDate.setValue(ScheduleMenuController.selectedapp.getEnd().toLocalDate());
        EndTime.setText(ScheduleMenuController.selectedapp.getEnd().toLocalTime().toString());
        Con.getSelectionModel().select(ConName);
        CustID.getSelectionModel().select(getCust);
        UserID.getSelectionModel().select(getUser);
    }    
    
}
