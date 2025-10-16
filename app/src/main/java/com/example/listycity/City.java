package com.example.listycity;

/**
 * Represents a city with a name and a province/state.
 * <p>
 * Implements {@link Comparable} so lists of cities can be sorted by city name.
 */
public class City implements Comparable<City> {

    /**
     * The city name (e.g., "Edmonton").
     */
    private String city;

    /**
     * The province or state name (e.g., "Alberta").
     */
    private String province;

    /**
     * Creates a new City.
     *
     * @param city     the city name
     * @param province the province/state name
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * @return the city name
     */
    public String getCityName() {
        return this.city;
    }

    /**
     * @return the province/state name
     */
    public String getProvinceName() {
        return this.province;
    }

    /**
     * Compares by city name lexicographically.
     *
     * @param other another City
     * @return negative, zero, or positive per {@link String#compareTo(String)}
     */
    @Override
    public int compareTo(City other) {
        return this.city.compareTo(other.getCityName());
    }

    /**
     * Two cities are considered equal if both city and province match exactly.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof City)) return false;
        City other = (City) obj;
        return this.city.equals(other.city) && this.province.equals(other.province);
    }

    @Override
    public int hashCode() {
        int result = city.hashCode();
        result = 31 * result + province.hashCode();
        return result;
    }

    @Override
    public String toString() {
        return city + ", " + province;
    }
}