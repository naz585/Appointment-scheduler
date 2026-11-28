/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 * 
 * the division class to make division objects
 *
 * @author oldsk
 */
public class Division {
       
    private int divisionId;
    private String division;
    private int countryId;

    /**
     * division controller
     * @param divisionId division id integer
     * @param division division name string
     * @param countryId division country id integer
     */
    public Division(int divisionId, String division, int countryId) {
        this.divisionId = divisionId;
        this.division = division;
        this.countryId = countryId;
    }

    /**
     * gets the division id of the division object
     * @return division id
     */
    public int getDivisionId() {
        return divisionId;
    }

    /**
     * gets the division name of the division object
     *  
     * @return division
     */
    public String getDivision() {
        return division;
    }

    /**
     * gets the division country id of the division object
     * 
     * @return countryId
     */
    public int getCountryId() {
        return countryId;
    }
            
    /**
     *
     * changes how the objected is viewed
     * @return division
     */
    @Override
    public String toString(){
        return(division);
    }
    
}
