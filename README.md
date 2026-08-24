# TaskFlow — Sistema de Gestión de Proyectos y Tareas

Sistema backend desarrollado con **Java y Spring Boot** para la gestión de usuarios, roles, proyectos, miembros de proyectos y tareas.

TaskFlow busca proporcionar una API REST organizada para administrar el trabajo colaborativo dentro de proyectos, permitiendo registrar usuarios, asignar roles, crear proyectos, incorporar miembros y posteriormente gestionar tareas, comentarios y notificaciones.

El proyecto utiliza una arquitectura modular por funcionalidades y aplica separación de responsabilidades mediante **Controller, Service, Repository, DTO, Mapper y Validator**.

Como parte del diseño del sistema se utilizarán los patrones de diseño **Observer** y **Strategy**, principalmente para desacoplar la generación de eventos y el procesamiento de notificaciones.

---

## Descripción del proyecto

TaskFlow permitirá administrar:

* Usuarios.
* Roles.
* Proyectos.
* Propietarios de proyectos.
* Miembros de proyectos.
* Roles dentro de los proyectos.
* Tareas.
* Asignación de tareas.
* Estados de tareas.
* Prioridades.
* Comentarios.
* Notificaciones.

Actualmente el proyecto contiene los siguientes módulos principales:

```text
TaskFlow
│
├── User
├── Role
├── Project
└── ProjectMember
```

La arquitectura está preparada para continuar incorporando:

```text
Task
Comment
Notification
```

---

# Arquitectura

TaskFlow utiliza una arquitectura modular organizada por funcionalidades.

```mermaid
flowchart TD

    CLIENT[Cliente / Postman / Frontend]

    API[TaskFlow API]

    UC[User Controller]
    RC[Role Controller]
    PC[Project Controller]

    US[User Service]
    RS[Role Service]
    PS[Project Service]
    PMS[ProjectMember Service]

    UR[User Repository]
    RR[Role Repository]
    PR[Project Repository]
    PMR[ProjectMember Repository]

    DB[(MySQL)]

    CLIENT --> API

    API --> UC
    API --> RC
    API --> PC

    UC --> US
    RC --> RS
    PC --> PS

    PS --> PMS

    US --> UR
    RS --> RR
    PS --> PR
    PMS --> PMR

    UR --> DB
    RR --> DB
    PR --> DB
    PMR --> DB
```

Cada módulo mantiene separadas sus responsabilidades.

La comunicación general sigue el flujo:

```text
Cliente
   │
   ▼
Controller
   │
   ▼
Service
   │
   ▼
Validator
   │
   ▼
Repository
   │
   ▼
MySQL
```

Los DTOs y Mappers permiten mantener separadas las entidades de persistencia de la información expuesta por la API.

```text
Request
   │
   ▼
Controller
   │
   ▼
DTO Request
   │
   ▼
Service
   │
   ▼
Mapper
   │
   ▼
Entity
   │
   ▼
Repository
   │
   ▼
Database
```

---

# Módulos

Actualmente la aplicación está organizada en los siguientes módulos:

| Módulo          | Responsabilidad                            |
| --------------- | ------------------------------------------ |
| `user`          | Gestión de usuarios                        |
| `role`          | Gestión de roles                           |
| `project`       | Gestión de proyectos                       |
| `projectMember` | Relación entre usuarios, proyectos y roles |

Posteriormente se incorporarán:

| Módulo         | Responsabilidad                     |
| -------------- | ----------------------------------- |
| `task`         | Gestión y asignación de tareas      |
| `comment`      | Comentarios asociados a tareas      |
| `notification` | Gestión de eventos y notificaciones |

---

# User

Módulo encargado de administrar los usuarios de TaskFlow.

## Entidad principal

```text
User
├── id
├── name
├── email
├── password
├── enabled
├── createdAt
├── updatedAt
└── roles[]
```

Cada usuario posee un correo electrónico único.

