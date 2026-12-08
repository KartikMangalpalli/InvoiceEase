# InvoiceEase
A minimalist invoice and payment management system for a small business.

## Technology stack
- Java 21 and Maven
- Traditional Spring MVC (not Spring Boot)
- Servlets, JSP and JSTL
- JPA with Hibernate as the persistence provider
- MySQL 8+
- Apache Tomcat 10.1

## Features
- Owner registration and login with BCrypt password hashing
- Customer directory with add and delete operations (customers linked to invoices cannot be deleted)
- Invoice creation with multiple line items, GST calculation and due dates
- Invoice detail page with browser print / Save as PDF
- Full and partial payment recording with overpayment validation
- Dashboard showing customer count, invoice count and outstanding amount
- Per-account data filtering for customer and invoice records

## Run locally
1. Install JDK 21, Maven, MySQL 8+ and Apache Tomcat 10.1.
2. Execute `database/schema.sql` in MySQL.
3. Update `db.username` and `db.password` in `src/main/resources/application.properties`.
4. From the project root, run `mvn clean package`.
5. Copy `target/InvoiceEase.war` into Tomcat's `webapps` folder and start Tomcat.
6. Open `http://localhost:8080/InvoiceEase/`.

The project uses Hibernate as the JPA provider; persistence access is written against standard JPA APIs. No cloud service or payment gateway is required.

## Notes
This repository is being developed for local academic demonstration. Run the build and test it against your local MySQL/Tomcat environment before presenting it.

## Build verification
GitHub Actions runs a Maven WAR build on pushes and pull requests to `main`. A successful build confirms compilation and packaging; database and browser workflows should also be exercised with a local MySQL and Tomcat instance.
