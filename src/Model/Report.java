/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 * The report class to make report objects
 * @author oldsk
 */
public class Report {

    private String month;
    private String type;
    private String division;
    private int count;

    /**
     *
     * report constructor
     * @param month report month string
     * @param type report type string
     * @param count report count integer
     */
    public Report(String month, String type, int count) {
        this.month = month;
        this.type = type;
        this.count = count;
    }

    /**
     * gets the month string of the report object
     * @return month
     */
    public String getMonth() {
        return month;
    }

    /**
     * 
     * sets the month string of the report object
     * 
     * @param month taken from database
     */
    public void setMonth(String month) {
        this.month = month;
    }

    /**
     *gets the type string of the report object
     * 
     * 
     * @return type
     */
    public String getType() {
        return type;
    }

    /**
     *
     * sets the type string of the report object
     * @param type taken from database
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * gets the count integer of the report object
     * 
     * @return count
     */
    public int getCount() {
        return count;
    }

    /**
     * sets the count integer of the report object
     * @param count taken from database
     */
    public void setCount(int count) {
        this.count = count;
    }

    /**
     *
     * report constructor
     * @param division
     * @param count taken from database
     */
    public Report(String division, int count) {
        this.division = division;
        this.count = count;
    }

    /**
     *
     * gets the division name string of the report object
     * @return
     */
    public String getDivision() {
        return division;
    }

    /**
     * 
     * sets the division name string of the report object
     *
     * @param division taken from database
     */
    public void setDivision(String division) {
        this.division = division;
    }

}