Existe una relación **Many-To-Many** entre:

```text
User
  │
  │ Many-To-Many
  ▼
Role
```

La relación se almacena mediante una tabla intermedia:

```text
tbUserRole
```

---

## Operaciones disponibles

El controlador utiliza la ruta base:

```text
/api/user
```

| Método   | Endpoint         | Descripción            |
| -------- | ---------------- | ---------------------- |
| `POST`   | `/api/user`      | Crear usuario          |
| `GET`    | `/api/user`      | Listar usuarios        |
| `GET`    | `/api/user/{id}` | Obtener usuario por ID |
| `PUT`    | `/api/user/{id}` | Actualizar usuario     |
| `DELETE` | `/api/user/{id}` | Eliminar usuario       |

---

# Role

Módulo encargado de administrar los roles disponibles dentro de TaskFlow.

## Entidad principal

```text
Role
├── id
├── name
├── enabled
├── createdAt
├── updatedAt
└── users[]
```

Los roles permiten definir diferentes responsabilidades para los usuarios.

La relación con usuarios es bidireccional:

```text
User
  │
  │ Many-To-Many
  ▼
Role
```

---

## Operaciones disponibles

El controlador utiliza la ruta base:

```text
/api/role
```

| Método   | Endpoint         | Descripción        |
| -------- | ---------------- | ------------------ |
| `POST`   | `/api/role`      | Crear rol          |
| `GET`    | `/api/role`      | Listar roles       |
| `GET`    | `/api/role/{id}` | Obtener rol por ID |
| `PUT`    | `/api/role/{id}` | Actualizar rol     |
| `DELETE` | `/api/role/{id}` | Eliminar rol       |

---

# Project

Módulo encargado de administrar los proyectos del sistema.

Cada proyecto pertenece a un usuario propietario.

## Entidad principal

```text
Project
├── id
├── name
├── description
├── owner
├── createdAt
├── updateAt
└── enable
```

Existe una relación:

```text
User
  │
  │ One-To-Many
  ▼
Project
```

Desde la entidad `Project`, el propietario se representa mediante:

```text
Project
   │
   │ Many-To-One
   ▼
 User
```

Esto permite identificar qué usuario creó o administra el proyecto.

---

## Operaciones disponibles

El controlador utiliza la ruta base:

```text
/api/project
```

| Método   | Endpoint            | Descripción             |
| -------- | ------------------- | ----------------------- |
| `POST`   | `/api/project`      | Crear proyecto          |
| `GET`    | `/api/project`      | Listar proyectos        |
| `GET`    | `/api/project/{id}` | Obtener proyecto por ID |
| `PUT`    | `/api/project/{id}` | Actualizar proyecto     |
| `DELETE` | `/api/project/{id}` | Eliminar proyecto       |

---

# ProjectMember

`ProjectMember` representa la participación de un usuario dentro de un proyecto.

Esta entidad permite asociar:

```text
Project
   │
   ▼
ProjectMember
   │
   ├── User
   │
   └── Role
```

## Entidad principal

```text
ProjectMember
├── id
├── project
├── user
├── role
├── createdAt
├── updatedAt
└── enabled
```

Cada miembro está asociado a:

* Un proyecto.
* Un usuario.
* Un rol.

---

## Restricción de miembros

La combinación:

```text
project_id + user_id
```

es única.

Esto evita registrar dos veces al mismo usuario dentro del mismo proyecto.

Conceptualmente:

```text
Proyecto A
│
├── Usuario 1 → permitido
├── Usuario 2 → permitido
│
└── Usuario 1 → no permitido nuevamente
```

Un usuario sí puede formar parte de proyectos diferentes.

```text
Usuario 1
│
├── Proyecto A
├── Proyecto B
└── Proyecto C
```

---

# Modelo actual del dominio

Las relaciones principales actualmente son:

