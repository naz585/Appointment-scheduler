/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DBaccess;

import Database.DBConnection;
import Model.Appointment;
import Model.Customer;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;

/**
 *
 * Handles Logic for all customer forms and windows
 * 
 * @author oldsk
 */
public class DBcustomers {

    /**
     *
     * 
     * observable list storing all customer objects
     * 
     */
    public static ObservableList<Customer> customerlist = FXCollections.observableArrayList();

    /**
     *
     * uses an sql query string to
     * find all customers on the database customer table.
     * Using the data received, it creates a customer object
     * Stores the object in an observable list.
     * 
     * 
     */
    public static void findAllcustomers() {
        try {
            customerlist.clear();
            String sql = "SELECT customers.*, first_level_divisions.Division, "
                    + "countries.Country "
                    + "FROM customers "
                    + "join first_level_divisions "
                    + "on customers.Division_ID = first_level_divisions.Division_ID "
                    + "join countries "
                    + "on countries.Country_ID = first_level_divisions.COUNTRY_ID ";

            PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql);

            ResultSet rs = ps.executeQuery(sql);
            while (rs.next()) {
                System.out.println(rs.getString("Customer_Name"));

                Customer loadCustomer = new Customer(rs.getInt("Customer_ID"), rs.getString("Customer_Name"),
                        rs.getString("Address"), rs.getString("Postal_Code"), rs.getString("Phone"), rs.getInt("Division_ID"),
                rs.getString("Division"), rs.getString("Country"));
                customerlist.add(loadCustomer);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        
    }

    /**
     *
     * gets the list of all customer objects
     * in customerlist
     * @return customerlist
     */
    public static ObservableList<Customer> getCustomerlist() {
        return customerlist;
    }

    /**
     * 
     * uses an sql query string to
     * insert a customer to the sql customers table.
     * 
     * @param name customer name string
     * @param address customer address string
     * @param postalcode customer postal code string
     * @param phone customer phone number string
     * @param divisionid customer division id integer
     */
    public static void AddCustomer(String name, String address, String postalcode, String phone, int divisionid) {
        
        System.out.println(name.isEmpty());
        
        
        try {
            String sql = "INSERT INTO customers (Customer_Name, Address, Postal_Code, "
                    + "Phone, Create_Date, Created_By, Last_Update, Last_Updated_By, Division_ID)"
                    + "Values (?, ?, ?, ?, NOW(), ?, NOW(), ?, ?) ";

            PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql);
            

            

//check who set creation date
            ps.setString(1, name);
            ps.setString(2, address);
            ps.setString(3, postalcode);
            ps.setString(4, phone);
            ps.setString(5, "script");
            ps.setString(6, "script");
            ps.setInt(7, divisionid);
            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
    /**
     *
     * uses an sql query string to
     * update a customer on the sql customers table.
     * 
     * 
     * @param custid customer id integer
     * @param name customer name string
     * @param address customer address string
     * @param postalcode customer postal code string
     * @param phone customer phone number string
     * @param divisionid customer division id integer
     */
    public static void updateCustomer(int custid, String name, String address, String postalcode, String phone, int divisionid) {
        
        
        
        
        try {
            String sql = "UPDATE customers "
                    + "SET Customer_Name = ?, Address = ?, Postal_Code = ?, "
                    + "Phone = ?, Last_Update = NOW(), Last_Updated_By = ?, Division_ID = ? "
                    + "Where Customer_ID = ?";

            PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql);

//check who set creation date
            ps.setString(1, name);
            ps.setString(2, address);
            ps.setString(3, postalcode);
            ps.setString(4, phone);
            ps.setString(5, DBusers.getCurrentUsername());
            ps.setInt(6, divisionid);
            ps.setInt(7, custid);
            ps.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        
        
        

    }
    
    /**
     * uses an sql query string to
     * delete a customer on the sql customers table
     * 
     * 
     * @param custid customer id integer
     * @param name customer name string
     */
    public static void deleteCustomer(int custid, String name) {
         Alert alert = new Alert(Alert.AlertType.NONE);
         boolean hasApp = false;
         
         
         for (Appointment i: DBappointments.getAllappointments()){
             if(i.getCustomerId() == custid){
                 hasApp = true;
             }
         }
         if(hasApp){
             alert.setAlertType(Alert.AlertType.ERROR);
            alert.setContentText("Customer has an appointment, "
                    + "please remove all the customer's appointments to delete customer.");
            alert.showAndWait();
             
         }
         else
         
        try {
            String sql = "DELETE FROM customers WHERE Customer_ID = ?";

            PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql);

//check who set creation date
            ps.setInt(1, custid);
            ps.executeUpdate();
            System.out.println("Successfully deleted");
            alert.setAlertType(Alert.AlertType.INFORMATION);
            alert.setContentText("Customer: "+ name
            + ", has been deleted.");
            alert.showAndWait();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
     
    /**
     * Looks for an object that matches the integer
     * 
     * @param id customer id as an integer
     * @return customer object that matches the integer
     */
    public static Customer customerid(int id){
        for (Customer i : customerlist) {
            if (i.getCustomerId() == id) {
                return i;
            }
        
    }
        return null;
    }

}
