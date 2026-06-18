# Movie-Information-Management-System

A Java J2EE web application for managing movies, directors, actors, and genres with role-based admin and user interfaces.

## Features

- **User Management**: User registration and authentication
- **Admin Dashboard**: Comprehensive admin panel with statistics and charts
- **Movie Management**: Add, edit, delete movies with associations
- **CRUD Operations**: Directors, Actors, and Genres management
- **Advanced Search**: Search and filter movies by multiple criteria
- **Global Movie Browsing**: Users can browse all movies and add them to their personal list
- **Return-to-Origin**: Smart navigation that returns users to the previous page after actions

## Tech Stack

- Java J2EE
- Apache Tomcat
- Derby Database
- Bootstrap 5
- Chart.js
- Maven

## Project Structure

```
MovieApp/
├── src/
│   ├── main/
│   │   ├── java/com/movieapp/
│   │   │   ├── dao/          # Data Access Objects interfaces
│   │   │   ├── daoimpl/      # DAO implementations
│   │   │   ├── servlet/      # HTTP Servlets
│   │   │   ├── service/      # Business logic services
│   │   │   ├── util/         # Utility classes
│   │   │   └── vo/           # Value Objects
│   │   └── webapp/           # JSP files and static resources
│   └── test/
├── pom.xml                   # Maven configuration
└── README.md
```

## Running the Application

1. Ensure Java JDK 8+ and Maven are installed
2. Build the project:
   ```bash
   mvn clean package
   ```
3. Deploy to Apache Tomcat
4. Access at `http://localhost:8080/MovieApp`

## Default Credentials

- Admin: credentials set up during DB initialization
- Users: Register through the user registration page

## Database

Derby database configured in `WEB-INF/classes/database.properties`

## License

This project is for educational purposes.