```mermaid
erDiagram

    USER }o--o{ ROLE : tiene

    USER ||--o{ PROJECT : propietario

    PROJECT ||--o{ PROJECT_MEMBER : contiene

    USER ||--o{ PROJECT_MEMBER : pertenece

    ROLE ||--o{ PROJECT_MEMBER : asigna
```

Conceptualmente:

```text
                  ┌────────────┐
                  │    Role    │
                  └─────┬──────┘
                        │
                        │
                ┌───────▼────────┐
                │ ProjectMember  │
                └───────┬────────┘
                        │
          ┌─────────────┴─────────────┐
          ▼                           ▼
       Project                       User
          │
          │ owner
          └──────────────────────────► User
```

---

# Gestión de tareas

El siguiente módulo principal del sistema será `Task`.

Las tareas permitirán representar el trabajo que debe realizarse dentro de un proyecto.

Una tarea podrá contener información como:

```text
Task
├── id
├── title
├── description
├── project
├── assignedUser
├── status
├── priority
├── dueDate
├── createdAt
├── updatedAt
└── enabled
```

> La estructura definitiva de la entidad dependerá de la implementación del módulo.

---

## Funcionalidades previstas

El módulo permitirá:

* Crear tareas.
* Consultar tareas.
* Actualizar tareas.
* Asignar tareas a miembros de proyectos.
* Cambiar el responsable de una tarea.
* Administrar estados.
* Administrar prioridades.
* Establecer fechas límite.
* Consultar tareas por proyecto.
* Consultar tareas por usuario.
* Consultar tareas por estado.
* Mantener seguimiento del progreso.

---

# Estados de las tareas

TaskFlow permitirá controlar el ciclo de vida de las tareas mediante estados.

Una posible representación del flujo será:

```text
PENDIENTE
    │
    ▼
EN_PROGRESO
    │
    ▼
COMPLETADA
```

Dependiendo de las reglas finales del proyecto también podrán existir estados adicionales.

El servicio será responsable de controlar las reglas correspondientes para cada transición.

---

# Comentarios

TaskFlow incluirá un módulo de comentarios asociados a las tareas.

Un comentario permitirá almacenar información relacionada con:

* Avances.
* Observaciones.
* Dudas.
* Cambios realizados.
* Información necesaria para completar una tarea.

Conceptualmente:

```text
Task
 │
 ├── Comment
 │      │
 │      └── User
 │
 └── Comment
        │
        └── User
```

Cada comentario estará relacionado con:

```text
Comment
├── Task
└── User
```

---

# Sistema de notificaciones

TaskFlow contará con un sistema de notificaciones basado en eventos.

Las notificaciones podrán generarse cuando ocurra una acción importante.

Por ejemplo:

* Creación de una tarea.
* Asignación de una tarea.
* Cambio del usuario responsable.
* Cambio de estado.
* Nuevo comentario.
* Incorporación de un usuario a un proyecto.
* Actualización importante de una tarea.

Para mantener esta funcionalidad desacoplada del resto del sistema se utilizarán dos patrones de diseño:

```text
Observer
Strategy
```

---

# Patrón Observer

El patrón **Observer** se utilizará para reaccionar ante eventos importantes del sistema.

Su objetivo principal será evitar que componentes como `TaskService` tengan que conocer directamente toda la lógica relacionada con las notificaciones.

Por ejemplo, cuando una tarea sea asignada:

```text
Usuario asigna una tarea
          │
          ▼
      TaskService
          │
          ▼
 TaskAssignedEvent
          │
          ▼
       Observer
          │
          ▼
NotificationService
```

`TaskService` se encarga de la operación relacionada con la tarea.

El componente observador será el encargado de reaccionar ante el evento.

---

## Ejemplo de cambio de estado

Supongamos que una tarea cambia:

```text
PENDIENTE
    │
    ▼
EN_PROGRESO
```

El flujo podrá ser:

