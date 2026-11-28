/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Controller;

import DBaccess.DBcontacts;
import DBaccess.DBreports;
import Model.Appointment;
import Model.Contact;
import Model.Report;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDateTime;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

/**
 * FXML Controller class
 * 
 * controls the "reports" window and buttons
 *
 * @author oldsk
 */
public class ReportsController implements Initializable {

    @FXML
    private TableColumn<Appointment, Integer> ApptID;

    @FXML
    private ComboBox<Contact> Contacts;

    @FXML
    private TableView<Report> CustDivTable;

    @FXML
    private TableColumn<Appointment, Integer> CustID;

    @FXML
    private TableColumn<Appointment, String> Description;

    @FXML
    private TableColumn<Report, Integer> DivCount;

    @FXML
    private TableColumn<Appointment, LocalDateTime> End;

    @FXML
    private TableColumn<Report, String> division;

    @FXML
    private TableView<Appointment> ScheduleTable;

    @FXML
    private TableColumn<Appointment, String> ScheduleType;

    @FXML
    private TableColumn<Appointment, LocalDateTime> Start;

    @FXML
    private TableColumn<Appointment, String> Title;

    Stage stage;
    Parent scene;
    @FXML
    private TableView<Report> TypeMonthTable;

    @FXML
    private TableColumn<Report, Integer> count;

    @FXML
    private TableColumn<Report, String> month;

    @FXML
    private TableColumn<Report, String> type;

    /**
     * ApptClick button that opens the schedule menu window
     * @param event opens the schedule menu window
     * @throws IOException
     */
    @FXML
    public void OnApptClick(ActionEvent event) throws IOException {
        stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
        scene = FXMLLoader.load(getClass().getResource("/View/ScheduleMenu.fxml"));
        stage.setScene(new Scene(scene));
        stage.setTitle("Schedule");
        stage.show();
    }

    /**
     * populates schedule table from selected contact
     * @param event
     */
    @FXML
    public void OnContactchoose(ActionEvent event) {
        DBreports.addContectAppts(Contacts.getSelectionModel().getSelectedItem());
        ScheduleTable.setItems(DBreports.getContactSchedule());
        ApptID.setCellValueFactory(new PropertyValueFactory<>("appointmentId"));
        Title.setCellValueFactory(new PropertyValueFactory<>("title"));
        ScheduleType.setCellValueFactory(new PropertyValueFactory<>("type"));
        Description.setCellValueFactory(new PropertyValueFactory<>("description"));
        Start.setCellValueFactory(new PropertyValueFactory<>("Start"));
        End.setCellValueFactory(new PropertyValueFactory<>("End"));
        CustID.setCellValueFactory(new PropertyValueFactory<>("customerId"));

    }

    /**
     * Initializes the controller class.
     * 
     * populates type month table and customer division table
     * using methods from DBreports.
     *
     * @param url
     * @param rb
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {

        DBreports.findallreports();
        DBreports.findallcustdivs();
        Contacts.setItems(DBcontacts.getContactlist());
        TypeMonthTable.setItems(DBreports.getMonthlyreportsList());

        month.setCellValueFactory(new PropertyValueFactory<>("month"));
        type.setCellValueFactory(new PropertyValueFactory<>("type"));
        count.setCellValueFactory(new PropertyValueFactory<>("count"));

        CustDivTable.setItems(DBreports.getCustdivisionsList());
        division.setCellValueFactory(new PropertyValueFactory<>("division"));
        DivCount.setCellValueFactory(new PropertyValueFactory<>("count"));

        // TODO
    }

}
