/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controller;

import Controller.CustomerMenuController;
import DBaccess.DBcountries;
import DBaccess.DBcustomers;
import DBaccess.DBdivision;
import Model.Country;
import Model.Division;
import java.io.IOException;
import java.net.URL;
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
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * Controls the "update customer" window and buttons
 * @author oldsk
 */
public class UpdatecustomerController implements Initializable {
     Stage stage;
    Parent scene;
    
      @FXML
    private TextField CustID;

    @FXML
    private TextField Custname;

    @FXML
    private TextField Postcode;

    @FXML
    private Label User;

    @FXML
    private TextField address;

    @FXML
    private ComboBox<Country> country;

    @FXML
    private ComboBox<Division> division;

    @FXML
    private TextField phone;
    
    Alert alert = new Alert(Alert.AlertType.NONE);

    /**
     * 
     * Update button that collects data from all fields
     * with validation. Uses the updateCustomer method
     * from DBcustomers class to update the data in the sql
     * table.
     * 
     * @param event updates customer on the table
     * @throws IOException
     */
    @FXML
    public void OnUpdateCustomer(ActionEvent event) throws IOException {
        if (Custname.getText().isEmpty()) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Enter customer name");
            alert.showAndWait();
        } else if (address.getText().isEmpty()) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("enter address");
            alert.showAndWait();
        } else if (Postcode.getText().isEmpty()) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("enter postal code");
            alert.showAndWait();
        } else if (phone.getText().isEmpty()) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("enter phone number");
            alert.showAndWait();
        } else if (country.getSelectionModel().getSelectedItem() == null) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Select a Country");
            alert.showAndWait();
        } else if (division.getSelectionModel().getSelectedItem() == null) {
            alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Select a division");
            alert.showAndWait();
        } else {
        
            DBcustomers.updateCustomer(Integer.parseInt(CustID.getText()),
                Custname.getText(), address.getText(), 
                Postcode.getText(), phone.getText(), 
                division.getSelectionModel().getSelectedItem().getDivisionId());
        DBcustomers.findAllcustomers();
        
          stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
            scene = FXMLLoader.load(getClass().getResource("/View/CustomerMenu.fxml"));
            stage.setScene(new Scene(scene));
            stage.setTitle("Customers");
            stage.show();
    
        }
    }

    /**
     * country selection uses the DBdivision method filterDivision
     * to get a filtered list of divisions based on selection.
     * @param event filters list of divisions.
     */
    @FXML
    public void OncountrySelection(ActionEvent event) {
         DBdivision.filterDivision(country.getSelectionModel().
                getSelectedItem().getCountryId());
        division.setItems(DBdivision.getFilteredDivisionList());

    }
   
    /**
     *  Cancel button that returns the user back the customer menu window.
     * @param event returns to customer menu
     * @throws IOException
     */
    @FXML
    public void OnCancel(ActionEvent event) throws IOException {
        stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
            scene = FXMLLoader.load(getClass().getResource("/View/CustomerMenu.fxml"));
            stage.setScene(new Scene(scene));
            stage.setTitle("Customers");
            stage.show();

    }
    
    

    /**
     * Initializes the controller class.
     * 
     * sets text and values to the add appointment window labels
     * and text fields
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
       
        
        country.setItems(DBcountries.getClist());
        //division.setItems(DBdivision.getDivisionList());
        Division divName = DBdivision.divisionName(CustomerMenuController.
                selectedCustomer.getDivisionId());
        Country ctyName = DBcountries.countryName(divName.getCountryId());
        DBdivision.filterDivision(ctyName.getCountryId());
        division.setItems(DBdivision.getFilteredDivisionList());
        
        CustID.setText(""+CustomerMenuController.
                selectedCustomer.getCustomerId());
        Custname.setText(CustomerMenuController.
                selectedCustomer.getCustomerName());
        Postcode.setText(CustomerMenuController.
                selectedCustomer.getPostalCode());
        address.setText(CustomerMenuController.
                selectedCustomer.getAddress());
        phone.setText(CustomerMenuController.
                selectedCustomer.getPhone());
        System.out.println(CustomerMenuController.
                selectedCustomer.getDivisionId());
        division.getSelectionModel().select(divName);
        country.getSelectionModel().select(ctyName);
        
        
        
        // TODO
    }    
    
}
