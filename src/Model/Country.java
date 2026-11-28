/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 * the country class to make country objects
 * @author oldsk
 */
public class Country {
    private int countryId;
    private String country;

    /**
     * country constructor
     * 
     * @param countryId country id integer
     * @param country country name string
     */
    public Country(int countryId, String country) {
        this.countryId = countryId;
        this.country = country;
    }

    /**
     * 
     * gets the country id of the country object
     * 
     * @return countryId
     */
    public int getCountryId() {
        return countryId;
    }

    /**
     *
     * gets the country name of the country object
     * @return country
     */
    public String getCountry() {
        return country;
    }
    
    /**
     *
     * changes how the object is viewed
     * 
     * @return country
     */
    @Override
    public String toString(){
        return(country);
    }
    
    
}
