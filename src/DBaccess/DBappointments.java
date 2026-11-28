/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DBaccess;

import java.sql.Timestamp;
import Database.DBConnection;
import Model.Appointment;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoField;
import static java.time.temporal.ChronoUnit.MINUTES;
import java.util.TimeZone;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;

/**
 * 
 * Handles Logic for all appointment forms and windows
 *
 * @author oldsk
 */
public class DBappointments {

    /**
     * observable list storing all appointment objects
     */
    public static ObservableList<Appointment> appointmentlist = FXCollections.observableArrayList();

    /**
     * observable list storing filtered appointment objects
     */
    public static ObservableList<Appointment> filteredAppointmentlist = FXCollections.observableArrayList();

    /**
     * takes in a local date to create a zonedDatetime of the office opening hour
     * @param date used to create a zoned date time
     * @return converted zonedDateTime to LocalDateTime
     */
    public static LocalDateTime getOfficeOpenhour(LocalDate date) {

        LocalDate OfficeDate = date;
        LocalTime officeTime = LocalTime.of(8, 0);
        ZoneId officeZoneId = ZoneId.of("America/New_York");

        ZonedDateTime officeOpeningtimeZDT
                = ZonedDateTime.of(OfficeDate, officeTime, officeZoneId);
        ZoneId localZoneId = ZoneId.of(TimeZone.getDefault().getID());

        Instant officeToGMTInstant = officeOpeningtimeZDT.toInstant();

        ZonedDateTime officeTZtoLocalTZ
                = officeOpeningtimeZDT.withZoneSameInstant(localZoneId);

        System.out.println();
        System.out.println(officeOpeningtimeZDT);
        System.out.println(officeTZtoLocalTZ);
        return officeTZtoLocalTZ.toLocalDateTime();

    }

    /**
     * adds 14 hours to the office open hour
     * @param date used for getOfficeOpenhour method
     * @return LocalDateTime
     */
    public static LocalDateTime getOfficeClosehour(LocalDate date) {
        return getOfficeOpenhour(date).plusHours(14);
    }

