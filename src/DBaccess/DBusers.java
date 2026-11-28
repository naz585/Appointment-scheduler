/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DBaccess;

import Database.DBConnection;
import Model.User;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Locale;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * 
 * handles logic for user fields and window
 * 
 * @author oldsk
 */
public class DBusers {

    private static ObservableList<User> userList = FXCollections.observableArrayList();
    private static int currentUserid;
    private static String currentUsername;

    /**
     * Handles the String language of the login window
     *
     */
    public static ResourceBundle rb = ResourceBundle.getBundle("ResourceBundles/Login", Locale.getDefault());

    /**
     * uses an sql query string to find all users on the database
     * users table. using the data received, it creates a
     * user object.
     * stores the object in an observable list
     *
     */
    public static void findAllUsers() {

        try {
            String sql = "SELECT * from users";

            PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql);

            ResultSet rs = ps.executeQuery(sql);
            while (rs.next()) {
                System.out.println(rs.getInt("User_ID") + "  " + rs.getString("User_Name") + "  " + rs.getString("Password"));

                User newUser = new User(rs.getInt("User_ID"), rs.getString("User_Name"), rs.getString("Password"));
                userList.add(newUser);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

    }

    /**
     *
     * gets the list of all user objects
     * in userList
     * @return userList
     */
    public static ObservableList<User> getUserList() {
        return userList;
    }

    /**
     * finds user with the same id
     * @param id user id integer
     * @return matching user object
     */
    public static User userName(int id) {

        for (User i : userList) {
            if (i.getId() == id) {
                return i;
            }

        }
        return null;
    }

    /**
     *
     * checks if user name string is correct
     * @param userName username string
     * @return true if correct, false if not
     * @throws IOException
     */
    public static boolean nameAuthenticator(String userName) throws IOException {
        

        for (User i : userList) {
            if (i.getUserName().equals(userName)) {
        
                    currentUserid = i.getId();
                    currentUsername = i.getUserName();
                    return true;
            }
        }

        return false;
    }
    
    /**
     *
     * checks if password string of the username is correct
     * @param userName username string
     * @param pass password string
     * @return true if password and username is correct, false if either one is not.
     * @throws IOException
     */
    public static boolean passAuthenticator(String userName, String pass) throws IOException {
 
             for (User i : userList) {
            if (i.getUserName().equals(userName)) {
                if(i.getPassword().equals(pass)){
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * 
     * @return the current user id logged in
     */
    public static int getCurrentUser() {
        return currentUserid;
    }

    /**
     *
     * @return the current user name logged in
     */
    public static String getCurrentUsername() {
        return currentUsername;
    }

}
