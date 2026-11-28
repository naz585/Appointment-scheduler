/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DBaccess;

import Database.DBConnection;
import Model.Contact;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * Handles Logic for all Contact fields
 * @author oldsk
 */
public class DBcontacts {
    
    /**
     * observable list storing all contact objects
     */
    public static ObservableList<Contact> contactlist = FXCollections.observableArrayList();
   
    /**
     * uses an sql string to
     * finds all appointments on the database contacts table.
     * Using the data received, it creates a contact object
     * Stores the object in contactlist
     */
    public static void findAllcontacts() {
        try {
            String sql = "SELECT * from contacts";

            PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql);

            ResultSet rs = ps.executeQuery(sql);
            while (rs.next()) {
                

                Contact loadContact = new Contact(rs.getInt("Contact_ID"), rs.getString("Contact_Name"),
                        rs.getString("Email"));
                contactlist.add(loadContact);
                System.out.println(rs.getString("Contact_Name")+ " " + rs.getString("Email"));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    /**
     *
     * @return all objects stored in contactlist
     */
    public static ObservableList<Contact> getContactlist() {
        return contactlist;
    }
    
    /**
     * Looks for an object that matches the string
     * 
     * @param Name Contact name as a string
     * @return contact object that matches the string 
     */
    public static Contact contactName(String Name){
        for(Contact i: contactlist){
            if(i.getContactName().equals(Name)){
                return i;
            }
        }
        return null;
    }
    
}
