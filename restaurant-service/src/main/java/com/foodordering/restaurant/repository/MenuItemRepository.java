package com.foodordering.restaurant.repository;

import com.foodordering.restaurant.model.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MenuItemRepository extends JpaRepository<MenuItem, String> {
    List<MenuItem> findByRestaurantId(String restaurantId);
    Optional<MenuItem> findByMenuItemIdAndRestaurantId(String menuItemId, String restaurantId);
}
