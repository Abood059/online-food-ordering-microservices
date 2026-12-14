package com.foodordering.restaurant.config;

import com.foodordering.restaurant.model.MenuItem;
import com.foodordering.restaurant.model.Restaurant;
import com.foodordering.restaurant.repository.MenuItemRepository;
import com.foodordering.restaurant.repository.RestaurantRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RestaurantRepository restaurantRepository;
    private final MenuItemRepository menuItemRepository;

    public DataInitializer(RestaurantRepository restaurantRepository, MenuItemRepository menuItemRepository) {
        this.restaurantRepository = restaurantRepository;
        this.menuItemRepository = menuItemRepository;
    }

    @Override
    public void run(String... args) {
        if (restaurantRepository.count() == 0) {
            restaurantRepository.save(new Restaurant(
                    "rest-05",
                    "Al-Quds Grill",
                    "Gaza, Omar Al-Mukhtar St.",
                    "TAX-PS-99402",
                    8
            ));
        }
        if (menuItemRepository.count() == 0) {
            menuItemRepository.save(new MenuItem(
                    "item-12", "rest-05", "Grilled Chicken Meal", new BigDecimal("25.00"), true));
            menuItemRepository.save(new MenuItem(
                    "item-19", "rest-05", "Fresh Orange Juice", new BigDecimal("8.00"), true));
            menuItemRepository.save(new MenuItem(
                    "item-20", "rest-05", "Special Seafood Platter", new BigDecimal("60.00"), false));
        }
    }
}