```text
1. Usuario solicita cambiar estado
             │
             ▼
2. TaskController recibe la solicitud
             │
             ▼
3. TaskService valida la operación
             │
             ▼
4. Se actualiza la tarea
             │
             ▼
5. Se genera TaskStatusChangedEvent
             │
             ▼
6. Observer recibe el evento
             │
             ▼
7. Se genera una notificación
```

La lógica de tareas no necesita conocer directamente cómo será enviada la notificación.

---

## Beneficios de Observer

* Reduce el acoplamiento.
* Separa eventos y reacciones.
* Mantiene `TaskService` enfocado en tareas.
* Facilita agregar nuevos observadores.
* Permite reaccionar a múltiples eventos.
* Facilita extender el sistema.

---

# Patrón Strategy

El patrón **Strategy** se utilizará para definir diferentes formas de procesar o enviar una notificación.

La idea es disponer de una interfaz común:

```text
NotificationStrategy
```

con diferentes implementaciones.

```text
                  NotificationStrategy
                         │
          ┌──────────────┼──────────────┐
          ▼              ▼              ▼
      InApp          Email           Future
     Strategy       Strategy         Strategy
```

El servicio de notificaciones podrá seleccionar la estrategia correspondiente sin depender directamente de una implementación concreta.

---

## Ejemplo conceptual

```text
TaskAssignedEvent
        │
        ▼
     Observer
        │
        ▼
NotificationService
        │
        ▼
NotificationStrategy
        │
        ├── InAppNotificationStrategy
        │
        ├── EmailNotificationStrategy
        │
        └── Otra estrategia futura
```

---

## Responsabilidad de Strategy

Mientras Observer responde:

```text
¿Cuándo ocurrió algo que requiere una reacción?
```

Strategy responde:

```text
¿Cómo debe ejecutarse esa reacción?
```

Por ejemplo:

```text
Observer
   │
   │ detecta
   ▼
Tarea asignada
   │
   ▼
Strategy
   │
   │ decide cómo notificar
   ▼
Notificación interna / Email / Otro canal
```

---

## Beneficios de Strategy

* Evita múltiples `if/else`.
* Permite intercambiar comportamientos.
* Facilita agregar nuevos canales.
* Reduce dependencias entre clases.
* Mantiene una responsabilidad clara.
* Facilita pruebas unitarias.
* Favorece el principio Open/Closed.

---

# Observer + Strategy

Los dos patrones funcionarán juntos dentro del sistema de notificaciones.

```mermaid
flowchart TD

    USER[Usuario]

    TC[Task Controller]

    TS[Task Service]

    EVENT[Evento del dominio]

    OBS[Observer]

    NS[Notification Service]

    STRATEGY[Notification Strategy]

    INAPP[In-App Strategy]

    EMAIL[Email Strategy]

    USER --> TC
    TC --> TS
    TS --> EVENT
    EVENT --> OBS
    OBS --> NS
    NS --> STRATEGY
    STRATEGY --> INAPP
    STRATEGY --> EMAIL
```

El flujo general será:

```text
Acción del usuario
       │
       ▼
Servicio del dominio
       │
       ▼
Evento
       │
       ▼
Observer
       │
       ▼
NotificationService
       │
       ▼
Strategy
       │
       ▼
Canal de notificación
```

De esta manera:

```text
Observer = detecta/reacciona ante eventos

Strategy = define cómo procesar la notificación
```

---

# Flujo de creación de un proyecto

Un flujo típico para crear un proyecto es:

```text
1. Cliente envía la solicitud
              │
              ▼
2. ProjectController recibe el DTO
              │
              ▼
3. ProjectService procesa la solicitud
              │
              ▼
4. Se aplican validaciones
              │
              ▼
5. Se busca el usuario propietario
              │
              ▼
6. Se crea Project
              │
              ▼
7. ProjectRepository guarda el proyecto
              │
              ▼
8. ProjectMember registra la relación necesaria
              │
              ▼
9. Se devuelve ProjectDtoResponse
```

