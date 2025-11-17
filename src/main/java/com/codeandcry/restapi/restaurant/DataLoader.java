package com.codeandcry.restapi.restaurant;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import tools.jackson.core.JacksonException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class DataLoader implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);
    private final JsonMapper jsonMapper;
    private final Map<String, Restaurant> restaurants = new ConcurrentHashMap<>();
    private final Map<String, MenuItem> menuItems = new ConcurrentHashMap<>();

    public DataLoader(JsonMapper jsonMapper) {
        this.jsonMapper = jsonMapper;
    }

    @Override
    public void run(String... args) throws Exception {
        log.info("Loading Restaurant and Menu data...");
        loadData();
        log.info("Restaurant and Menu Data loaded!");
    }

    private void loadData() {
        try{
            var restaurantResource = new ClassPathResource("data/restaurants.json");
            List<Restaurant> restaurantList = jsonMapper.readValue(restaurantResource.getInputStream(), new TypeReference<>() {});
            restaurantList.forEach(restaurant -> restaurants.put(restaurant.id(),restaurant));
            log.info("Restaurants loaded size = {}", restaurants.size());

            var menuResource = new ClassPathResource("data/menu-items.json");
            List<MenuItem> menuItemList = jsonMapper.readValue(menuResource.getInputStream(), new TypeReference<>() {});
            menuItemList.forEach(menuItem -> menuItems.put(menuItem.id(),menuItem));
            log.info("Menu items loaded size = {}", menuItems.size());

        } catch (JacksonException e) {
            log.error("Failed to load data from JSON files!", e);
            throw e;
        }
        catch(Exception e){
            throw new RuntimeException(e);
        }
    }

    public Map<String, Restaurant> getRestaurants() {
        return restaurants;
    }

    public Map<String, MenuItem> getMenuItems() {
        return menuItems;
    }

    public  Restaurant getRestaurant(String id) {
        return restaurants.get(id);
    }

    public  MenuItem getMenuItem(String id) {
        return menuItems.get(id);
    }
}
