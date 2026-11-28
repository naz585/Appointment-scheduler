/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 * 
 * the user class to make user objects
 *
 * @author oldsk
 */
public class User {
    
    private int id;
    private String userName;
    private String password;
  
    /**
     *
     * user constructor
     * @param id user id integer
     * @param userName user name string
     * @param password user password string
     */
    public User(int id, String userName, String password){
        this.id = id;
        this.userName = userName;
        this.password = password;
        
                
        
    }

    /**
     *
     * gets the user id of the user object
     * @return id
     */
    public int getId() {
        return id;
    }

    /**
     * gets the user name of the user object
     * @return userName
     */
    public String getUserName() {
        return userName;
    }

    /**
     * gets the user password of the user object
     * @return password
     */
    public String getPassword() {
        return password;
    }

    /**
     * changes how the object is viewed
     * @return id
     */
    @Override
    public String toString(){
      return(""+id);
    }
    
}
