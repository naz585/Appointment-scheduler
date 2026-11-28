/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controller;

import DBaccess.DBcustomers;
import DBaccess.DBusers;
import Model.Customer;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

/**
 * FXML Controller class
 * 
 * controls the "customer menu" window and buttons
 *
 * @author oldsk
 */
public class CustomerMenuController implements Initializable {
    Stage stage;
    Parent scene;
        @FXML
    private TableColumn<Customer, String> Address;

    @FXML
    private Label AddressLabel;

    @FXML
    private Label CustNameLabel;

    @FXML
    private TableColumn<Customer, Integer> CustomerID;

    @FXML
    private TableColumn<Customer, String> CustomerName;

    @FXML
    private TableView<Customer> CustomerTable;

    @FXML
    private TableColumn<Customer, Integer> DivisionID;

    @FXML
    private Label DivisionLabel;

    @FXML
    private TableColumn<Customer, String> Phone;

    @FXML
    private Label PhoneLabel;

    @FXML
    private Label PostCodeLabel;

    @FXML
    private TableColumn<Customer, String> PostalCode;

    @FXML
    private Label User;

    @FXML
    private TableColumn<Customer, String> Division;
    
    @FXML
    private TableColumn<Customer, String> Country;
    
    @FXML
    private Label custIdLabel;

    static Customer selectedCustomer;
    
     Alert alert = new Alert(Alert.AlertType.NONE);

    /**
     * 
     * OpenApps button that opens the schedule menu window
     * @param event opens the schedule menu window
     * @throws IOException
     */
    @FXML
    public void OpenApps(ActionEvent event) throws IOException {

        stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
        scene = FXMLLoader.load(getClass().getResource("/View/ScheduleMenu.fxml"));
        stage.setScene(new Scene(scene));
        stage.setTitle("Schedule");
        stage.show();
    }

    /**
     * AddCustomer button that opens the add customer window
     * @param event opens the add customer window
     * @throws IOException
     */
    @FXML
    public void AddCustomer(ActionEvent event) throws IOException {

        stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
        scene = FXMLLoader.load(getClass().getResource("/View/Addcustomer.fxml"));
        stage.setScene(new Scene(scene));
        stage.setTitle("Add customer");
        stage.show();

    }

    /**
     * OnUpdate button opens the update customer window.
     * must select a customer from the table to proceed.
     * initializes selectedcCustomer
     * @param event opens the update customer window.
     * @throws IOException
     */
    @FXML
    public void OnUpdate(ActionEvent event) throws IOException {
        if(CustomerTable.getSelectionModel()
                    .getSelectedItem() == null){
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Select a customer to update");
            alert.showAndWait();
        }
        else {
            selectedCustomer = CustomerTable.getSelectionModel().getSelectedItem();

            stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
            scene = FXMLLoader.load(getClass().getResource("/View/Updatecustomer.fxml"));
            stage.setScene(new Scene(scene));
            stage.setTitle("Update customer");
            stage.show();
        }
        

    }
    
    /**
     * OnDeleteCustomer button deletes selected customer from sql database
     * user must select a customer from table to proceed.
     * if customer has an appointment then it will not be deleted until all
     * appointments are removed.
     * 
     * LAMDA EXPRESSION: lamda expression was used for the alert confirmation.
     * enhances code readability and shortens the requirement for conditional
     * statements.
     * 
     * 
     * @param event deletes selected customer from sql database
     * @throws IOException
     */
    @FXML
    public void OnDeleteCustomer(ActionEvent event) throws IOException {
        if (CustomerTable.getSelectionModel()
                    .getSelectedItem() == null) {
            
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Select a customer to delete");
            alert.showAndWait();
        } else {
            
            alert.setAlertType(Alert.AlertType.CONFIRMATION);
            alert.setContentText("Are you sure you want to delete this customer");
            
             alert.showAndWait().ifPresent((response -> {
                  if (response == ButtonType.OK) {
           
                      try {
                          selectedCustomer = CustomerTable.getSelectionModel()
                                  .getSelectedItem();
                          
                          DBcustomers.deleteCustomer(selectedCustomer.getCustomerId(), selectedCustomer.getCustomerName());
                          
                          DBcustomers.findAllcustomers();
                          
                          stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
                          scene = FXMLLoader.load(getClass().getResource("/View/CustomerMenu.fxml"));
                          stage.setScene(new Scene(scene));
                          stage.setTitle("Customers");
                          stage.show();
                      } catch (IOException ex) {
                          System.out.println("Could not delete customer");
                      }
                  }
        }));

    }
    }
    /**
     * Initializes the controller class.
     * Sets the customer table with an observable list 
     * that uses sql database values
     * 
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
      
        
        CustomerTable.setItems(DBcustomers.getCustomerlist());
       
        CustomerID.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        CustomerName.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        Address.setCellValueFactory(new PropertyValueFactory<>("address"));
        PostalCode.setCellValueFactory(new PropertyValueFactory<>("postalCode"));
        Phone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        DivisionID.setCellValueFactory(new PropertyValueFactory<>("divisionId"));
        Division.setCellValueFactory(new PropertyValueFactory<>("division"));
        Country.setCellValueFactory(new PropertyValueFactory<>("countries"));
        
        // TODO
    }    
    
}
