# Tienda Bazar

API REST desarrollada para la gestión integral de un bazar.

Permite administrar productos, clientes y ventas, incluyendo control de stock, consultas específicas y automatización de procesos comerciales.

---

## Tecnologías utilizadas

* **Java 25**
* **Spring Boot 4.0.5**
* **Spring MVC**
* **Spring Data JPA**
* **MySQL 8.0.33**
* **MySQL Connector/J**
* **Maven**
* **Lombok**
* **IntelliJ IDEA 2026.1.1**
* **WampServer 3.3.0**
* **Docker**

---

## Autor

**Masson Nicolas**

---

## Estado del proyecto

**Finalizado**

---

# Funcionalidades principales

## Productos

* Alta, modificación y eliminación de productos
* Consulta de productos
* Detección de stock crítico (menor a 5 unidades)

## Clientes

* Alta, modificación y eliminación de clientes
* Consulta de clientes

## Ventas

* Alta, modificación y eliminación de ventas
* Actualización automática de stock al crear, editar o eliminar una venta
* Consulta de productos asociados a una venta
* Consulta de ventas por fecha
* Obtención de la venta con mayor monto

---

# Arquitectura

* El proyecto fue desarrollado siguiendo una arquitectura en capas, separando responsabilidades para facilitar el mantenimiento, escalabilidad y organización del código.

## Controller

* Gestiona las solicitudes HTTP y expone los endpoints de la API REST.

## Service

* Contiene la lógica de negocio y coordina las operaciones principales de la aplicación.

## Repository

* Encapsula el acceso a datos y la interacción con la base de datos mediante Spring Data JPA.

## DTO

* Permite transferir información entre capas de manera controlada, desacoplando la estructura interna de las entidades.

## Entity

* Representa las entidades persistentes del sistema y su mapeo con la base de datos.

---

# Conceptos y prácticas aplicadas

* Durante el desarrollo del proyecto se aplicaron distintos patrones, prácticas y conceptos de diseño orientados a mejorar la organización, mantenibilidad y escalabilidad del código.

## Builder

* Se utilizó el patrón Builder para construir objetos de forma clara y controlada.

## Mapper

* Se implementó el patrón Mapper para transformar entidades en DTOs y viceversa, desacoplando la capa de persistencia de la capa de exposición de datos.

## DTO

* Se utilizaron Data Transfer Objects (DTO) para transportar información entre capas y controlar los datos expuestos por la API.

## Manejo de excepciones y errores

* Se incorporó manejo de excepciones para validar operaciones, detectar recursos inexistentes y devolver respuestas consistentes ante errores de negocio o acceso a datos.

## Programación funcional

* Se aplicaron conceptos de programación funcional en operaciones de transformación, filtrado y procesamiento de colecciones.

## Relaciones entre entidades

* El modelo de datos fue diseñado utilizando relaciones de persistencia provistas por Spring Data JPA y JPA.

* Se utilizaron distintas estrategias de mapeo según la necesidad del negocio: @OneToMany - @ManyToOne

* Estas relaciones permitieron vincular entidades como productos, clientes y ventas, manteniendo integridad de datos y coherencia en las operaciones de persistencia.

---

# Instalación y ejecución

## Requisitos previos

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


# Endpoints

## Productos

| Acción            | Método | Endpoint                                |
| ----------------- | ------ | --------------------------------------- |
| Crear producto    | POST   | `/productos/crear`                      |
| Editar producto   | PUT    | `/productos/editar/{codigo_producto}`   |
| Eliminar producto | DELETE | `/productos/eliminar/{codigo_producto}` |
| Obtener todos     | GET    | `/productos`                            |
| Obtener uno       | GET    | `/productos/{codigo_producto}`          |
| Stock crítico     | GET    | `/productos/falta_Stock`                |

---

## Clientes

| Acción           | Método | Endpoint                          |
| ---------------- | ------ | --------------------------------- |
| Crear cliente    | POST   | `/clientes/crear`                 |
| Editar cliente   | PUT    | `/clientes/editar/{id_cliente}`   |
| Eliminar cliente | DELETE | `/clientes/eliminar/{id_cliente}` |
| Obtener todos    | GET    | `/clientes`                       |
| Obtener uno      | GET    | `/clientes/{id_cliente}`          |

---

## Ventas

| Acción              | Método | Endpoint                           |
| ------------------- | ------ | ---------------------------------- |
| Crear venta         | POST   | `/ventas/crear`                    |
| Editar venta        | PUT    | `/ventas/editar/{codigo_venta}`    |
| Eliminar venta      | DELETE | `/ventas/eliminar/{codigo_venta}`  |
| Obtener todas       | GET    | `/ventas`                          |
| Obtener una         | GET    | `/ventas/{codigo_venta}`           |
| Productos por venta | GET    | `/ventas/productos/{codigo_venta}` |
| Ventas por fecha    | GET    | `/ventas/fecha/{fecha_venta}`      |
| Mayor venta         | GET    | `/ventas/mayor_venta`              |

---

# Características destacadas

* Arquitectura basada en API REST
* Separación por capas
* Persistencia con JPA / Hibernate
* Control automático de stock en operaciones de venta
* Endpoints orientados a lógica de negocio
* Contenerización con Docker para despliegue y ejecución del entorno
* Integración completa con Docker y Docker Compose
* Persistencia y gestión relacional con MySQL
