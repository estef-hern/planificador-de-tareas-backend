# PlanZen Backend

Backend de **PlanZen**, una aplicación web de planificación y gestión de tareas. Proporciona una API REST para administrar tareas y sus diferentes estados, utilizando Java, Spring Boot y MySQL.

## Tecnologías

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Gradle

## Funcionalidades

- Crear y gestionar tareas.
- Consultar tareas.
- Actualizar información de las tareas.
- Gestionar estados de las tareas.
- Asignar responsables.
- Establecer fechas de entrega.
- Detectar tareas atrasadas.
- Completar y deshacer la finalización de tareas.
- Gestionar categorías.
- Eliminar tareas y restaurarlas desde la papelera.
- Eliminar tareas permanentemente.

## Estructura del proyecto

```text
backend/
├── gradle/
├── src/
│   ├── main/
│   │   ├── java/com/planificador/backend/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── entity/
│   │   │   ├── exception/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   ├── BackendApplication.java
│   │   │   └── SecurityConfig.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── .gitignore
├── build.gradle
├── settings.gradle
├── gradlew
└── gradlew.bat
```

## Requisitos

Antes de ejecutar el proyecto necesitas:

- Java instalado.
- MySQL instalado y funcionando.
- Una base de datos MySQL creada.
- Las variables de entorno configuradas.

## Configuración de la base de datos

Crea una base de datos en MySQL. Por ejemplo:

```sql
CREATE DATABASE planificador_db;
```

Configura las siguientes variables de entorno en tu equipo:

| Variable | Descripción |
|---|---|
| `DB_URL` | URL de conexión a MySQL |
| `DB_USERNAME` | Usuario de MySQL |
| `DB_PASSWORD` | Contraseña de MySQL |

Ejemplo de `DB_URL`:

```text
jdbc:mysql://localhost:3306/planificador_db
```

Las credenciales de la base de datos no se encuentran almacenadas en el repositorio. Cada desarrollador debe configurar sus propias variables de entorno.

## Ejecutar el proyecto

Clona el repositorio:

```bash
git clone <URL_DEL_REPOSITORIO>
```

Entra en la carpeta del backend:

```bash
cd PlanZen-backend
```

Ejecuta el proyecto utilizando Gradle Wrapper:

**Windows:**

```bash
gradlew.bat bootRun
```

**Linux o macOS:**

```bash
./gradlew bootRun
```

También puedes abrir el proyecto en IntelliJ IDEA y ejecutar la clase `BackendApplication`.

## Configuración local

El archivo `application.properties` utiliza variables de entorno para la conexión a MySQL.

Cada desarrollador debe configurar sus propias credenciales y conexión local. No se deben subir contraseñas ni credenciales reales al repositorio.
