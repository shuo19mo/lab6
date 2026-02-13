package com.example.listycity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable {

    /**
     * This is the name of the city.
     */
    private String city;

    /**
     * This is the name of the province.
     */
    private String province;

    /**
     * This is the constructor for City.
     * @param city
     * This is the city name
     * @param province
     * This is the province name
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * This returns the city name.
     * @return
     * Return the city name
     */
    String getCityName(){
        return this.city;
    }

    /**
     * This returns the province name.
     * @return
     * Return the province name
     */
    String getProvinceName(){
        return this.province;
    }

    /**
     * This compares two cities by their city name.
     * @param o
     * This is the other city object
     * @return
     * Return 0 if equal, negative if less, positive if greater
     */
    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName()); // this.city refers to the city name
    }

    /**
     * This checks whether two City objects are equal by comparing their city name and province name.
     * @param o
     * This is the other object to compare
     * @return
     * Return true if both city name and province name are equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        City other = (City) o;
        return city.equals(other.city) && province.equals(other.province);
    }

    /**
     * This returns the hash code for this City object based on city name and province name.
     * @return
     * Return the hash code
     */
    @Override
    public int hashCode() {
        int result = city.hashCode();
        result = 31 * result + province.hashCode();
        return result;
    }
}
