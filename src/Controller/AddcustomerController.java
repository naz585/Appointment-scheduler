/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controller;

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
 * controls the "add customer" window and buttons
 *
 * @author oldsk
 */
public class AddcustomerController implements Initializable {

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
     * country selection uses the DBdivision method filterDivision
     * to get a filtered list of divisions based on selection.
     * 
     * @param event filtered list of divisions.
     */
    @FXML
    public void OncountrySelection(ActionEvent event) {
        System.out.println("country check");
        DBdivision.filterDivision(country.getSelectionModel().
                getSelectedItem().getCountryId());
        division.setItems(DBdivision.getFilteredDivisionList());

    }

    /**
     * add customer button that collects user input from
     * all fields with validation. Uses the Addcustomer
     * method from the DBcustomers class to insert the data
     * into the sql table.
     * @param event adds customer to the table and
     * returns to customer menu
     * @throws IOException
     */
    @FXML
    public void OnAddCustomer(ActionEvent event) throws IOException {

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

            DBcustomers.AddCustomer(Custname.getText(), address.getText(),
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
     * Cancel button that returns the user back the customer menu window.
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
     * sets text and values to the add appointment window labels
     * @param url
     * @param rb
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        country.setPromptText("Choose Country");
        division.setPromptText("Choose division");
        // TODO
        country.setItems(DBcountries.getClist());
    }

}
