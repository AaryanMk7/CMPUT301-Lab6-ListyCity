package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Keeps track of a list of {@link City} objects.
 */
public class CityList {

    /**
     * Backing store for cities.
     */
    private List<City> cities = new ArrayList<>();

    /**
     * Adds a city if it doesn't already exist; otherwise throws {@link IllegalArgumentException}.
     *
     * @param city candidate city to add
     * @throws IllegalArgumentException if the city already exists in the list
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException("City already exists: " + city);
        }
        cities.add(city);
    }

    /**
     * Checks whether the given city exists in the list.
     *
     * @param city the city to check
     * @return true if the city exists, false otherwise
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Removes the given city from the list if present;
     * otherwise throws an {@link IllegalArgumentException}.
     *
     * @param city the city to delete
     * @throws IllegalArgumentException if the city is not found
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException("City not found: " + city);
        }
        cities.remove(city);
    }

    /**
     * Returns how many cities are currently in the list.
     *
     * @return the number of cities
     */
    public int countCities() {
        return cities.size();
    }

    /**
     * Returns a new list of cities sorted by city name (ascending).
     *
     * @return sorted copy of the cities
     */
    public List<City> getCities() {
        List<City> list = new ArrayList<>(cities);
        Collections.sort(list);
        return list;
    }
}
