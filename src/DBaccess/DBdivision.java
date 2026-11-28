/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DBaccess;

import Database.DBConnection;
import Model.Division;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * Handles logic for all division fields
 *
 * @author oldsk
 */
public class DBdivision {

    /**
     *
     * observable list storing all division objects
     *
     */
    public static ObservableList<Division> divisionList = FXCollections.observableArrayList();

    /**
     *
     * observable list storing filtered division objects
     *
     */
    public static ObservableList<Division> filteredDivisionList = FXCollections.observableArrayList();

    /**
     *
     * uses an sql query string to find all divisions on the database
     * first-level-divisions table. using the data received, it creates a
     * division object.
     * stores the object in an observable list
     *
     *
     */
    public static void findAllDivision() {

        try {
            String sql = "SELECT * from first_level_divisions";

            PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Division newDivision = new Division(rs.getInt("Division_ID"), rs.getString("Division"), rs.getInt("Country_ID"));
                divisionList.add(newDivision);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

    }

    /**
     *
     * gets the list of all division objects in divisionlist
     *
     * @return division list
     */
    public static ObservableList<Division> getDivisionList() {
        return divisionList;
    }

    /**
     * clears the division list of any objects. checks all division objects that
     * matches a country id adds the objects to the filtereddivisionlist
     *
     * @param country country id integer
     * @return the filteredDivisionList with objects matching the country id
     */
    public static ObservableList<Division> filterDivision(int country) {
        filteredDivisionList.clear();
        for (Division i : divisionList) {
            if (i.getCountryId() == country) {
                filteredDivisionList.add(i);
            }
        }
        return filteredDivisionList;
    }

    /**
     *
     * looks for an object that matches the integer
     *
     * @param id division id integer
     * @return division object that matches the integer
     */
    public static Division divisionName(int id) {

        for (Division i : divisionList) {
            if (i.getDivisionId() == id) {
                return i;
            }

        }
        return null;
    }

    /**
     * 
     * gets the list of all division objects
     * in filteredDivisionList
     * @return filteredDivisionList
     */
    public static ObservableList<Division> getFilteredDivisionList() {
        return filteredDivisionList;
    }

}
