package com.codeandcry.restapi.restaurant;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.resilience.annotation.Retryable;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;
import java.util.Random;

@Service
public class RestaurantService {

    private static final Logger log = LoggerFactory.getLogger(RestaurantService.class);
    private final DataLoader dataLoader;
    private final Random random = new Random();
    private int retryNumber = 1;

    public RestaurantService(DataLoader dataLoader) {
        this.dataLoader = dataLoader;
    }

    @Retryable(
            maxAttempts = 3,
            includes = RestaurantApiException.class,
            delay = 1000, // 1 sec delay between retries
            multiplier = 2 // exponential backoff
    )
    public List<MenuItem> getMenusByRestaurantIdFromApi(String restaurantId) {
        log.info("Fetching menu from restaurant partner API with restaurant id = {}", restaurantId);
        //Simulate flaky external API (40% failure rate)
        if(random.nextDouble() < 0.4){
            log.warn("Restaurant partner API failed, will retry again, number of retry = {}", retryNumber++);
            throw new RestaurantApiException("Restaurant partner API is temporarily unavailable");
        }

        //Simulate Network Delay
        simulateDelay(Duration.ofMillis(200));

        Restaurant restaurant = dataLoader.getRestaurant(restaurantId);
        if(restaurant == null){
            throw new RestaurantApiException("Restaurant not found: " + restaurantId);
        }

        List<MenuItem> menus = restaurant.menuItemIds().stream()
                .map(dataLoader::getMenuItem)
                .filter(item -> item != null && item.available())
                .toList();

        log.info("Successfully fetched {} menu from restaurant {}", menus.size(), restaurant.name());
        retryNumber = 1;
        return menus;
    }

    private void simulateDelay(Duration duration) {
        try{
            Thread.sleep(duration.toMillis());
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }

    public List<Restaurant> getAllRestaurants() {
        return dataLoader.getRestaurants().values().stream().toList();
    }
}