Esto permite mantener separada la lógica de HTTP, negocio y persistencia.

---

# Flujo futuro de una tarea

Cuando el módulo de tareas esté implementado, un flujo completo podrá ser:

```text
Crear proyecto
      │
      ▼
Agregar miembros
      │
      ▼
Asignar roles
      │
      ▼
Crear tarea
      │
      ▼
Asignar miembro
      │
      ▼
PENDIENTE
      │
      ▼
EN_PROGRESO
      │
      ▼
COMPLETADA
```

Durante estos cambios podrán generarse eventos:

```text
Crear tarea
     │
     ▼
TaskCreatedEvent
     │
     ▼
Observer
     │
     ▼
Notification
```

o:

```text
Cambiar estado
     │
     ▼
TaskStatusChangedEvent
     │
     ▼
Observer
     │
     ▼
Strategy
     │
     ▼
Notificación
```

---

# Organización interna

El proyecto utiliza una organización modular.

```text
src/main/java/com/TaskFlow/TaskFlowApi/
│
├── common/
│   │
│   ├── controller/
│   ├── exception/
│   ├── response/
│   ├── service/
│   └── validator/
│
├── modules/
│   │
│   ├── user/
│   │   ├── controller/
│   │   ├── dto/
│   │   ├── entity/
│   │   ├── exception/
│   │   ├── mapper/
│   │   ├── repository/
│   │   ├── service/
│   │   └── validator/
│   │
│   ├── role/
│   │   ├── controller/
│   │   ├── dto/
│   │   ├── entity/
│   │   ├── exception/
│   │   ├── mapper/
│   │   ├── repository/
│   │   ├── service/
│   │   └── validator/
│   │
│   ├── project/
│   │   ├── controller/
│   │   ├── dto/
│   │   ├── entity/
│   │   ├── exception/
│   │   ├── mapper/
│   │   ├── repository/
│   │   ├── service/
│   │   └── validator/
│   │
│   └── projectMember/
│       ├── entity/
│       ├── repository/
│       └── service/
│
└── TaskFlowApiApplication.java
```

A medida que avance el proyecto se agregarán módulos como:

```text
modules/
│
├── task/
├── comment/
└── notification/
```

---

# Responsabilidad de las capas

### Controller

Expone los endpoints REST y recibe las solicitudes HTTP.

Ejemplo:

```text
HTTP Request
      │
      ▼
Controller
```

No debe contener la lógica principal del negocio.

---

### DTO

Define los datos utilizados para recibir solicitudes y devolver respuestas.

Los DTOs se separan principalmente en:

```text
dto/
│
├── request/
└── response/
```

Esto evita exponer directamente las entidades JPA.

---

### Service

Contiene la lógica de negocio.

Entre sus responsabilidades se encuentran:

* Coordinar operaciones.
* Aplicar reglas del dominio.
* Utilizar validadores.
* Consultar repositorios.
* Coordinar relaciones entre módulos.
* Generar eventos cuando sea necesario.

---

### Repository

Gestiona la persistencia y el acceso a datos mediante **Spring Data JPA**.

Su responsabilidad principal es comunicarse con la base de datos.

```text
Service
   │
   ▼
Repository
   │
   ▼
MySQL
```

---

### Entity

Representa las entidades persistidas en la base de datos.

Actualmente destacan:

```text
User
Role
Project
ProjectMember
```

---

### Mapper

Utiliza **MapStruct** para convertir entre entidades y DTOs.

```text
Entity
  │
  ▼
Mapper
  │
  ▼
DTO
```

y:

```text
DTO
  │
  ▼
Mapper
  │
  ▼
Entity
```

Esto evita realizar conversiones manuales repetitivas.

---

### Validator

Centraliza validaciones y reglas del dominio.

Esto permite evitar que los servicios acumulen toda la lógica de comprobación.

---

### Exception

Contiene excepciones propias de cada módulo.

