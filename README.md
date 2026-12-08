# InvoiceEase

A simple invoice and payment management web application for a small business.

## Stack
- Java 21 and Maven WAR
- Traditional Spring MVC (not Spring Boot)
- JSP, JSTL, HTML, CSS and JavaScript
- JPA with Hibernate as the persistence provider
- MySQL and Apache Tomcat 10.1

## Modules
- Owner registration and login
- Customer management
- Invoice creation with line items and GST
- Full and partial payment recording
- Dashboard and printable invoice pages

## Local setup
1. Install JDK 21, Maven, MySQL 8+ and Tomcat 10.1.
2. Execute `database/schema.sql` in MySQL.
3. Update `src/main/resources/application.properties` with your local MySQL credentials.
4. Run `mvn clean package`.
5. Deploy `target/InvoiceEase.war` to Tomcat's `webapps` folder.
6. Open `http://localhost:8080/InvoiceEase/`.

The project uses Hibernate only as the JPA provider; application persistence code will use standard JPA APIs.