# Online Food Ordering System - Microservices Architecture (Spring Boot)

مشروع تطبيقي لمساق **هندسة البرمجيات المتقدمة (SDEV 4304)** يطبق مفاهيم الخدمات المصغرة (Bounded Contexts, Aggregates, Hidden vs. Shared Models, Database per Service, Synchronous REST, Asynchronous Event-Driven Communication via RabbitMQ).

## الخدمات المصغرة (Microservices)

| الخدمة | المنفذ | قاعدة البيانات | نمط التواصل |
|---|---|---|---|
| `order-service` | `8080` | H2 (`orderdb`) | REST Client + RabbitMQ Producer/Consumer |
| `customer-service` | `8081` | H2 (`customerdb`) | REST API |
| `restaurant-service` | `8082` | H2 (`restaurantdb`) | REST API + RabbitMQ Consumer/Producer |
| `payment-service` | `8083` | H2 (`paymentdb`) | REST API |
| `delivery-service` | `8084` | H2 (`deliverydb`) | REST API + RabbitMQ Consumer/Producer |

## المتطلبات
- Java 17 (JDK 17)
- Apache Maven 3.8+
- RabbitMQ (يمكن تشغيله عبر Docker Compose أو تثبيته محلياً على المنفذ `5672`)

## خطوات التشغيل السريع (أمر واحد)

### الطريقة الأولى (الأسهل - Docker Compose للنظام بالكامل):
يشغّل هذا الأمر الواحد **RabbitMQ + الخدمات المصغرة الخمس** دفعة واحدة:
```bash
docker compose up --build
```
ولإيقاف النظام بالكامل:
```bash
docker compose down
```

### الطريقة الثانية (تشغيل محلي بسكربت واحد عبر Maven):
- **على Windows:** اضغط مرتين على `start-all.bat` أو نفّذ `start-all.bat` من موجه الأوامر.
- **على Linux / macOS:** نفّذ `./start-all.sh` وللإيقاف `./stop-all.sh`.

لوحة إدارة RabbitMQ ستكون متاحة على: `http://localhost:15672` (`guest` / `guest`).

## توثيق الواجهات (OpenAPI / Swagger UI)
كل خدمة تعرض واجهة Swagger UI تلقائياً:
- Order Service: `http://localhost:8080/swagger-ui.html`
- Customer Service: `http://localhost:8081/swagger-ui.html`
- Restaurant Service: `http://localhost:8082/swagger-ui.html`
- Payment Service: `http://localhost:8083/swagger-ui.html`
- Delivery Service: `http://localhost:8084/swagger-ui.html`

## سيناريو الاختبار الكامل (End-to-End)

### الخطوة 1: إنشاء طلب جديد (Order Service)
يتحقق `order-service` متزامناً من العميل `cust-101` والمطعم `rest-05` ثم يخصم الدفع من `payment-service`، وبعد النجاح ينشر حدث `order.paid` عبر RabbitMQ:
```bash
curl -X POST http://localhost:8080/api/v1/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": "cust-101",
    "restaurantId": "rest-05",
    "discountCode": "WELCOME10",
    "items": [
      { "menuItemId": "item-12", "quantity": 2 },
      { "menuItemId": "item-19", "quantity": 1 }
    ]
  }'
```
احفظ قيمة `orderId` من الرد (مثلاً `ord-2025-xxxx`).

### الخطوة 2: التحقق من وصول الطلب للمطبخ ثم إعلان جاهزيته (Restaurant Service)
```bash
curl http://localhost:8082/api/v1/kitchen-orders
curl -X POST http://localhost:8082/api/v1/kitchen-orders/<ORDER_ID>/ready
```
سينشر المطعم حدث `order.ready` ليستقبله كل من `order-service` (لتحديث الحالة إلى `READY_FOR_DELIVERY`) و`delivery-service` (لتعيين سائق متاح مثل `drv-14`).

### الخطوة 3: التحقق من مهمة التوصيل ثم إتمام التسليم (Delivery Service)
```bash
curl http://localhost:8084/api/v1/deliveries
curl -X POST http://localhost:8084/api/v1/deliveries/<ORDER_ID>/complete
```
ستنشر خدمة التوصيل حدث `order.delivered` ليستقبله `order-service` ويحدّث حالة الطلب النهائية إلى `DELIVERED`.

### الخطوة 4: التحقق من الحالة النهائية للطلب
```bash
curl http://localhost:8080/api/v1/orders/<ORDER_ID>
```
# online-food-ordering-microservices
