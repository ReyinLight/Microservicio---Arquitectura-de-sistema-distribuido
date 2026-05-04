# Microservicios - Arquitectura de Sistema Distribuido

Proyecto educativo que implementa una arquitectura completa de microservicios con Spring Boot 3.3.5 y Spring Cloud 2023.0.1, demostrando patrones modernos de desarrollo y distribución.

## 📋 Descripción

Sistema de gestión de pedidos basado en microservicios que incluye:
- **API Gateway**: Enrutamiento y balanceo de carga
- **Service Discovery**: Discovery automático de servicios con Eureka
- **Config Server**: Gestión centralizada de configuración
- **Servicios de Negocio**: Customer, Order, Payment, Product, Notification

## 🏗️ Arquitectura

```
┌─────────────────────────────────────┐
│        API Gateway (8222)           │
│        (Spring Cloud Gateway)       │
└─────────────────────────────────────┘
           ↓        ↓        ↓
    ┌──────────┬──────────┬──────────┐
    │ Customer │   Order  │ Payment  │
    │  (8090)  │  (8070)  │  (8060)  │
    └──────────┴──────────┴──────────┘
           ↓        ↓        ↓
    ┌──────────┬──────────┬──────────┐
    │ Product  │Config Srv│Discovery │
    │  (8050)  │  (8888)  │  (8761)  │
    └──────────┴──────────┴──────────┘
```

## 🚀 Tecnologías Utilizadas

- **Spring Boot 3.3.5**: Framework principal
- **Spring Cloud 2023.0.1**: Componentes distribuidos
- **Spring Cloud Gateway**: API Gateway reactivo
- **Eureka**: Service Discovery
- **Config Server**: Gestión centralizada de propiedades
- **Spring Security & OAuth2**: Autenticación y autorización
- **PostgreSQL/MongoDB**: Persistencia de datos
- **Docker & Docker Compose**: Contenedorización
- **Kafka**: Mensajería asíncrona (opcional)
- **Zipkin**: Distributed tracing

## 📦 Servicios

### Config Server (Puerto 8888)
Gestión centralizada de propiedades de todos los microservicios.

### Discovery (Eureka - Puerto 8761)
Registry central donde se registran todos los servicios.
URL: http://localhost:8761

### Gateway (Puerto 8222)
API Gateway que enruta las peticiones a los servicios correspondientes.
Incluye autenticación OAuth2 y roles de seguridad.

### Customer Service (Puerto 8090)
Gestión de clientes.

### Order Service (Puerto 8070)
Gestión de pedidos.

### Payment Service (Puerto 8060)
Procesamiento de pagos.

### Product Service (Puerto 8050)
Catálogo de productos.

### Notification Service (Puerto 8040)
Servicio de notificaciones (email, SMS, etc.).

## 🔧 Configuración Inicial

### Requisitos
- Java 17+
- Maven 3.8+
- Docker & Docker Compose
- Git

### Instalación

1. Clona el repositorio:
```bash
git clone https://github.com/tuusuario/curso-microservices.git
cd curso-microservices
```

2. Configura las variables de entorno (opcional):
```bash
cp .env.example .env
# Edita .env con tus credenciales preferidas
```

3. Inicia la infraestructura con Docker:
```bash
docker-compose up -d
```

4. Compila el proyecto:
```bash
mvn clean install
```

## ▶️ Ejecución

Para iniciar todos los servicios:

```bash
# Config Server
cd services/config-server
mvn spring-boot:run

# Discovery (Eureka)
cd services/discovery
mvn spring-boot:run

# Gateway
cd services/gateway
mvn spring-boot:run

# Servicios de negocio (en diferentes terminales)
cd services/customer
mvn spring-boot:run

cd services/order
mvn spring-boot:run

cd services/payment
mvn spring-boot:run

cd services/product
mvn spring-boot:run

cd services/notification
mvn spring-boot:run
```

## 📡 Endpoints Principales

Via API Gateway (http://localhost:8222):

- **Clientes**: `/api/customers/**`
- **Productos**: `/api/products/**`
- **Pedidos**: `/api/orders/**`
- **Pagos**: `/api/payments/**`
- **Notificaciones**: `/api/notifications/**`

Discovery UI: http://localhost:8761

## 🔐 Seguridad

El Gateway implementa:
- Autenticación OAuth2/JWT
- Control de acceso basado en roles (RBAC)
- CSRF protection
- Validación de tokens

## 📝 Patrones Implementados

- **API Gateway Pattern**: Enrutamiento centralizado
- **Service Registration & Discovery**: Eureka
- **Centralized Configuration**: Config Server
- **Circuit Breaker**: Resilencia entre servicios
- **Distributed Tracing**: Con Zipkin

## 🤝 Contribuciones

Este es un proyecto educativo. Las mejoras y sugerencias son bienvenidas.

## 📄 Licencia

MIT License - ver LICENSE para más detalles

## 👤 Autor

Tu Nombre - [LinkedIn](https://linkedin.com/in/tu-usuario)

---

**Nota**: Este proyecto sigue las mejores prácticas en microservicios y es ideal para portfolios de desarrolladores backend con experiencia en arquitecturas distribuidas.

