# InvoiceEase
### Invoice & Payment Management System

InvoiceEase is a lightweight web application for small businesses and independent service providers to manage customer records, create GST-enabled invoices, record payments, and monitor outstanding balances from one place.

This repository contains the source code for an academic Full Stack Development project. The application is designed for local execution using a traditional Spring MVC architecture.

---

## 1. Project Overview

### Problem statement
Small businesses may prepare invoices manually and track customer payments separately. This can make it difficult to maintain consistent invoice records, calculate taxes, identify unpaid invoices, and monitor outstanding amounts.

### Proposed solution
InvoiceEase provides a centralized workspace where an owner can register, maintain customers, create invoices with multiple items, and record full or partial payments. The dashboard summarizes the records stored in the database.

### Objectives
- Maintain customer information in one place.
- Generate itemized invoices with GST calculations.
- Record and track full or partial payments.
- Automatically calculate paid amounts and outstanding balances.
- Display useful business summaries on a dashboard.
- Keep each account's customer and invoice records separated.

### Intended users
Small business owners, freelancers, and service providers who need a simple local invoice and payment tracking tool.

---

## 2. Main Features

| Module | Functionality |
|---|---|
| User account | Owner registration, login, logout, and BCrypt password hashing |
| Dashboard | Customer count, invoice count, and total outstanding amount |
| Customers | Add, view, and delete customer records; customers linked to invoices cannot be deleted |
| Invoices | Create invoices with multiple line items, issue date, due date, notes, and GST |
| Invoice print | View an invoice in a printable layout and use the browser's Print / Save as PDF option |
| Payments | Record full or partial payments using cash, UPI, bank transfer, card, or other methods |
| Payment status | Track invoices as UNPAID, PARTIALLY_PAID, or PAID |

### Invoice calculation
- **Line total** = Quantity × Unit price
- **Subtotal** = Sum of all line totals
- **GST amount** = Subtotal × GST percentage ÷ 100
- **Invoice total** = Subtotal + GST amount
- **Outstanding balance** = Invoice total − Total payments received

All monetary calculations use Java `BigDecimal` to avoid common floating-point rounding issues.

### Payment validation
- A payment amount must be greater than zero.
- A payment cannot exceed the invoice's remaining balance.
- The invoice status is updated based on the amount received.

---

## 3. Application Workflow

The following flowchart shows the main user journey:

```mermaid
flowchart TD
    A([Start]) --> B{Registered owner?}
    B -- No --> C[Create account]
    C --> D[Login]
    B -- Yes --> D
    D --> E[Dashboard]
    E --> F[Manage customers]
    F --> G[Create invoice]
    G --> H[Add invoice items and GST]
    H --> I[Save invoice]
    I --> J[View or print invoice]
    J --> K[Record payment]
    K --> L{Balance remaining?}
    L -- Yes --> M[Partially paid]
    L -- No --> N[Paid]
    M --> K
    N --> O[Dashboard updated]
    O --> P([End])
```

### High-level application architecture

```mermaid
flowchart TB
    U[Owner / User] --> V[JSP Views]
    V --> C[Spring MVC Controllers]
    C --> S[Service Layer]
    S --> D[DAO Layer]
    D --> J[JPA / EntityManager]
    J --> DB[(MySQL Database)]
```

The JSP pages provide the user interface. Spring MVC controllers handle web requests, service classes contain business operations, the DAO layer performs persistence operations, and JPA communicates with MySQL.

---

## 4. Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Main programming language |
| Maven | Dependency management and build |
| Spring Framework 6 / Spring MVC | Web application framework and MVC request handling |
| Jakarta Servlets | Servlet-based web application runtime |
| JSP and JSTL | Server-rendered user interface |
| JPA | Object-relational persistence API |
| Hibernate 6 | JPA provider |
| MySQL 8+ | Relational database |
| BCrypt (Spring Security Crypto) | Password hashing |
| Apache Tomcat 10.1 | Servlet container |
| Git and GitHub | Version control and source repository |

**Note:** This is a traditional Spring MVC application, not a Spring Boot project. Hibernate is used as the JPA provider, while application persistence code uses standard JPA APIs.

---

## 5. Database Design

The application uses five main tables:

| Table | Purpose |
|---|---|
| `users` | Owner account details and password hash |
| `customers` | Customers belonging to an owner |
| `invoices` | Invoice header, dates, totals, GST, and status |
| `invoice_items` | Individual products or services listed on an invoice |
| `payments` | Payments recorded against an invoice |

### Relationship overview

