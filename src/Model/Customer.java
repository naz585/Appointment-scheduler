/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 * 
 * the customer class to make customer objects
 *
 * @author oldsk
 */
public class Customer {
    private int customerId;
    private String customerName;
    private String address;
    private String postalCode;
    private String phone;
    private int divisionId;
    private String division;
    private String countries;

    /**
     * customer constructor
     * @param customerId customer id integer
     * @param customerName customer name string
     * @param address customer address string
     * @param postalCode customer postal code string
     * @param phone customer phone number string
     * @param divisionId customer division id integer
     * @param division customer division name string
     * @param countries customer country string
     */
    public Customer(int customerId, String customerName, String address, String postalCode, String phone, int divisionId, String division, String countries) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.address = address;
        this.postalCode = postalCode;
        this.phone = phone;
        this.divisionId = divisionId;
        this.division = division;
        this.countries = countries;
    }

    /**
     * get the customer id of the customer object
     * @return customerId
     */
    public int getCustomerId() {
        return customerId;
    }

    /**
     * set the customer id of the customer object
     * @param customerId taken from database
     */
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    /**
     * get the customer name of the customer object
     * @return customerName
     */
    public String getCustomerName() {
        return customerName;
    }

    /**
     * set the customer name of the customer object
     * @param customerName taken from database
     */
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    /**
     * 
     * get the customer address of the customer object
     * @return address
     */
    public String getAddress() {
        return address;
    }

    /**
     * set the customer address of the customer object
     * @param address taken from database
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * get the customer postal name of the customer object
     * @return postalCode
     */
    public String getPostalCode() {
        return postalCode;
    }

    /**
     * set the customer postal name of the customer object
     * @param postalCode taken from database
     */
    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    /**
     * get the customer phone number of the customer object
     * @return phone
     */
    public String getPhone() {
        return phone;
    }

    /**
     * set the customer phone number of the customer object
     * @param phone taken from database
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * get the customer division id of the customer object
     * @return divisionId
     */
    public int getDivisionId() {
        return divisionId;
    }

    /**
     * set the customer division id of the customer object
     * @param divisionId taken from database
     */
    public void setDivisionId(int divisionId) {
        this.divisionId = divisionId;
    }

    /**
     * get the customer division name of the customer object
     * @return division
     */
    public String getDivision() {
        return division;
    }

    /**
     * set the customer division name of the customer object
     * @param division taken from database
     */
    public void setDivision(String division) {
        this.division = division;
    }

    /**
     * get the customer country name of the customer object
     * @return countries
     */
    public String getCountries() {
        return countries;
    }

    /**
     * set the customer country name of the customer object
     * @param countries taken from database
     */
    public void setCountries(String countries) {
        this.countries = countries;
    }
   
    /**
     * changes how the object is viewed
     * @return customerId
     */
    @Override
    public String toString(){
        return(""+customerId);
    }
    
    
}
