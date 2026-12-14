package com.foodordering.restaurant.repository;

import com.foodordering.restaurant.model.KitchenOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KitchenOrderRepository extends JpaRepository<KitchenOrder, String> {
}
