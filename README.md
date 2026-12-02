# Bookstore Servlet Controller

A Jakarta Servlet that accepts book details from an HTML form and inserts them into the MySQL database used by the student records application. It demonstrates the controller role in a servlet-based web application.

## Features

- HTML form for a book title and author.
- `POST /bookstore` handled by `BookstoreController`.
- Insert through JDBC with a parameterized statement.
- Packaged as a WAR file for deployment to a servlet container.

## Technology

Java, Jakarta Servlet API 5, JDBC, MySQL, Maven

## Prerequisites

JDK 17 or later, Maven, Apache Tomcat 10 or later, a MySQL server with an `ebookdb` database and a `books` table, and the MySQL JDBC driver available to Tomcat

## Getting started

1. Update the JDBC settings in `BookstoreController.java`.
2. Build the WAR file with `mvn package`.
3. Deploy `target/servlet-controller-1.0.0.war` to Tomcat and open the application's root URL.

## Project structure

| Path | Description |
|---|---|
| `src/main/java/com/example/BookstoreController.java` | Servlet controller |
| `src/main/webapp/index.html` | Book entry form |
| `src/main/webapp/WEB-INF/web.xml` | Servlet mapping |
| `pom.xml` | Maven build |

## Context

Experiment 7 of the web technologies laboratory course.
