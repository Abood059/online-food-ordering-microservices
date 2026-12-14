@echo off
docker compose up -d rabbitmq
timeout /t 8 /nobreak > nul
start "customer-service" cmd /k "cd customer-service && mvn spring-boot:run"
start "restaurant-service" cmd /k "cd restaurant-service && mvn spring-boot:run"
start "payment-service" cmd /k "cd payment-service && mvn spring-boot:run"
start "delivery-service" cmd /k "cd delivery-service && mvn spring-boot:run"
start "order-service" cmd /k "cd order-service && mvn spring-boot:run"
