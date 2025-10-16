package com.example.listycity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link CityList}.
 */
class CityListTest {

    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    @Test
    void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());

        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);

        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    @Test
    void testAddException() {
        CityList cityList = mockCityList();
        City dup = new City("Edmonton", "Alberta");
        assertThrows(IllegalArgumentException.class, () -> cityList.add(dup));
    }

    @Test
    void testHasCity() {
        CityList cityList = mockCityList();
        City city = new City("Calgary", "Alberta");

        assertTrue(cityList.hasCity(mockCity()));
        assertFalse(cityList.hasCity(city));
    }

    @Test
    void testDelete() {
        CityList cityList = mockCityList();
        City edmonton = mockCity();

        assertTrue(cityList.hasCity(edmonton));
        cityList.delete(edmonton);
        assertFalse(cityList.hasCity(edmonton));
        assertEquals(0, cityList.countCities());
    }

    @Test
    void testDeleteException() {
        CityList cityList = mockCityList();
        City city = new City("Toronto", "Ontario");
        assertThrows(IllegalArgumentException.class, () -> cityList.delete(city));
    }

    @Test
    void testCountCities() {
        CityList cityList = mockCityList();
        City regina = new City("Regina", "Saskatchewan");
        cityList.add(regina);

        assertEquals(2, cityList.countCities());
    }

    @Test
    void testGetCities() {
        CityList cityList = mockCityList();

        // With only Edmonton present, it should be first
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));

        // Add a city that sorts before "Edmonton"
        City charlottetown = new City("Charlottetown", "Prince Edward Island");
        cityList.add(charlottetown);

        // Now Charlottetown should come first, then Edmonton
        assertEquals(0, charlottetown.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }
}