    /**
     * 
     * uses an sql query string to
     * finds all appointments on the database appointments table.
     * Using the data received, it creates an appointment object
     * Stores the object in an observable list
     * 
     * 
     */
    public static void findAllappointments() {
        try {
            appointmentlist.clear();
            String sql = "SELECT appointments.Appointment_ID, appointments.Title, appointments.Description, "
                    + "appointments.Location, contacts.Contact_Name, appointments.Type, appointments.Start, "
                    + "appointments.End, appointments.Customer_ID, appointments.User_ID, appointments.Contact_ID "
                    + "FROM appointments "
                    + "inner join contacts on appointments.Contact_ID = contacts.Contact_ID";
            ZoneId zone = ZoneId.systemDefault();
            PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql);

            ResultSet rs = ps.executeQuery(sql);
            while (rs.next()) {
                System.out.println(rs.getInt("Appointment_ID"));
                Appointment newAppointment = new Appointment(rs.getInt("Appointment_ID"),
                        rs.getString("Title"), rs.getString("Description"), rs.getString("Location"), rs.getString("Contact_Name"), rs.getString("Type"),
                        rs.getTimestamp("Start").toLocalDateTime(),
                        rs.getTimestamp("End").toLocalDateTime(),
                        rs.getInt("Customer_ID"), rs.getInt("User_ID"), rs.getInt("Contact_ID"));

                appointmentlist.add(newAppointment);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
       
    }

    /**
     * gets the list of all appointment objects
     * in appointmentlist
     * @return appointmentlist
     */
    public static ObservableList<Appointment> getAllappointments() {

        return appointmentlist;
    }

    /**
     * 
     * uses an sql query string to
     * insert an appointment on the sql appointments table.
     * 
     * 
     * @param title appointment title string
     * @param description appointment description string
     * @param location appointment location string
     * @param type appointment type string
     * @param start appointment start time as a LocalDateTime
     * @param end appointment end time as a LocalDateTime
     * @param user appointment username string
     * @param custid appointment customer id integer
     * @param userid appointment user id integer
     * @param conid appointment contact id integer
     */
    public static void AddAppointment(String title, String description, String location, String type,
            LocalDateTime start, LocalDateTime end, String user, int custid, int userid, int conid) {
        Alert alert = new Alert(Alert.AlertType.NONE);
        try {
            String sql = "INSERT INTO appointments (Title, Description, Location,  "
                    + "Type, Start, End, Create_Date, Created_By, Last_Update, Last_Updated_By, "
                    + "Customer_ID, User_ID, Contact_ID) "
                    + "Values (?, ?, ?, ?, ?, ?, NOW(), ?, NOW(), ?, ?, ?, ?) ";

            PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql);

//check who set creation date
            ps.setString(1, title);
            ps.setString(2, description);
            ps.setString(3, location);
            ps.setString(4, type);
            ps.setTimestamp(5, Timestamp.valueOf(start));
            ps.setTimestamp(6, Timestamp.valueOf(end));
            ps.setString(7, user);
            ps.setString(8, user);
            ps.setInt(9, custid);
            ps.setInt(10, userid);
            ps.setInt(11, conid);

            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    /**
     *
     * uses an sql query string to
     * update an appointment on the sql appointments table.
     * 
     * @param appointmentId appointment id integer
     * @param title appointment title string
     * @param description appointment description string
     * @param location appointment location string
     * @param type appointment type string
     * @param start appointment start time as a LocalDateTime
     * @param end appointment end time as a LocalDateTime
     * @param user appointment username string
     * @param custid appointment customer id integer
     * @param userid appointment user id integer
     * @param conid appointment contact id integer
     */
    public static void updateAppointment(int appointmentId, String title, String description, String location, String type,
            LocalDateTime start, LocalDateTime end, String user, int custid, int userid, int conid) {

        try {
            String sql = "UPDATE appointments "
                    + "SET Title = ?, Description = ?, Location = ?, "
                    + "Type = ?, Start = ?, End = ?, "
                    + " Last_Update = NOW(), Last_Updated_By = ?, Customer_ID = ?, "
                    + "User_ID = ?, Contact_ID = ? "
                    + "Where Appointment_ID = ?";

            PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql);

            ps.setString(1, title);
            ps.setString(2, description);
            ps.setString(3, location);
            ps.setString(4, type);
            ps.setTimestamp(5, Timestamp.valueOf(start));
            ps.setTimestamp(6, Timestamp.valueOf(end));
            ps.setString(7, user);
            ps.setInt(8, custid);
            ps.setInt(9, userid);
            ps.setInt(10, conid);
            ps.setInt(11, appointmentId);
            ps.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

    }

    /**
     * uses an sql query string to
     * delete an appointment on the sql appointments table.
     * 
     * @param apptid appointment id integer 
     * used to locate appointment for deletion.
     */
    public static void deleteAppointment(int apptid) {
        try {
            String sql = "DELETE FROM appointments WHERE Appointment_ID = ?";

            PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql);

            ps.setInt(1, apptid);
            ps.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

    }

    /**
     * method to check if an appointment start and end time
     * are within office hours
     * @param start appointment start time as LocalDateTime
     * @param end appointment end time as LocalDateTime
     * @return true if outside office hours, false if within office hours
     */
    public static boolean apptOutsidehours(LocalDateTime start, LocalDateTime end) {
        return start.isBefore(DBappointments.getOfficeOpenhour(start.toLocalDate()))
                || start.isAfter(DBappointments.getOfficeClosehour(start.toLocalDate()))
                || end.isBefore(DBappointments.getOfficeOpenhour(start.toLocalDate()))
                || end.isAfter(DBappointments.getOfficeClosehour(start.toLocalDate()))
                || start.isAfter(end) || start.isBefore(LocalDateTime.now());

    }

    /**
     * 
     * 
     * LAMDA EXPRESSION: lamda expression was used for filtering appointment list
     * of the current month. Instead of having to create another method we can use
     * the lamda expression to implement the filtered list right away and save some
     * lines of code.
     * 
     */
    public static ObservableList<Appointment> filteredAppListmonth = appointmentlist.filtered(a -> {
        LocalDateTime now = LocalDateTime.now();
        return a.getStart().getMonth() == now.getMonth()
                && a.getStart().getYear() == now.getYear();
    });
       
    /**
     *
     * LAMDA EXPRESSION: lamda expression was also used for filtering appointment list
     * of the current week. Instead of having to create another method we can use
     * the lamda expression to implement the filtered list right away and save some
     * lines of code.
     * 
     * 
     */
    public static ObservableList<Appointment> filteredAppListweek = appointmentlist.filtered(a -> {
        LocalDateTime now = LocalDateTime.now();
        return a.getStart().get(ChronoField.ALIGNED_WEEK_OF_YEAR) == now.get(ChronoField.ALIGNED_WEEK_OF_YEAR)
                && a.getStart().getYear() == now.getYear();
    });

    /**
     *
     * @return filtered appointment list
     */
    public static ObservableList<Appointment> getFilteredAppointmentlist() {
        return filteredAppointmentlist;
    }

    /**
     *  check for appointment overlap between two times.
     * @param start appointment start time as a LocalDateTime
     * @param end appointment end time as a LocalDateTime
     * @param id customer id integer
     * @return true if there's an overlap, false is not.
     */
    public static boolean apptOverlap(LocalDateTime start, LocalDateTime end, int id) {
        for (Appointment i : appointmentlist) {
            if (i.getCustomerId() == id && (start.isAfter(i.getStart()) && start.isBefore(i.getEnd())
                    || end.isAfter(i.getStart()) && end.isBefore(i.getEnd())
                    || start.isBefore(i.getStart()) && end.isAfter(i.getEnd())
                    || start.equals(i.getStart()) || end.equals(i.getEnd()))) {
                return true;
            }
        }
        return false;
    }

    /**
     * checks if an appointment is within 15 minutes of the system time
     * @return true if within 15 minutes, false if not.
     */
    public static boolean apptAlert() {
        LocalDateTime now = LocalDateTime.now();
        for (Appointment i : appointmentlist) {
            if (now.until(i.getStart(), MINUTES) <= 15 && now.until(i.getStart(), MINUTES) >= 0) {
                return true;
            }
        }
        return false;
    }

    /**
     * checks if an appointment is within 15 minutes of the system time
     * @return the appointment object 
     */
    public static Appointment apptComingup() {
        LocalDateTime now = LocalDateTime.now();
        for (Appointment i : appointmentlist) {
            System.out.println(now.until(i.getStart(), MINUTES));
            if (now.until(i.getStart(), MINUTES) <= 15 && now.until(i.getStart(), MINUTES) >= 0) {
                return i;
            }
        }
        return null;
    }

  
    /**
     * checks if String is in the right format
     * @param getText string used to parse into LocalDateTime
     * @return true if its in the correct format, false if not;
     */
    public static boolean isTime(String getText) {
        Alert alert = new Alert(Alert.AlertType.NONE);
        try {
            LocalDateTime parsedDateTimeS = LocalDateTime.parse(getText);

        } catch (DateTimeParseException nfe) {
            return false;
        }
        return true;

    }

}
