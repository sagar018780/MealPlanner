# 🍽️ Meal Planner Application

## 📌 Project Overview

The Meal Planner is a Full Stack Web Application developed using **Spring Boot, React JS, and MySQL**. It allows users to manage meal information through a simple and user-friendly interface.

The application follows a REST API architecture, where React communicates with the Spring Boot backend using Axios.

## 🚀 Technologies Used

### Backend
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- RESTful APIs
- MySQL

### Frontend
- React JS
- JavaScript
- HTML5
- Axios
- React Router DOM

### Tools
- Eclipse IDE
- Visual Studio Code
- MySQL Workbench
- Postman
- Git & GitHub

## ✨ Features

- Create and add new meals.
- View all available meals.
- Retrieve meal details using ID.
- Update existing meal information.
- Delete meal records.
- React frontend integrated with Spring Boot REST APIs.
- MySQL database integration.

## 📂 Project Structure

```text
MealPlanner/
│
├── meal-backend/
│   ├── src/main/java/
│   │   └── controller/
│   │   └── service/
│   │   └── repository/
│   │   └── entity/
│   │
│   ├── src/main/resources/
│   │   └── application.properties
│   │
│   └── pom.xml
│
├── meal-frontend/
│   ├── public/
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── services/
│   │   ├── App.js
│   │   └── index.js
│   │
│   └── package.json
│
└── README.md
```

## ⚙️ Installation and Setup

### 1. Clone the Repository

```bash
git clone https://github.com/sagar018780/MealPlanner.git
```

### 2. Backend Setup

- Open the backend folder in Eclipse.
- Configure MySQL database credentials in `application.properties`.
- Create the required MySQL database.
- Run the Spring Boot application.

Backend URL:

`http://localhost:3306`

### 3. Frontend Setup

Navigate to the frontend folder:

```bash
cd meal-frontend
```

Install dependencies:

```bash
npm install
```

Start React application:

```bash
npm start
```

Frontend URL:

`http://localhost:3000`

## 🔗 API Integration

The React frontend communicates with the Spring Boot backend using Axios.

| HTTP Method | Operation |
|---|---|
| POST | Create Meal |
| GET | Get All Meals |
| GET | Get Meal By ID |
| PUT | Update Meal |
| DELETE | Delete Meal |

## 🗄️ Database

**Database:** MySQL

Spring Data JPA and Hibernate are used for database operations and entity management.

## 🎯 Project Objective

The main objective of this project is to understand and implement Full Stack Web Development concepts, including REST API development, database connectivity, CRUD operations, and frontend-backend integration.

## 👨‍💻 Developer

**Adepu Sagar**

Java Full Stack Developer | Aspiring Software Developer

