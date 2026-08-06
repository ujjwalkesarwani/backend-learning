# JDBC (Java Database Connectivity)

## What is JDBC?

JDBC (Java Database Connectivity) is the standard Java API used to connect Java applications with relational databases like PostgreSQL, MySQL, Oracle, SQL Server, etc.

It allows Java programs to:

- Connect to a database
- Execute SQL queries
- Retrieve data
- Insert, Update and Delete records
- Manage transactions

---

## Why JDBC?

- Standard API provided by Java
- Database independent
- Foundation of Java Backend Development
- Used internally by frameworks like Spring JDBC, Hibernate and Spring Data JPA

---

## JDBC Architecture

Java Application
│
▼
JDBC API
│
▼
JDBC Driver
│
▼
Relational Database

---

## Main Components

- DriverManager
- Connection
- Statement
- PreparedStatement
- CallableStatement
- ResultSet
- SQLException

---

## JDBC Workflow

1. Add JDBC Driver
2. Load Driver (Modern JDBC does this automatically)
3. Establish Database Connection
4. Create Statement / PreparedStatement
5. Execute SQL Query
6. Process ResultSet
7. Close Resources
