/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Main;

import DBaccess.DBusers;
import Database.DBConnection;
import java.util.Locale;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 *  GUI-based scheduling desktop application
 * that uses JavaFX and a MySQL database for data manipulation.
 * Object-Oriented programming for ensuring the application’s scalability.
 * Advanced Exception Handling with input 
 * validation for a better user experience.
 * 
 * @author oldsk
 */
public class Software2 extends Application {

    /**
     * Sets the stage for launching the application
     * @param stage
     * @throws Exception
     */
    @Override
    public void start(Stage stage) throws Exception {

        Parent root = FXMLLoader.load(getClass().getResource("/View/Loginform.fxml"));

        Scene scene = new Scene(root);

        stage.setScene(scene);

        stage.show();

    }

    /**
     * 
     * Launches the application
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       // Locale.setDefault(Locale.FRENCH);

        System.out.println(DBusers.rb.getString("Username"));
        DBConnection.openConnection();
        DBusers.findAllUsers();
        launch(args);
        // TODO code application logic here
    }

}
