# Student Management API (CRUD NoSQL) 🚀

Esta es una API REST profesional desarrollada con **Java** y **Spring Boot**, diseñada para gestionar el registro de alumnos utilizando **MongoDB** como base de datos NoSQL. El proyecto implementa todas las operaciones CRUD fundamentales de manera eficiente y escalable.

---

## 🛠️ Tecnologías Utilizadas

* **Lenguaje:** Java 21
* **Framework:** Spring Boot (Spring Web, Spring Data MongoDB)
* **Base de Datos:** MongoDB (NoSQL)
* **Gestor de Dependencias:** Maven
* **Herramientas de Desarrollo:** VS Code, Lombok
* **Pruebas de API:** Thunder Client / Postman

---

## 🏗️ Arquitectura del Proyecto

El proyecto sigue una arquitectura limpia en capas, separando las responsabilidades de la siguiente manera:

* `model`: Define la estructura del documento JSON que se almacena en MongoDB.
* `repository`: Interfaz que hereda de `MongoRepository` para manejar el acceso a los datos.
* `controller`: Expone los endpoints HTTP de la API REST para ser consumidos por el Frontend o herramientas de testing.

---

## 🔌 Endpoints de la API (CRUD)

La API está escuchando en el puerto `8080` e incluye los siguientes métodos:

| Método HTTP | Endpoint | Descripción | Cuerpo de la Petición (JSON) |
| :--- | :--- | :--- | :--- |
| **GET** | `/api/alumnos` | Obtiene la lista de todos los alumnos. | No requiere |
| **POST** | `/api/alumnos` | Registra un nuevo alumno en MongoDB. | `{"nombre": "Nombre Alumno"}` |
| **PUT** | `/api/alumnos/{id}` | Actualiza los datos de un alumno por su ID. | `{"nombre": "Nombre Modificado"}` |
| **DELETE** | `/api/alumnos/{id}` | Elimina de forma permanente un alumno por su ID. | No requiere |

---

## 🚀 Cómo Ejecutar el Proyecto Localmente

### Requisitos Previos:
1. Tener instalado **Java 21** o superior.
2. Tener instalado **MongoDB Community Server** y corriendo en el puerto por defecto (`27017`).

### Pasos:
1. Clona este repositorio:
   ```bash
   git clone [https://github.com/](https://github.com/)[TU_USUARIO_DE_GITHUB]/[NOMBRE_DE_TU_REPOSITORIO].git