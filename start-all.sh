#!/usr/bin/env bash
set -e
docker compose up -d rabbitmq
mkdir -p logs
for svc in customer-service restaurant-service payment-service delivery-service order-service; do
  (cd "$svc" && mvn spring-boot:run > "../logs/$svc.log" 2>&1) &
  echo $! >> logs/pids.txt
done
echo "All 5 services started. Logs are in ./logs/"
