# InvoiceEase
A minimalist invoice and payment management system for a small business.

## Stack
Java 21, Maven WAR, traditional Spring MVC (not Spring Boot), JSP/JSTL, JPA with Hibernate provider, MySQL, Apache Tomcat 10.1.

## Planned modules
- Owner registration and login
- Customer management
- GST invoices with multiple line items
- Full and partial payment tracking
- Dashboard and printable invoices

## Local setup
1. Install JDK 21, Maven, MySQL 8+ and Tomcat 10.1.
2. Run `database/schema.sql` in MySQL.
3. Set credentials in `src/main/resources/application.properties`.
4. Build with `mvn clean package`.
5. Deploy `target/InvoiceEase.war` to Tomcat's `webapps` directory.
6. Open `http://localhost:8080/InvoiceEase/`.

Hibernate is used only as the JPA provider; application persistence uses standard JPA APIs.