El paquete `common.exception` concentra funcionalidades compartidas relacionadas con el manejo de errores.

---

### Common

El paquete:

```text
common/
```

contiene componentes reutilizables por diferentes módulos.

Actualmente incluye:

```text
common/
├── controller/
├── exception/
├── response/
├── service/
└── validator/
```

Por ejemplo, la interfaz CRUD común permite reutilizar la definición de operaciones básicas.

---

# CRUD común

Los controladores principales implementan una interfaz CRUD común.

Las operaciones definidas son:

```text
GET
GET /{id}
POST
PUT /{id}
DELETE /{id}
```

Conceptualmente:

```text
ICrudController
       │
       ├── UserController
       ├── RoleController
       └── ProjectController
```

Esto ayuda a mantener consistencia entre los diferentes módulos.

---

# Respuesta estándar de la API

TaskFlow utiliza una estructura compartida para las respuestas mediante:

```text
ApiResponse
```

Esto permite devolver información de manera consistente.

Conceptualmente:

```json
{
  "code": "200",
  "message": "Operación realizada correctamente",
  "data": {}
}
```

La información concreta dependerá del endpoint utilizado.

---

# Persistencia

TaskFlow utiliza:

* Spring Data JPA.
* Hibernate.
* MySQL.

Las principales entidades persistidas actualmente son:

```text
tbUser
tb_role
tbProject
tbProjectMember
```

Además, la relación entre usuarios y roles utiliza:

```text
tbUserRole
```

---

# Relaciones principales

## User - Role

```text
Many-To-Many
```

```text
User
  │
  ▼
tbUserRole
  │
  ▼
Role
```

---

## Project - User

Un proyecto tiene un propietario.

```text
Project
   │
   │ Many-To-One
   ▼
 User
```

---

## ProjectMember - Project

```text
ProjectMember
      │
      │ Many-To-One
      ▼
   Project
```

---

## ProjectMember - User

```text
ProjectMember
      │
      │ Many-To-One
      ▼
     User
```

---

## ProjectMember - Role

```text
ProjectMember
      │
      │ Many-To-One
      ▼
     Role
```

---

# Tecnologías utilizadas

El proyecto utiliza principalmente:

* **Java 21**
* **Spring Boot 3.5.14**
* **Spring Web**
* **Spring Data JPA**
* **Hibernate**
* **Bean Validation**
* **Spring Boot Actuator**
* **MySQL**
* **MapStruct**
* **Lombok**
* **Maven**
* **REST API**

---

# Dependencias principales

## Spring Web

Utilizado para desarrollar los controladores y endpoints REST.

---

## Spring Data JPA

Permite administrar la persistencia mediante repositorios.

---

## Validation

Permite validar los DTOs recibidos por la API.

Ejemplos de validaciones:

```text
@NotNull
@Positive
@Valid
```

---

## MySQL Connector

Permite la conexión entre Spring Boot y MySQL.

---

## MapStruct

Utilizado para convertir datos entre:

```text
DTO ↔ Entity
```

---

## Lombok

Reduce código repetitivo mediante anotaciones como:

```text
@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
@NoArgsConstructor
```

---

## Actuator

Incluido para proporcionar información técnica y monitoreo de la aplicación.

---

# Requisitos

Antes de ejecutar el proyecto es necesario contar con:

```text
Java 21+
Maven
MySQL Server
Git
```

Puedes verificar Java con:

```bash
java -version
```

Y Maven con:

```bash
mvn -version
```

También puedes utilizar el Maven Wrapper incluido en el proyecto:

```bash
./mvnw -version
```

En Windows:

```bash
mvnw.cmd -version
```

---

# Instalación

## 1. Clonar el repositorio

Mediante SSH:

```bash
git clone git@github.com:Fabbian-91/TaskFlow.git
```

Ingresar al proyecto:

```bash
cd TaskFlow
```

---

## 2. Crear la base de datos

