# Flight Management System

## Overview

The Flight Booking System is a web application developed using **Spring MVC, JDBC, JSP, and MySQL**.
It allows users to search for flights, book tickets, and manage bookings, while administrators can manage flights and view reports.

The application follows a **layered architecture** with Controller, Service, and DAO layers.

---

## Features

### User Features

* User registration and login
* Search flights by source and destination
* Book flight tickets
* View booking history
* Cancel bookings

### Admin Features

* Add new flights
* View upcoming flight reports
* View completed flight reports
* Monitor total bookings and revenue

---

## Technologies Used

| Technology    | Purpose                   |
| ------------- | ------------------------- |
| Java          | Core programming language |
| Spring MVC    | Web framework             |
| JDBC Template | Database interaction      |
| JSP           | View layer                |
| MySQL         | Database                  |
| HTML/CSS      | Frontend UI               |
| Maven         | Dependency management     |
| Apache Tomcat | Application server        |

---

## Project Structure

```
src/main/java/com/deloitte
│
├── config          → Core configuration of Spring MVC
├── controller      → Handles HTTP requests
├── service         → Business logic layer
├── service.impl    → Service implementations
├── dao             → Data access layer
├── dao.impl        → Data access layer implementation
├── dto             → Data transfer objects
├── model           → Entity classes
├── exception       → Custom exceptions and global handler
├── util            → Utility classes such as session key constants
```

Views are located in:

```
src/main/webapp/WEB-INF/views
```

---

## Database

The application uses **MySQL** for storing:

* Users
* Flights
* Bookings
* Tickets

Important tables include:

* `user`
* `flight`
* `booking`
* `ticket`

---

## Error Handling

A **Global Exception Handler** is implemented using `@ControllerAdvice` to:

* Catch unexpected errors
* Invalidate user sessions if required
* Display a user-friendly error page

---

## How to Run the Project

1. Clone the repository

```
git clone <repository-url>
```

2. Import the project into **Eclipse / IntelliJ** as a Maven project.

3. Configure the **MySQL database** and update database credentials.

4. Run the project on **Apache Tomcat** server.

5. Open the application in the browser:

```
http://localhost:8080/FlightManagementSystem/
```

---

## Future Improvements

* Payment gateway integration
* Seat selection feature
* Email notifications for bookings
* Flight schedule management
* Responsive UI using modern frameworks

---

## Author

Developed as part of a **Java Spring MVC project**.
