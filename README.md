# 🏪 Tienda Bazar
### API REST con Java y Spring Boot

![Java](https://img.shields.io/badge/Java-25-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.5-brightgreen)
![Spring MVC](https://img.shields.io/badge/Spring%20MVC-REST-blue)
![Spring Data JPA](https://img.shields.io/badge/Spring%20Data%20JPA-Hibernate-green)
![MySQL](https://img.shields.io/badge/MySQL-8.0.33-blue)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36)

Aplicación Backend basada en una API REST para la gestión integral de un bazar, desarrollada con Java y Spring Boot.

---

## 📌 Descripción del proyecto

**Tienda Bazar** es una aplicación backend que permite administrar las operaciones comerciales de un bazar mediante una API REST, proporcionando funcionalidades para la gestión de productos, clientes y ventas.

El sistema incorpora lógica de negocio para el control automático de inventario, administración de ventas, consultas comerciales y seguimiento de los productos disponibles.

El proyecto fue desarrollado con el objetivo de aplicar conceptos de programación orientada a objetos, arquitectura en capas, persistencia de datos, diseño de APIs REST y gestión de relaciones entre entidades.

## 🎯 Funcionalidades principales

El sistema está organizado en tres módulos principales:

- **Productos:** Gestiona el catálogo de productos, permitiendo registrar, modificar, eliminar y consultar productos, incluyendo su nombre, marca, costo y cantidad disponible.
- **Clientes:** Administra la información de los clientes, incluyendo nombre, apellido y DNI.
- **Ventas:** Gestiona las operaciones comerciales, asociando clientes y productos mediante detalles de venta, calculando importes y actualizando automáticamente el stock.

### Gestión de productos

- Alta, modificación y eliminación de productos.
- Consulta individual y listado completo de productos.
- Identificación de productos con stock crítico (menos de 5 unidades).

### Gestión de clientes

- Alta, modificación y eliminación de clientes.
- Consulta individual y listado completo de clientes.

### Gestión de ventas

- Alta, modificación y eliminación de ventas.
- Asociación de clientes y productos a cada operación.
- Actualización automática del stock al registrar una venta.
- Reajuste de stock al modificar una venta.
- Restitución del stock al eliminar una venta.
- Consulta individual y listado completo de ventas.
- Consulta de productos asociados a una venta.
- Consulta de ventas por fecha, obteniendo el monto total recaudado y la cantidad de ventas realizadas.
- Identificación de la venta de mayor importe, incluyendo información del cliente y cantidad de productos.

## 🏗️ Arquitectura

La aplicación utiliza una arquitectura en capas, separando las responsabilidades de cada componente para facilitar el mantenimiento, la organización y la escalabilidad del código.

La estructura contempla las siguientes capas y componentes:

- **Controller:** Gestiona las solicitudes HTTP y expone los endpoints de la API REST.
- **Service:** Contiene la lógica de negocio y coordina las operaciones principales de la aplicación.
- **Repository:** Encapsula el acceso a datos mediante Spring Data JPA.
- **Model:** Representa las entidades del sistema y sus relaciones de persistencia.
- **DTO:** Permite transferir información entre capas de manera controlada, desacoplando la estructura interna de las entidades.
- **Mapper:** Gestiona la conversión entre entidades y DTOs.
- **Exception:** Centraliza el manejo de excepciones y situaciones en las que no se encuentran los recursos solicitados.

### Diagrama de arquitectura

El siguiente diagrama representa la organización interna de la aplicación y la interacción entre las distintas capas y la base de datos.

```mermaid
flowchart TB
    CLIENT["Cliente / Postman"]

    subgraph APPLICATION["Aplicación Tienda Bazar"]
        CTRL["Controller<br/>API REST"]
        SERVICE["Service<br/>Lógica de negocio"]
        MAPPER["Mapper<br/>Conversión Entity / DTO"]
        DTO["DTO<br/>Transferencia de datos"]
        MODEL["Model<br/>Entidades"]
        REPO["Repository<br/>Spring Data JPA"]
        EXC["Exception<br/>Manejo de errores"]

        CTRL --> SERVICE
        SERVICE --> MAPPER
        MAPPER --> DTO
        MAPPER --> MODEL
        SERVICE --> REPO
        CTRL -.-> EXC
        SERVICE -.-> EXC
    end

    subgraph DATABASE["Base de datos MySQL"]
        DB[("bazar")]
    end

    CLIENT -->|HTTP / JSON| CTRL
    REPO -->|JPA / Hibernate| DB

    classDef application fill:#dcfce7,stroke:#16a34a,color:#14532d
    classDef database fill:#fef3c7,stroke:#d97706,color:#78350f
    classDef external fill:#dbeafe,stroke:#2563eb,color:#1e3a8a

    class CTRL,SERVICE,MAPPER,DTO,MODEL,REPO,EXC application
    class DB database
    class CLIENT external
```

### Flujo de procesamiento de una solicitud

1. El cliente envía una solicitud HTTP a través de Postman.
2. El Controller recibe la solicitud y procesa los parámetros correspondientes.
3. Se invoca el Service encargado de ejecutar la lógica de negocio.
4. El Service coordina las operaciones y utiliza los componentes necesarios.
5. Repository interactúa con MySQL mediante Spring Data JPA.
6. Mapper transforma las entidades en DTOs cuando corresponde.
7. El Controller devuelve la respuesta al cliente en formato JSON.

## 🗄️ Modelo de datos

La aplicación utiliza MySQL para almacenar la información de productos, clientes y ventas.

El modelo contempla las siguientes entidades:

- **Cliente:** Almacena los datos personales de cada cliente.
- **Producto:** Contiene la información comercial y el stock disponible.
- **Venta:** Registra las operaciones comerciales, su fecha, importe total y cliente asociado.
- **DetalleProducto:** Representa los productos incluidos en cada venta, almacenando cantidades y precios.

### Diagrama entidad-relación

```mermaid
erDiagram
    CLIENTE ||--o{ VENTA : realiza
    VENTA ||--o{ DETALLE_PRODUCTO : contiene
    PRODUCTO ||--o{ DETALLE_PRODUCTO : integra

    CLIENTE {
        bigint id_cliente PK
        string nombre
        string apellido
        string dni
    }

    VENTA {
        bigint codigo_venta PK
        date fecha_venta
        double total
        bigint un_cliente_id_cliente FK
    }

    DETALLE_PRODUCTO {
        bigint id PK
        double cantidad_producto
        double precio
        bigint codigo_producto FK
        bigint codigo_venta FK
    }

    PRODUCTO {
        bigint codigo_producto PK
        double cantidad_disponible
        double costo
        string marca
        string nombre
    }
```

### Relaciones entre entidades

| Relación | Descripción |
|---|---|
| Cliente - Venta | Un cliente puede realizar múltiples ventas. |
| Venta - DetalleProducto | Una venta puede contener múltiples detalles de productos. |
| Producto - DetalleProducto | Un producto puede formar parte de múltiples detalles de venta. |

Las relaciones se implementan mediante anotaciones JPA, utilizando `@OneToMany` y `@ManyToOne`.

## ⚙️ Stack tecnológico

### Backend

- **Java 25:** Lenguaje de programación.
- **Spring Boot 4.0.5:** Desarrollo de la aplicación backend.
- **Spring MVC:** Desarrollo de APIs REST.
- **Spring Data JPA:** Acceso y persistencia de datos.
- **Hibernate:** Mapeo objeto-relacional.
- **Lombok:** Reducción de código repetitivo y generación de métodos.
- **Maven:** Gestión de dependencias y construcción del proyecto.

### Base de datos

- **MySQL 8.0.33:** Sistema de gestión de bases de datos relacional.
- **MySQL Connector/J:** Conector JDBC para la comunicación con MySQL.

### Infraestructura y herramientas

- **Docker:** Contenerización de la aplicación.
- **Docker Compose:** Orquestación de la aplicación y la base de datos.
- **Postman:** Pruebas de endpoints y validación de respuestas.
- **Git / GitHub:** Control de versiones y gestión del repositorio.
- **IntelliJ IDEA 2026.1.1:** Entorno de desarrollo.
- **WampServer 3.3.0:** Entorno local para la gestión de MySQL.

## 🧠 Conceptos y prácticas aplicadas

<<<<<<< HEAD
* Java
* Maven
* Docker
* Docker Compose
* IntelliJ IDEA (opcional)

# Docker

---

# Ejecución con Docker

El proyecto se encuentra completamente dockerizado utilizando Docker Compose.

## Levantar el entorno

```bash
docker compose up --build
```

Esto iniciará:

* API REST Spring Boot
* Base de datos MySQL

---

## Puertos utilizados

| Servicio | Puerto |
|----------|---------|
| API REST | 8080 |
| MySQL | 3307 |

---

## Acceso a la API

```text
http://localhost:8080
```

Ejemplo:

```text
http://localhost:8080/ventas
```

---

## Importación de base de datos

Se puede importar una base de datos `.sql` directamente al contenedor MySQL mediante:

```bash
docker cp bazar.sql pruebatecnicabaza-bazar-1:/backup.sql
```

Luego:

```bash
docker exec -it pruebatecnicabaza-bazar-1 bash
```

Y finalmente:

```bash
mysql -u root -p bazar < /backup.sql
```

=======
Durante el desarrollo se aplicaron distintos patrones y conceptos de diseño orientados a mejorar la organización, mantenibilidad y reutilización del código.
>>>>>>> 5eee149 (Actualizacion README y documentacion)

### Builder

Se utilizó el patrón Builder para construir objetos de forma clara y controlada, facilitando la creación de instancias con diferentes atributos.

### DTO (Data Transfer Object)

Se implementaron objetos DTO para transferir información entre las distintas capas, evitando exponer directamente las entidades de persistencia.

### Mapper

Se implementó el patrón Mapper para transformar entidades en DTOs y viceversa, desacoplando la estructura interna del modelo de datos de la información expuesta por la API.

### Manejo de excepciones y errores

Se incorporó manejo de excepciones para detectar recursos inexistentes y gestionar situaciones de error durante las operaciones del sistema.

### Programación funcional

Se aplicaron conceptos de programación funcional en operaciones de transformación, filtrado y procesamiento de colecciones.

### Relaciones entre entidades

Se implementaron relaciones de persistencia mediante anotaciones JPA:

- `@OneToMany`
- `@ManyToOne`

Estas asociaciones permiten representar las relaciones entre clientes, ventas, productos y detalles de venta, manteniendo la integridad de los datos.

## 🚀 Características técnicas

- Arquitectura basada en API REST.
- Separación de responsabilidades mediante arquitectura en capas.
- Desarrollo de operaciones CRUD para productos, clientes y ventas.
- Persistencia de datos mediante Spring Data JPA / Hibernate.
- Gestión de relaciones entre entidades.
- Implementación de DTO y Mapper para el intercambio de información.
- Uso del patrón Builder para la construcción de objetos.
- Manejo de excepciones y validaciones de negocio.
- Control automático de stock en operaciones de venta.
- Reajuste de inventario al modificar ventas.
- Restitución de stock al eliminar ventas.
- Consultas comerciales y estadísticas de ventas.
- Identificación de productos con stock crítico.
- Contenerización mediante Docker.
- Orquestación del entorno mediante Docker Compose.

## 📂 Estructura del proyecto

```text
Bazar/
│
├── database/
│   └── bazar.sql
│
├── postman/
│   ├── Tienda Bazar.postman_collection.json
│   └── TiendaBazar.postman_environment.json
│
├── screenshots/
│   ├── Productos.png
│   ├── Clientes.png
│   ├── Ventas.png
│   ├── MontoMasAltoVentas.png
│   ├── FaltaStock.png
│   ├── ProductosDeUnaVenta.png
│   └── VentaDeUnDia.png
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/Bazar/
│   │   │       ├── controller/
│   │   │       ├── dto/
│   │   │       ├── exception/
│   │   │       ├── mapper/
│   │   │       ├── model/
│   │   │       ├── repository/
│   │   │       ├── service/
│   │   │       └── BazarApplication.java
│   │   │
│   │   └── resources/
│   │
│   └── test/
│
├── target/
│
├── .gitattributes
├── .gitignore
├── .env
├── docker-compose.yml
├── Dockerfile
├── HELP.md
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## 📋 Requisitos

Para ejecutar el proyecto se necesitan las siguientes herramientas:

- Git.
- Java 25.
- Maven.
- Docker Desktop y Docker Compose.
- MySQL 8.0.33 o una versión compatible.
- Postman para probar los endpoints.

## 🗄️ Configuración de la base de datos

El proyecto utiliza una base de datos MySQL denominada `bazar`.

El archivo SQL se encuentra disponible en la carpeta `database/`:

```text
database/
└── bazar.sql
```

Este archivo contiene:

- Estructura de las tablas.
- Claves primarias y foráneas.
- Relaciones entre las entidades.
- Datos de prueba para realizar consultas y operaciones.

### Ejecución local

1. Iniciar MySQL mediante WampServer.
2. Crear la base de datos `bazar`.
3. Importar el archivo `database/bazar.sql` mediante phpMyAdmin o una herramienta compatible.
4. Configurar las credenciales de acceso a MySQL.

### Ejecución con Docker

Al utilizar Docker Compose, el archivo SQL se monta automáticamente en el directorio `/docker-entrypoint-initdb.d` del contenedor MySQL.

La base de datos y sus tablas se inicializan automáticamente cuando se crea un volumen nuevo.

**Nota:** Los scripts de inicialización de MySQL se ejecutan únicamente cuando el directorio de datos está vacío. Si el volumen ya contiene una base de datos inicializada, los cambios posteriores al archivo SQL no se importan automáticamente.

## 🐳 Ejecución con Docker Compose

El proyecto permite ejecutar la aplicación Spring Boot junto con MySQL mediante Docker Compose, sin necesidad de instalar y configurar MySQL localmente.

### Configuración de variables de entorno

Crear un archivo `.env` en la raíz del proyecto, en el mismo directorio que `docker-compose.yml`.

```env
DB_USERNAME=root
DB_PASSWORD=tu_contraseña
```

Reemplazar `tu_contraseña` por una contraseña propia.

### Generar el archivo JAR

Desde la terminal, ejecutar:

```bash
mvn clean package -DskipTests
```

Este comando compila el proyecto y genera el archivo JAR necesario para construir la imagen Docker.

### Construir y levantar los contenedores

```bash
docker compose up --build -d
```

Este comando construye la imagen de la aplicación e inicia los servicios de Spring Boot y MySQL.

### Verificar el estado de los contenedores

```bash
docker compose ps
```

### Consultar los logs de ejecución

```bash
docker compose logs -f bazar
```

### Detener los contenedores

```bash
docker compose down
```

Para detener los contenedores y eliminar también el volumen de datos, utilizar:

```bash
docker compose down -v
```

**Nota:** El último comando elimina los datos persistidos en el volumen de MySQL.

### Acceso a la aplicación

Una vez iniciados los contenedores, la API REST estará disponible en:

```text
http://localhost:8081
```

Por ejemplo, para consultar todos los productos:

```text
http://localhost:8081/productos
```

## 💻 Ejecución local

También es posible ejecutar la aplicación directamente desde IntelliJ IDEA o mediante Maven.

### Configuración

1. Iniciar MySQL mediante WampServer.
2. Crear e importar la base de datos `bazar`.
3. Configurar las variables de entorno de la aplicación:

```env
DB_URL=jdbc:mysql://localhost:3306/bazar?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
DB_USERNAME=tu_usuario
DB_PASSWORD=tu_contraseña
```

4. Ejecutar la aplicación desde IntelliJ IDEA o mediante Maven.

La API REST estará disponible en:

```text
http://localhost:8080
```

**Nota:** En ejecución local, la aplicación utiliza MySQL mediante el puerto `3306`. En Docker, utiliza el nombre del servicio de base de datos y el puerto interno `3306`.

## 🌐 Servicios y puertos

| Componente | Puerto | Dirección |
|---|---:|---|
| API REST (local) | 8080 | http://localhost:8080 |
| API REST (Docker) | 8081 | http://localhost:8081 |
| MySQL (local) | 3306 | localhost:3306 |
| MySQL (Docker) | 3307 | localhost:3307 |

**Nota:** El puerto `8081` corresponde al puerto externo publicado por Docker Compose, mientras que la aplicación Spring Boot utiliza internamente el puerto `8080`.

## 🧪 Pruebas con Postman

El proyecto incluye una colección de Postman disponible en la carpeta `postman/`.

Archivos incluidos:

- `Tienda Bazar.postman_collection.json`
- `TiendaBazar.postman_environment.json`

Para ejecutar las pruebas:

1. Importar la colección en Postman.
2. Importar el entorno correspondiente.
3. Seleccionar la dirección base de la API según el entorno de ejecución.
4. Verificar que la aplicación y la base de datos estén disponibles.
5. Ejecutar las solicitudes HTTP para comprobar los endpoints y las funcionalidades del sistema.

### Endpoints

#### Productos

| Acción | Método | Endpoint |
|---|---|---|
| Crear producto | POST | `/productos/crear` |
| Editar producto | PUT | `/productos/editar/{codigo_producto}` |
| Eliminar producto | DELETE | `/productos/eliminar/{codigo_producto}` |
| Obtener todos | GET | `/productos` |
| Obtener uno | GET | `/productos/{codigo_producto}` |
| Stock crítico | GET | `/productos/falta_Stock` |

#### Clientes

| Acción | Método | Endpoint |
|---|---|---|
| Crear cliente | POST | `/clientes/crear` |
| Editar cliente | PUT | `/clientes/editar/{id_cliente}` |
| Eliminar cliente | DELETE | `/clientes/eliminar/{id_cliente}` |
| Obtener todos | GET | `/clientes` |
| Obtener uno | GET | `/clientes/{id_cliente}` |

#### Ventas

| Acción | Método | Endpoint |
|---|---|---|
| Crear venta | POST | `/ventas/crear` |
| Editar venta | PUT | `/ventas/editar/{codigo_venta}` |
| Eliminar venta | DELETE | `/ventas/eliminar/{codigo_venta}` |
| Obtener todas | GET | `/ventas` |
| Obtener una | GET | `/ventas/{codigo_venta}` |
| Productos por venta | GET | `/ventas/productos/{codigo_venta}` |
| Ventas por fecha | GET | `/ventas/fecha/{fecha_venta}` |
| Mayor venta | GET | `/ventas/mayor_venta` |

### Variables de entorno

La colección de Postman utiliza variables independientes para facilitar las pruebas en los distintos entornos de ejecución.

| Variable | Descripción |
|---|---|
| `localClienteUrl` | URL del módulo Clientes en ejecución local. |
| `localProductoUrl` | URL del módulo Productos en ejecución local. |
| `localVentaUrl` | URL del módulo Ventas en ejecución local. |
| `dockerClienteUrl` | URL del módulo Clientes mediante Docker. |
| `dockerProductoUrl` | URL del módulo Productos mediante Docker. |
| `dockerVentaUrl` | URL del módulo Ventas mediante Docker. |

* Arquitectura basada en API REST
* Separación por capas
* Persistencia con JPA / Hibernate
* Control automático de stock en operaciones de venta
* Endpoints orientados a lógica de negocio
* Contenerización con Docker para despliegue y ejecución del entorno
* Integración completa con Docker y Docker Compose
* Persistencia y gestión relacional con MySQL
=======
**Configuración local:**

```text
localClienteUrl  = http://localhost:8080/clientes
localProductoUrl = http://localhost:8080/productos
localVentaUrl    = http://localhost:8080/ventas
```

**Configuración Docker:**

```text
dockerClienteUrl  = http://localhost:8081/clientes
dockerProductoUrl = http://localhost:8081/productos
dockerVentaUrl    = http://localhost:8081/ventas
```

De esta manera, es posible alternar entre la ejecución local y Docker seleccionando las variables correspondientes en el entorno de Postman, sin necesidad de modificar manualmente las direcciones de las solicitudes.

### Validaciones

Las pruebas permiten comprobar:

- Operaciones CRUD de productos, clientes y ventas.
- Consulta de productos con stock crítico.
- Actualización automática del inventario al registrar una venta.
- Reajuste de stock al modificar una venta.
- Restitución de stock al eliminar una venta.
- Consulta de productos asociados a una venta.
- Consulta de ventas por fecha.
- Obtención de la venta con mayor importe.
- Integridad de las relaciones entre las entidades.

## 📸 Demostración del funcionamiento

A continuación se presentan algunas pruebas realizadas mediante Postman para demostrar el funcionamiento de la API REST y sus principales operaciones.

### Productos

Consulta de todos los productos registrados en el sistema.

![Consulta de productos](/screenshots/productos.png)
![Consulta de productos](/screenshots/productos(2).png)

### Clientes

Consulta de todos los clientes registrados.

![Consulta de clientes](/screenshots/clientes.png)
![Consulta de clientes](/screenshots/clientes(2).png)

### Ventas

Consulta de todas las ventas realizadas, incluyendo sus respectivos datos.

![Consulta de ventas](/screenshots/ventas.png)
![Consulta de ventas](/screenshots/ventas(2).png)
![Consulta de ventas](/screenshots/ventas(3).png)
![Consulta de ventas](/screenshots/ventas(4).png)
![Consulta de ventas](/screenshots/ventas(5).png)

### Consultas comerciales

Obtención de la venta con mayor importe, incluyendo información del cliente y cantidad de productos.

![Mayor venta](/screenshots/MontoMasAltoVentas.png)
![Mayor venta](/screenshots/MontoMasAltoVentas(2).png)

### Control de inventario

Consulta de productos con stock crítico, identificando aquellos que poseen menos de 5 unidades disponibles.

![Productos con stock crítico](/screenshots/FaltaStock.png)
![Productos con stock crítico](/screenshots/FaltaStock(2).png)

### Detalle de ventas

Consulta de los productos asociados a una venta específica.

![Productos por venta](/screenshots/ProductosDeUnaVenta.png)
![Productos por venta](/screenshots/ProductosDeUnaVenta(2).png)

### Ventas por fecha

Consulta de las ventas realizadas en una fecha determinada, obteniendo el importe total recaudado y la cantidad de ventas.

![Ventas por fecha](/screenshots/VentaDeUnDia.png)

## 👨‍💻 Autor

**Nicolás Masson**

Desarrollador Backend enfocado en Java, Spring Boot y desarrollo de APIs REST.

- **GitHub:** [MassonNicolas44](https://github.com/MassonNicolas44)
- **LinkedIn:** [Nicolas Masson](https://www.linkedin.com/in/masson-nicolas/)

---
>>>>>>> 5eee149 (Actualizacion README y documentacion)
