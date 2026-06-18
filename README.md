# MovieApp

MovieApp is a Java web application for managing movies, actors, directors, genres, and user movie lists. It uses JSP pages, servlets, DAO/service layers, Maven, and an H2 database.

## Features

- User registration, login, and logout
- Admin dashboard for managing movies, actors, directors, genres, and users
- Movie create, update, delete, search, and browse flows
- User movie list support
- Servlet filters for login, admin access, and request encoding

## Tech Stack

- Java 11
- Maven
- JSP and Java Servlets
- Tomcat 9 compatible `javax.servlet` APIs
- H2 Database
- JSTL
- BCrypt
- JJWT

## Project Structure

```text
MovieApp/
|-- pom.xml
|-- mvnw
|-- mvnw.cmd
|-- src/
|   `-- main/
|       |-- java/com/movieapp/
|       |   |-- dao/
|       |   |-- daoimpl/
|       |   |-- filter/
|       |   |-- service/
|       |   |-- servlet/
|       |   |-- util/
|       |   `-- vo/
|       |-- resources/
|       |   `-- database.properties
|       `-- webapp/
|           |-- WEB-INF/
|           |   `-- web.xml
|           |-- admin/
|           `-- *.jsp
|-- .gitignore
|-- LICENSE
`-- README.md
```

## Prerequisites

- JDK 11 or newer
- Maven, or the included Maven wrapper
- Apache Tomcat 9 for deployment

## Build

On Windows:

```powershell
.\mvnw.cmd clean package
```

On macOS/Linux:

```bash
./mvnw clean package
```

The WAR file is generated at:

```text
target/MovieApp.war
```

## Run

Deploy `target/MovieApp.war` to Tomcat 9, then open:

```text
http://localhost:8080/MovieApp/
```

The project also includes the Tomcat Maven plugin configuration. If your local setup supports it, you can run:

```bash
mvn tomcat7:run
```

With the current plugin configuration, the app runs at:

```text
http://localhost:8080/
```

## Database

Database connection settings are stored in:

```text
src/main/resources/database.properties
```

Current defaults:

```properties
driver=org.h2.Driver
url=jdbc:h2:~/MovieApp;AUTO_SERVER=TRUE
user=sa
password=
```

## License

This project is licensed under the MIT License. See [LICENSE](LICENSE).