Crear una base de datos MySQL para TaskFlow.

Por ejemplo:

```sql
CREATE DATABASE taskflow_db;
```

> El nombre debe coincidir con la configuración establecida en `application.properties`.

---

# Configuración

La aplicación necesita configurar la conexión a MySQL.

Una configuración recomendada utilizando variables de entorno sería:

```properties
spring.application.name=TaskFlowApi

spring.datasource.url=jdbc:mysql://localhost:3306/taskflow_db
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
```

Las credenciales reales no deberían almacenarse directamente dentro del repositorio.

---

## Variables de entorno

Ejemplo:

```text
DB_USERNAME=root
DB_PASSWORD=tu_password
```

> No se recomienda publicar usuarios, contraseñas, tokens, claves privadas u otras credenciales dentro del repositorio.

---

# Compilar el proyecto

Desde la raíz del proyecto:

```bash
mvn clean install
```

También puede utilizarse Maven Wrapper:

```bash
./mvnw clean install
```

En Windows:

```bash
mvnw.cmd clean install
```

---

# Ejecutar la aplicación

Con Maven:

```bash
mvn spring-boot:run
```

Con Maven Wrapper:

```bash
./mvnw spring-boot:run
```

En Windows:

```bash
mvnw.cmd spring-boot:run
```

---

# Probar la API

Una vez iniciada la aplicación se pueden probar los módulos actualmente disponibles.

## Usuarios

```text
GET    /api/user
GET    /api/user/{id}
POST   /api/user
PUT    /api/user/{id}
DELETE /api/user/{id}
```

---

## Roles

```text
GET    /api/role
GET    /api/role/{id}
POST   /api/role
PUT    /api/role/{id}
DELETE /api/role/{id}
```

---

## Proyectos

```text
GET    /api/project
GET    /api/project/{id}
POST   /api/project
PUT    /api/project/{id}
DELETE /api/project/{id}
```

---

# Flujo completo actual

Un flujo típico utilizando los módulos existentes sería:

```text
Crear usuario
      │
      ▼
Crear rol
      │
      ▼
Relacionar usuario y rol
      │
      ▼
Crear proyecto
      │
      ▼
Asignar propietario
      │
      ▼
Crear ProjectMember
      │
      ▼
Relacionar:
Proyecto + Usuario + Rol
```

Esto establece la base necesaria para incorporar posteriormente la gestión de tareas.

---

# Flujo completo futuro de TaskFlow

Cuando todos los módulos estén desarrollados, un flujo típico será:

```text
Crear usuario
      │
      ▼
Asignar rol
      │
      ▼
Crear proyecto
      │
      ▼
Agregar miembros
      │
      ▼
Crear tarea
      │
      ▼
Asignar tarea
      │
      ▼
Observer detecta evento
      │
      ▼
NotificationService
      │
      ▼
Strategy selecciona canal
      │
      ▼
Usuario recibe notificación
      │
      ▼
Actualizar tarea
      │
      ▼
Agregar comentarios
      │
      ▼
Completar tarea
```

---

# Características principales

* API REST desarrollada con Spring Boot.
* Arquitectura modular por funcionalidades.
* Gestión de usuarios.
* Gestión de roles.
* Gestión de proyectos.
* Gestión de miembros de proyectos.
* Relación Many-To-Many entre usuarios y roles.
* Asignación de propietarios a proyectos.
* Asignación de roles por miembro del proyecto.
* Restricción para evitar miembros duplicados.
* Separación mediante Controllers.
* Separación mediante Services.
* Persistencia mediante Repositories.
* DTOs de Request y Response.
* Conversión mediante MapStruct.
* Validaciones centralizadas.
* Manejo estructurado de excepciones.
* Respuestas comunes mediante `ApiResponse`.
* Persistencia mediante Spring Data JPA.
* MySQL como base de datos.
* Maven como gestor de dependencias.
* Java 21.
* Preparado para incorporar tareas.
* Preparado para incorporar comentarios.
* Preparado para incorporar notificaciones.
* Diseño previsto con Observer.
* Diseño previsto con Strategy.

