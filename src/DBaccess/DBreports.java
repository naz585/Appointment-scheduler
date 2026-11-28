/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DBaccess;

import Database.DBConnection;
import Model.Appointment;
import Model.Contact;
import Model.Report;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 *
 * Handles logic for all report forms and window
 * 
 * @author oldsk
 */
public class DBreports {

    /**
     *
     * observable list storing report objects
     * 
     */
    public static ObservableList<Report> MonthlyreportsList = FXCollections.observableArrayList();

    /**
     * 
     * observable list storing report objects
     *
     */
    public static ObservableList<Report> CustdivisionsList = FXCollections.observableArrayList();

    /**
     * 
     * observable list for storing Appointment objects
     *
     */
    public static ObservableList<Appointment> ContactSchedule = FXCollections.observableArrayList();

    /**
     *
     * uses an sql query string to find appointments of every type in each
     * month from the database appointments table. using the data recieved,
     * it creates a report object and stores it in an observable list.
     * 
     * 
     */
    public static void findallreports() {
        MonthlyreportsList.clear();
        try {
            String sql = "Select MONTHNAME(start) as month, type , count(type) "
                    + "FROM client_schedule.appointments "
                    + "group by month, type "
                    + "order by month ";

            PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql);

            ResultSet rs = ps.executeQuery(sql);
            while (rs.next()) {
                String month = rs.getString("month");
                String type = rs.getString("type");
                int count = rs.getInt("count(type)");
                MonthlyreportsList.add(new Report(month, type, count));

            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    /**
     * 
     * gets the list of all report objects in monthlyreportList
     * 
     * @return MonthlyreportsList
     */
    public static ObservableList<Report> getMonthlyreportsList() {
        return MonthlyreportsList;
    }

    /**
     * 
     * uses an sql query string to find hte number of divisions appearing in the
     * customers table. using the data recieved,
     * it creates a report object and stores it in an observable list.
     * 
     * 
     * @return
     */
    public static ObservableList<Report> findallcustdivs() {
        CustdivisionsList.clear();
        try {
            String sql = "SELECT first_level_divisions.Division, count(Division) "
                    + "FROM customers "
                    + "join first_level_divisions "
                    + "on customers.Division_ID = first_level_divisions.Division_ID "
                    + "join countries "
                    + "on countries.Country_ID = first_level_divisions.COUNTRY_ID "
                    + "group by first_level_divisions.Division; ";

            PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql);

            ResultSet rs = ps.executeQuery(sql);
            while (rs.next()) {
                String division = rs.getString("Division");
                int count = rs.getInt("count(Division)");
                CustdivisionsList.add(new Report(division, count));

            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return CustdivisionsList;
    }

    /**
     * gets the list of all report objects in CustdivisionsList
     * @return CustdivisionsList
     */
    public static ObservableList<Report> getCustdivisionsList() {
        return CustdivisionsList;
    }

    /**
     * clears the ContactSchedule list 
     * looks for all appointments with the same contact name string.
     * adds it to the ContactSchedule list
     * @param name Contact name String
     */
    public static void addContectAppts(Contact name) {
            ContactSchedule.clear();
        for (Appointment i : DBappointments.getAllappointments()) {
            if (i.getContactName().contains(name.getContactName())) {
                ContactSchedule.add(i);
            }
        }

    }

    /**
     * gets the list of all Appointment objects in ContactSchedule
     * 
     * @return ContactSchedule
     */
    public static ObservableList<Appointment> getContactSchedule() {
        return ContactSchedule;
    }

}
