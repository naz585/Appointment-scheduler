/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controller;

import DBaccess.DBappointments;
import Model.Appointment;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

/**
 * FXML Controller class
 * 
 * controls the "Schedule menu" window and buttons
 *
 * @author oldsk
 */
public class ScheduleMenuController implements Initializable {
    Stage stage;
    Parent scene;
    
    @FXML
    private Label bizhours;
    @FXML
    private Label MyTimeZone;
    
    
    @FXML
    private TableView<Appointment> AppointmentTable;
    
    @FXML
    private TableColumn<Appointment, Integer> AppointmentID;

    @FXML
    private TableColumn<Appointment, String> Description;
    
    @FXML
    private TableColumn<Appointment, String> ContactName;

    @FXML
    private TableColumn<Appointment, LocalDateTime> End;

    @FXML
    private TableColumn<Appointment, String> Location;

    @FXML
    private TableColumn<Appointment, LocalDateTime> Start;

    @FXML
    private TableColumn<Appointment, String> Title;

    @FXML
    private TableColumn<Appointment, String> Type;
    
    @FXML
    private TableColumn<Appointment, Integer> CustID;
    
    @FXML
    private TableColumn<Appointment, Integer> UserID;
    
    
    public static Appointment selectedapp;
    
    Alert alert = new Alert(Alert.AlertType.NONE);
    
    /**
     * 
     * Sets AppointmentTable columns values
     * 
     */
    public void setcolumns(){
         AppointmentID.setCellValueFactory(new PropertyValueFactory<>("appointmentId"));
        Title.setCellValueFactory(new PropertyValueFactory<>("title"));
        Description.setCellValueFactory(new PropertyValueFactory<>("description"));
        Location.setCellValueFactory(new PropertyValueFactory<>("location"));
        ContactName.setCellValueFactory(new PropertyValueFactory<>("contactName"));
        Type.setCellValueFactory(new PropertyValueFactory<>("type"));
        Start.setCellValueFactory(new PropertyValueFactory<>("Start"));
        End.setCellValueFactory(new PropertyValueFactory<>("End"));
        CustID.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        UserID.setCellValueFactory(new PropertyValueFactory<>("userId"));
    }
    
    /**
     *
     * report button that opens the reports window
     * @param event opens the reports window
     * @throws IOException
     */
    @FXML
    public void OnReportsclick(ActionEvent event) throws IOException {
         stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
            scene = FXMLLoader.load(getClass().getResource("/View/Reports.fxml"));
            stage.setScene(new Scene(scene));
            stage.setTitle("Customers");
            stage.show();

    }
    
    /**
     * uses the filteredAppListmonth from DBappointments class
     * to set a filtered list to the appointments Table.
     * 
     * @param event shows filtered list on table
     * @throws IOException
     */
    @FXML
    public void OnThisMonth(ActionEvent event) throws IOException {

        AppointmentTable.setItems(DBappointments.filteredAppListmonth);
        
       setcolumns();

    }
    
    /**
     * uses the filteredAppListweek from DBappointments class
     * to set a filtered list to the appointments Table.
     * @param event shows filtered list on table
     * @throws IOException
     */
    @FXML
  public void OnThisWeek(ActionEvent event) throws IOException {
          AppointmentTable.setItems(DBappointments.filteredAppListweek);
      setcolumns();
        
     

    }
   
    /**
     *  uses the getAllappointments() method from DBappointments class
     * to show all appointments on the appointments Table.
     * @param event show all appointments on the appointments Table.
     * @throws IOException
     */
    @FXML
    public void OnAllappt(ActionEvent event) throws IOException {
        
          AppointmentTable.setItems(DBappointments.getAllappointments());
       setcolumns();
    }
    
    /**
     * AddAppointment button that opens the add appointments window
     * @param event opens the add appointments window
     * @throws IOException
     */
    @FXML
    public void OnAddAppointment(ActionEvent event) throws IOException {
        
      
         stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
            scene = FXMLLoader.load(getClass().getResource("/View/Addappointment.fxml"));
            stage.setScene(new Scene(scene));
            stage.setTitle("Customers");
            stage.show();
        
    }
    
    /**
     * Customers button that opens the Customer menu window
     * @param event opens the Customer menu window
     * @throws IOException
     */
    @FXML
    public void OpenCustomers(ActionEvent event) throws IOException {
           stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
            scene = FXMLLoader.load(getClass().getResource("/View/CustomerMenu.fxml"));
            stage.setScene(new Scene(scene));
            stage.setTitle("Customers");
            stage.show();

    }
    
    /**
     * Update button opens the update appointment window.
     * must select an appointment from the table to proceed.
     * initializes selectedapp
     * @param event opens the update appointment window.
     * @throws IOException
     */
    @FXML
    public void OpenUpdateForm(ActionEvent event) throws IOException {
          if(AppointmentTable.getSelectionModel()
                    .getSelectedItem() == null) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Select an appointment to update");
            alert.showAndWait();
        }else{    
       selectedapp = AppointmentTable.getSelectionModel().getSelectedItem();
       
       DBappointments.appointmentlist.remove(selectedapp);
         stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
            scene = FXMLLoader.load(getClass().getResource("/View/UpdateAppointment.fxml"));
            stage.setScene(new Scene(scene));
            stage.setTitle("Customers");
            stage.show();
          }
    }
    
    /**
     * Delete button deletes selected appointment from sql database
     * user must select an appointment from table to proceed.
     * 
     * @param event deletes selected appointment from sql database
     * @throws IOException
     */
    
        @FXML
    public void OnDeleteCustomer(ActionEvent event) throws IOException {
        
        if (AppointmentTable.getSelectionModel()
                    .getSelectedItem() == null) {
            
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Select an appointment to delete");
            alert.showAndWait();
        }else{
            alert.setAlertType(Alert.AlertType.INFORMATION);
            alert.setContentText("Appointment ID: "+
                    AppointmentTable.getSelectionModel().getSelectedItem().getAppointmentId()
            +", type: "+ AppointmentTable.getSelectionModel().getSelectedItem().getType()
            +" has been cancelled.");
            alert.showAndWait();
            
        DBappointments.deleteAppointment(AppointmentTable.getSelectionModel().getSelectedItem().getAppointmentId());
        DBappointments.findAllappointments();
        System.out.println("Successfully deleted");
        
        stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
        scene = FXMLLoader.load(getClass().getResource("/View/ScheduleMenu.fxml"));
        stage.setScene(new Scene(scene));
        stage.setTitle("Schedule");
        stage.show();
        }
    }
    /**
     * Initializes the controller class.
     * 
     * Sets the appointment table and columns
     * that uses sql database values
     * initializes and sets business hour labels
     * 
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        
        bizhours.setText(" "+DBappointments.getOfficeOpenhour(LocalDate.now())+ " - "
        + (DBappointments.getOfficeClosehour(LocalDate.now())));
        
        MyTimeZone.setText(" "+ZoneId.systemDefault());
        
        
        AppointmentTable.setItems(DBappointments.getAllappointments());
       setcolumns();
      
       
    }    
    
}