---

# Principios aplicados

Durante el desarrollo de TaskFlow se busca mantener principios de diseño que faciliten el mantenimiento del proyecto.

## Single Responsibility Principle

Cada clase debe encargarse principalmente de una responsabilidad.

```text
Controller → HTTP
Service → negocio
Repository → persistencia
Mapper → transformación
Validator → validación
```

---

## Separation of Concerns

Cada módulo mantiene separadas las diferentes responsabilidades.

```text
user/
├── controller
├── dto
├── entity
├── mapper
├── repository
├── service
└── validator
```

---

## Open/Closed Principle

El uso futuro de Strategy permitirá agregar nuevos tipos de notificación sin modificar continuamente la lógica principal.

```text
NotificationStrategy
     │
     ├── InApp
     ├── Email
     └── Nueva estrategia
```

---

## Bajo acoplamiento

Observer permitirá que los servicios del dominio no tengan que ejecutar directamente toda la lógica asociada con las notificaciones.

```text
TaskService
     │
     ▼
Evento
     │
     ▼
Observer
```

en lugar de:

```text
TaskService
 ├── guardar tarea
 ├── validar tarea
 ├── cambiar estado
 ├── crear notificación
 ├── enviar correo
 └── administrar todos los canales
```

---

# Estado actual del proyecto

Actualmente se encuentra implementada la base arquitectónica del sistema.

```text
✅ User
✅ Role
✅ Project
✅ ProjectMember

🚧 Task
🚧 Comment
🚧 Notification
🚧 Observer
🚧 Strategy
```

Los elementos marcados como pendientes representan la evolución prevista del proyecto.

---

# Roadmap

```text
User
  │
  ▼
Role
  │
  ▼
Project
  │
  ▼
ProjectMember
  │
  ▼
Task
  │
  ▼
Comment
  │
  ▼
Notification
  │
  ├── Observer
  │
  └── Strategy
  │
  ▼
Security
  │
  ▼
Testing
  │
  ▼
Docker
```

---

# Posibles mejoras futuras

El proyecto puede ampliarse incorporando:

* Módulo completo de tareas.
* Estados de tareas.
* Prioridades.
* Fechas límite.
* Asignación de tareas.
* Comentarios.
* Historial de actividad.
* Notificaciones internas.
* Patrón Observer.
* Patrón Strategy.
* Spring Security.
* Autenticación con JWT.
* Autorización basada en roles.
* Protección de endpoints.
* Swagger / OpenAPI.
* Pruebas unitarias con JUnit.
* Mockito.
* Pruebas de integración.
* Testcontainers.
* Docker.
* Docker Compose.
* CI/CD con GitHub Actions.
* Logging.
* Métricas.
* Observabilidad.
* Despliegue en la nube.

---

# Objetivo académico y técnico

TaskFlow busca ir más allá de una aplicación CRUD básica.

El proyecto permite trabajar conceptos como:

* Arquitectura backend.
* Diseño modular.
* APIs REST.
* Programación orientada a objetos.
* Relaciones JPA.
* Spring Data JPA.
* DTOs.
* Mappers.
* Validaciones.
* Excepciones.
* Servicios.
* Repositorios.
* Interfaces genéricas.
* Patrones de diseño.
* Eventos.
* Bajo acoplamiento.
* Principios SOLID.
* Persistencia relacional.
* Pruebas.
* Docker.

La intención es construir progresivamente una aplicación backend organizada, mantenible y preparada para incorporar nuevas funcionalidades.

---

# Autor

Proyecto desarrollado por **Fabbian-91** como implementación de un sistema de gestión de proyectos y tareas utilizando **Java, Spring Boot, Spring Data JPA y MySQL**, con una arquitectura modular y aplicación progresiva de patrones de diseño.
