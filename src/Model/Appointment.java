/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;


import java.time.LocalDateTime;


/**
 *
 * The Appointment class to make Appointment objects
 * @author oldsk
 */
public class Appointment {
    
    
    
    private int appointmentId;
    private String title;
    private String description;
    private String location;
    private String contactName;
    private String type;
    private LocalDateTime start;
    private LocalDateTime end;
    private int customerId;
    private int userId;
    private int contactId;

    /**
     *
     * Appointment constructor
     * @param appointmentId appointment id integer
     * @param title appointment title string
     * @param description appointment description string
     * @param location appointment location string
     * @param contactName Contact name string
     * @param type appointment type string
     * @param start appointment start time as a LocalDateTime
     * @param end appointment end time as a LocalDateTime
     * @param customerId appointment customer id integer
     * @param userId appointment user id integer
     * @param contactId appointment contact id integer
     */ 
    public Appointment(int appointmentId, String title, String description, String location, String contactName, String type, LocalDateTime start, LocalDateTime end, int customerId, int userId, int contactId) {
        this.appointmentId = appointmentId;
        this.title = title;
        this.description = description;
        this.location = location;
        this.contactName = contactName;
        this.type = type;
        this.start = start;
        this.end = end;
        this.customerId = customerId;
        this.userId = userId;
        this.contactId = contactId;
    }

    /**
     * gets the appointment id of the appointment object
     * @return appointment id
     */
    public int getAppointmentId() {
        return appointmentId;
    }

    /**
     * sets the appointment id of the appointment object
     * @param appointmentId taken from database
     */
    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    /**
     * gets the appointment title of the appointment object
     * @return appointment title
     */
    public String getTitle() {
        return title;
    }

    /**
     * sets the appointment title of the appointment object
     * @param title taken from the database
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * gets the appointment title of the appointment object
     * @return appointment description
     */
    public String getDescription() {
        return description;
    }

    /**
     *sets the appointment description of the appointment object
     * @param description taken from the database
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * gets the appointment description of the appointment object
     * @return appointment location
     */
    public String getLocation() {
        return location;
    }

    /**
     *sets the appointment location of the appointment object
     * @param location taken from the database
     */
    public void setLocation(String location) {
        this.location = location;
    }

    /**
     * gets the appointment location of the appointment object
     * @return appointment contactName
     */
    public String getContactName() {
        return contactName;
    }

    /**
     * sets the appointment contact Name of the appointment object
     * @param contactName taken from the database
     */
    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    /**
     * gets the appointment type of the appointment object
     * @return appointment type
     */
    public String getType() {
        return type;
    }

    /**
     * sets the appointment type of the appointment object
     * @param type taken from the database
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * gets the appointment start date and time of the appointment object
     * @return appointment start time
     */
    public LocalDateTime getStart() {
        return start;
    }

    /**
     * sets the appointment start date and time of the appointment object
     * @param start taken from the database
     */
    public void setStart(LocalDateTime start) {
        this.start = start;
    }

    /**
     *  gets the appointment end date and time of the appointment object
     * @return appointment end time
     */
    public LocalDateTime getEnd() {
        return end;
    }

    /**
     * sets the appointment end date and time of the appointment object
     * @param end taken from the database
     */
    public void setEnd(LocalDateTime end) {
        this.end = end;
    }

    /**
     * gets the appointment customer id of the appointment object
     * @return appointment customer id
     */
    public int getCustomerId() {
        return customerId;
    }

    /** 
     * sets the appointment customer id of the appointment object
     * @param customerId taken from the database
     */
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    /**
     * gets the appointment user id of the appointment object
     * @return appointment username
     */
    public int getUserId() {
        return userId;
    }

    /** 
     * sets the appointment user id of the appointment object
     * @param userId taken from the database
     */
    public void setUserId(int userId) {
        this.userId = userId;
    }

    /**
     * sets the appointment contact id of the appointment object
     * @return contact id
     */
    public int getContactId() {
        return contactId;
    }

    /**
     * sets the appointment contact id of the appointment object
     * @param contactId taken from the database
     */
    public void setContactId(int contactId) {
        this.contactId = contactId;
    }

   
    

    
    
}
