package com.example.listycity;

import java.util.Objects;

/**
 * This class represents a City with a name and province.
 */
public class City implements Comparable {

    /** The name of the city */
    private String city;

    /** The province the city belongs to */
    private String province;

    /**
     * Constructor for City
     * @param city the name of the city
     * @param province the province the city is in
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the city name
     * @return city name as a String
     */
    public String getCityName() {
        return this.city;
    }

    /**
     * Returns the province name
     * @return province name as a String
     */
    public String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this city to another city by name
     * @param o the other city object
     * @return 0 if equal, negative if less, positive if greater
     */
    @Override
    public int compareTo(Object o) {
        City other = (City) o;
        return this.city.compareTo(other.getCityName());
    }

    /**
     * Checks equality based on city name and province
     * @param o the object to compare
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City other = (City) o;
        return Objects.equals(city, other.city) &&
                Objects.equals(province, other.province);
    }

    /**
     * Returns hash code based on city and province
     * @return hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }
}