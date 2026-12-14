package com.foodordering.delivery.service;

import com.foodordering.delivery.dto.DriverSummaryDto;
import com.foodordering.delivery.dto.OrderDeliveredEvent;
import com.foodordering.delivery.dto.OrderReadyEvent;
import com.foodordering.delivery.messaging.DeliveryEventPublisher;
import com.foodordering.delivery.model.DeliveryTask;
import com.foodordering.delivery.model.Driver;
import com.foodordering.delivery.repository.DeliveryTaskRepository;
import com.foodordering.delivery.repository.DriverRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class DeliveryService {

    private final DriverRepository driverRepository;
    private final DeliveryTaskRepository deliveryTaskRepository;
    private final DeliveryEventPublisher eventPublisher;

    public DeliveryService(DriverRepository driverRepository,
                           DeliveryTaskRepository deliveryTaskRepository,
                           DeliveryEventPublisher eventPublisher) {
        this.driverRepository = driverRepository;
        this.deliveryTaskRepository = deliveryTaskRepository;
        this.eventPublisher = eventPublisher;
    }

    public void assignDriverForReadyOrder(OrderReadyEvent event) {
        if (event == null || event.getOrderId() == null) {
            return;
        }
        Optional<Driver> availableDriver = driverRepository.findFirstByAvailableTrue();
        String assignedDriverId = "UNASSIGNED";
        String status = "PENDING_DRIVER";

        if (availableDriver.isPresent()) {
            Driver driver = availableDriver.get();
            driver.setAvailable(false);
            driverRepository.save(driver);
            assignedDriverId = driver.getDriverId();
            status = "OUT_FOR_DELIVERY";
        }

        DeliveryTask task = new DeliveryTask(
                event.getOrderId(),
                event.getRestaurantId(),
                event.getPickupAddress(),
                event.getDeliveryAddress(),
                assignedDriverId,
                status,
                null
        );
        deliveryTaskRepository.save(task);
    }

    public Optional<DeliveryTask> completeDelivery(String orderId) {
        Optional<DeliveryTask> optionalTask = deliveryTaskRepository.findById(orderId);
        if (optionalTask.isEmpty()) {
            return Optional.empty();
        }

        DeliveryTask task = optionalTask.get();
        String deliveredAt = Instant.now().toString();
        task.setStatus("DELIVERED");
        task.setDeliveredAt(deliveredAt);
        deliveryTaskRepository.save(task);

        if (task.getDriverId() != null) {
            driverRepository.findById(task.getDriverId()).ifPresent(driver -> {
                driver.setAvailable(true);
                driverRepository.save(driver);
            });
        }

        OrderDeliveredEvent deliveredEvent = new OrderDeliveredEvent(
                "evt-" + UUID.randomUUID().toString().substring(0, 8),
                "OrderDeliveredEvent",
                task.getOrderId(),
                task.getDriverId(),
                deliveredAt
        );
        eventPublisher.publishOrderDelivered(deliveredEvent);
        return Optional.of(task);
    }

    public List<DeliveryTask> getAllDeliveries() {
        return deliveryTaskRepository.findAll();
    }

    public Optional<DeliveryTask> getDeliveryByOrderId(String orderId) {
        return deliveryTaskRepository.findById(orderId);
    }

    public List<DriverSummaryDto> getAllDrivers() {
        return driverRepository.findAll().stream()
                .map(d -> new DriverSummaryDto(d.getDriverId(), d.getName(), d.isAvailable()))
                .toList();
    }
}
