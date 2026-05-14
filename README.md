# Microservice E-Commerce System

Spring Boot ve Spring Cloud teknolojileri kullanılarak geliştirilmiş profesyonel mikroservis tabanlı e-ticaret backend sistemi.

## Kullanılan Teknolojiler

- Java 17
- Spring Boot
- Spring Cloud
- Spring Security
- Spring Cloud Gateway
- Netflix Eureka
- OpenFeign
- RabbitMQ
- PostgreSQL
- Docker
- JWT Authentication
- Maven

---

# Mikroservisler

## 1. Discovery Server

Netflix Eureka kullanılarak geliştirilmiş servis kayıt sistemi.

```text
Port: 8761
2. API Gateway

Merkezi yönlendirme ve JWT doğrulama sistemi.

Özellikler
Merkezi routing sistemi
JWT token doğrulama
Korumalı endpoint yapısı
Public auth endpointleri
Port: 8080
3. Auth Service

Kimlik doğrulama ve yetkilendirme servisi.

Özellikler
Kullanıcı kayıt işlemi
Kullanıcı giriş işlemi
JWT token üretimi
BCrypt password encryption
Port: 8084
4. Product Service

Ürün yönetim mikroservisi.

Özellikler
Product CRUD işlemleri
PostgreSQL entegrasyonu
Global exception handling
Port: 8081
5. Order Service

Sipariş yönetim mikroservisi.

Özellikler
Sipariş oluşturma
OpenFeign ile ürün doğrulama
RabbitMQ event publishing
PostgreSQL entegrasyonu
Port: 8082
6. Notification Service

Asenkron bildirim mikroservisi.

Özellikler
RabbitMQ consumer
Sipariş event dinleme
Asenkron haberleşme
Port: 8083
Mimari Yapı
Client
   ↓
API Gateway
   ↓
-----------------------------
| Auth Service              |
| Product Service           |
| Order Service             |
| Notification Service      |
-----------------------------
   ↓
RabbitMQ & PostgreSQL
Kimlik Doğrulama Akışı
Register/Login
      ↓
JWT Token Üretimi
      ↓
Gateway JWT Doğrulama
      ↓
Korumalı API'ler
Servisler Arası Haberleşme
Senkron Haberleşme
OpenFeign
Order Service → Product Service
Asenkron Haberleşme
RabbitMQ
Order Service → RabbitMQ → Notification Service
Docker Servisleri
PostgreSQL
Port: 5434
RabbitMQ
AMQP Port: 5672
Management UI: 15672

RabbitMQ paneli:

http://localhost:15672

Varsayılan kullanıcı bilgileri:

username: guest
password: guest
Projeyi Çalıştırma
1. Docker Containerlarını Başlat
docker compose up -d
2. Servisleri Çalıştır

Servisleri şu sırayla çalıştır:

1. discovery-server
2. auth-service
3. product-service
4. order-service
5. notification-service
6. api-gateway

API Testleri
Register
POST /api/auth/register
Login
POST /api/auth/login
Products
GET /api/products

Gerekli Header:

Authorization: Bearer TOKEN
Orders
POST /api/orders

Gerekli Header:

Authorization: Bearer TOKEN
Güvenlik Yapısı
JWT Authentication
BCrypt Password Encoding
Gateway Authorization Filter
Protected Endpoint Yapısı
RabbitMQ Event Akışı
Order Created
      ↓
RabbitMQ Exchange
      ↓
Notification Queue
      ↓
Notification Service Consumer