```mermaid
erDiagram
    USERS ||--o{ CUSTOMERS : owns
    USERS ||--o{ INVOICES : creates
    CUSTOMERS ||--o{ INVOICES : receives
    INVOICES ||--|{ INVOICE_ITEMS : contains
    INVOICES ||--o{ PAYMENTS : receives

    USERS {
        BIGINT id PK
        VARCHAR name
        VARCHAR email
        VARCHAR password_hash
    }
    CUSTOMERS {
        BIGINT id PK
        BIGINT user_id FK
        VARCHAR name
        VARCHAR email
        VARCHAR phone
    }
    INVOICES {
        BIGINT id PK
        BIGINT user_id FK
        BIGINT customer_id FK
        VARCHAR invoice_number
        DECIMAL total
        VARCHAR status
    }
    INVOICE_ITEMS {
        BIGINT id PK
        BIGINT invoice_id FK
        VARCHAR description
        DECIMAL quantity
        DECIMAL unit_price
        DECIMAL line_total
    }
    PAYMENTS {
        BIGINT id PK
        BIGINT invoice_id FK
        DECIMAL amount
        DATE payment_date
        VARCHAR method
    }
```

The SQL script at `database/schema.sql` creates the `invoiceease` database and all five tables. JPA schema validation is enabled, so the database schema should be created before starting the application.

---

## 6. Project Structure

```text
InvoiceEase/
├── database/
│   └── schema.sql
├── src/
│   └── main/
│       ├── java/com/invoiceease/
│       │   ├── config/       # Spring and JPA configuration
│       │   ├── controller/  # MVC controllers
│       │   ├── dao/         # Database access
│       │   ├── model/       # JPA entities
│       │   └── service/     # Business logic
│       ├── resources/
│       │   └── application.properties
│       └── webapp/
│           ├── WEB-INF/
│           │   ├── views/   # JSP pages
│           │   └── web.xml
│           ├── assets/      # CSS
│           └── index.jsp
├── .github/workflows/       # GitHub Actions build
├── pom.xml
└── README.md
```

---

## 7. Setup and Execution

### Prerequisites
- JDK 21
- Apache Maven
- MySQL 8 or later
- Apache Tomcat 10.1

### Step 1 — Get the source code
Clone the repository and open the project folder in your IDE.

```bash
git clone https://github.com/KartikMangalpalli/InvoiceEase.git
cd InvoiceEase
```

### Step 2 — Create the database
Open MySQL Workbench (or a MySQL client), then execute the complete script:

`database/schema.sql`

This creates the `invoiceease` database and the required tables.

### Step 3 — Configure database credentials
Open:

`src/main/resources/application.properties`

Update the username and password for your local MySQL installation:

```properties
db.url=jdbc:mysql://localhost:3306/invoiceease?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Kolkata
db.username=root
db.password=YOUR_MYSQL_PASSWORD
```

Replace `YOUR_MYSQL_PASSWORD` with your actual MySQL password.

### Step 4 — Build the application
From the project root, run:

```bash
mvn clean package
```

The WAR file is generated at:

`target/InvoiceEase.war`

### Step 5 — Run on Tomcat
Copy `target/InvoiceEase.war` into the Tomcat `webapps` directory and start the Tomcat server.

Open:

`http://localhost:8080/InvoiceEase/`

Register an owner account to begin using the application.

---

## 8. Security and Data Handling

- Passwords are stored as BCrypt hashes, not as plain text.
- Customer and invoice queries are filtered using the logged-in owner's account ID.
- Invoice creation checks that the selected customer belongs to the current owner.
- Payment recording checks invoice ownership and prevents overpayment.
- Invoice and payment business operations use Spring-managed transactions.

This is a compact academic project, not a security-audited production billing platform. Before production use, additional hardening such as CSRF protection, stronger session controls, input validation, authorization review, backups, and deployment security would be required.

---

## 9. Scope and Limitations

Included in the current project:
- Single-owner workspace per registered account
- Customer record management
- Invoice creation and GST calculation
- Invoice print / browser Save as PDF
- Full and partial payment tracking
- Dashboard summary

Not included:
- Online payment gateway integration
- Email or SMS notifications
- Inventory and stock management
- Multi-branch accounting
- Cloud hosting or external integrations
- Full accounting, taxation filing, or e-invoicing compliance

---

## 10. Build and Testing Status

A GitHub Actions workflow runs `mvn clean package` for pushes and pull requests to the `main` branch. The latest successful workflow verifies that the project compiles and the WAR package is generated.

This automated build does **not** replace a full local integration test. Database connectivity, registration/login, customer and invoice workflows, payment calculations, and deployment should be tested with the local MySQL and Tomcat setup.

---

## 11. Future Enhancements

Possible future improvements include:
- Invoice editing and cancellation
- Search, filtering, and pagination
- Downloadable PDF generation with a PDF library
- Reports for monthly collections and overdue invoices
- Email invoice delivery
- Automated database backup and restore

---

## 12. Conclusion

InvoiceEase demonstrates how a traditional Java web application can combine Spring MVC, Servlets, JSP, JPA, and MySQL to solve a practical business problem. It brings customer details, invoice creation, GST calculations, payment records, and outstanding balance tracking into one simple application.

**Project:** InvoiceEase — Invoice & Payment Management System  
**Repository:** https://github.com/KartikMangalpalli/InvoiceEase
