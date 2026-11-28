/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DBaccess;

import Database.DBConnection;
import Model.Country;
import javafx.collections.ObservableList;
import java.sql.*;
import javafx.collections.FXCollections;
/**
 * 
 * Handles logic for all country fields
 * 
 * @author oldsk
 */
public class DBcountries {

    /**
     *
     * observable list storing all country objects
     * 
     */
    public static ObservableList<Country> clist = FXCollections.observableArrayList();
    
    /**
     *
     * uses an sql query string to
     * find all countries on the database countries table.
     * Using the data received, it creates a country object
     * stores the object in an observable list
     * 
     * 
     */
    public static void findAllCountries(){
        
        
        try{
            String sql = "SELECT * from countries";
            
            PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql);
            
            ResultSet rs = ps.executeQuery();
            
             while(rs.next()){
                 Country newCountry = new Country(rs.getInt("Country_ID"), rs.getString("Country"));
                 clist.add(newCountry);
             }
            
            
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        

    }

    /**
     * gets the list of all country objects
     * in clist
     * @return clist
     */
    public static ObservableList<Country> getClist() {
        return clist;
    }
    
    /**
     * 
     * Looks for an object that matches the integer
     * 
     * @param id contact id as an integer
     * @return contact object that matches the integer
     */
    public static Country countryName(int id){
        for(Country i:clist){
            if(i.getCountryId() == id){
                return i;
            }
        }
        return null;
    }
    
   
}
