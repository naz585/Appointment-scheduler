/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 * The Contact class to make contact objects
 * @author oldsk
 */
public class Contact {
    private int contactId;
    private String contactName;
    private String email;

    /**
     * contact constructor
     * @param contactId contact id integer
     * @param contactName contact name string
     * @param email contact email string
     */
    public Contact(int contactId, String contactName, String email) {
        this.contactId = contactId;
        this.contactName = contactName;
        this.email = email;
    }

    /**
     * gets the contact id of the contact object
     * @return contactId
     */
    public int getContactId() {
        return contactId;
    }

    /**
     * gets the contact id of the contact object
     * @return contactName
     */
    public String getContactName() {
        return contactName;
    }

    /**
     * gets the contact id of the contact object
     * @return email
     */
    public String getEmail() {
        return email;
    }
    
    /**
     * changes how the objected is viewed
     * @return contactName
     */
    @Override
    public String toString(){
        return(contactName);
    }
    
}
