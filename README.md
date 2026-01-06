# 🧾 Smart Expense Tracker

## Java Backend Project

A production-style backend application for managing daily expenses using Java 17, Spring Boot, JPA, H2, and Gradle.

This project demonstrates clean architecture, RESTful API design, and real-world backend development practices.

## ✨ Features

* Add new expenses
* View all expenses
* Update existing expenses
* Delete expenses
* Filter expenses by category
* Filter expenses by date range
* Calculate total spending
* In-memory H2 database with web console


## 🧱 Tech Stack

* Java 17
* Spring Boot
* Spring Data JPA
* Gradle
* H2 Database
* REST APIs
* Tomcat


## 🗂 Project Structure

```css

src/main/java/com/pragya/expensetracker
├── controller
├── service
├── repository
└── model
 ``` 

## 🔗 API Endpoints

| Method | Endpoint                                       | Description             |
| ------ | ---------------------------------------------- | ----------------------- |
| POST   | `/expenses`                                    | Add new expense         |
| GET    | `/expenses`                                    | Get all expenses        |
| PUT    | `/expenses/{id}`                               | Update existing expense |
| DELETE | `/expenses/{id}`                               | Delete expense          |
| GET    | `/expenses/total`                              | Get total spending      |
| GET    | `/expenses/filter?category=Food`               | Filter by category      |
| GET    | `/expenses/date?from=2026-01-01&to=2026-01-07` | Filter by date range    |


## 🧪 Sample Requests

### Create Expense

```json
POST /expenses
{
"title": "Dinner",
"category": "Food",
"amount": 350,
"date": "2026-01-07"
}
 ``` 

### Update Expense

```json
PUT /expenses/1
{
"title": "Dinner Updated",
"category": "Food",
"amount": 500,
"date": "2026-01-07"
}
 ``` 


### ⚙ Run Locally

```bash
./gradlew bootRun
 ``` 


### Application

```bash
http://localhost:8080/expenses
 ``` 


### H2 Console

```makefile
http://localhost:8080/h2
JDBC URL: jdbc:h2:mem:expensedb
User: sa
Password: (empty)
 ``` 

### 🧠 What This Project Demonstrates
* Clean layered architecture
* RESTful backend design
* Database persistence using JPA
* Full CRUD operations
* Real-world backend workflows
* Gradle build automation


### ⭐ Why This Project Matters

This project showcases my ability to design and develop scalable Java backend services using modern Spring Boot architecture and best practices.

### 👩‍💻 Author

#### Pragya Sharma
Software Engineer — Java Backend