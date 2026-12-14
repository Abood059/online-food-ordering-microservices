package com.foodordering.delivery.repository;

import com.foodordering.delivery.model.DeliveryTask;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeliveryTaskRepository extends JpaRepository<DeliveryTask, String> {
}
