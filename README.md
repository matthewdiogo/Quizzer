# Quizzer

[![Java](https://img.shields.io/badge/Java-21-blue)](https://www.oracle.com/java/)
[![Maven](https://img.shields.io/badge/Maven-3.9+-brightgreen)](https://maven.apache.org/)
[![Build Status](https://img.shields.io/badge/build-passing-success)]()
[![License](https://img.shields.io/badge/license-Academic-lightgrey)]()
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15-blue)](https://www.postgresql.org/)

**Quizzer** is a **Java-based quiz game** that allows users to log in, create questions and quizzes, and play them.

The project is written in **Java 21**, uses **Maven** for building and testing, and includes SQL scripts and other resources for data management.

---

## Table of Contents

<details>
  <summary>Table of Contents</summary>
  <ol>
    <li><a href="#about">About</a></li>
    <li><a href="#tech-stack">Tech Stack</a></li>
    <li>
      <a href="#getting-started">Getting Started</a>
      <ul>
        <li><a href="#prerequisites">Prerequisites</a></li>
        <li><a href="#installation">Installation</a></li>
        <li><a href="#running-the-project">Running the Project</a></li>
      </ul>
    </li>
    <li><a href="#project-structure">Project Structure</a></li>
    <li><a href="#features">Features</a></li>
    <li><a href="#testing">Testing</a></li>
    <li><a href="#authors">Authors</a></li>
    <li><a href="#license">License</a></li>
  </ol>
</details>

---

## About

Quizzer is a console-based application that allows users to create and play quizzes.  
Users can create an account, log in securely, create questions adn quizzes and play them.
The project simulates a simplified streaming service interface for academic use.

---

## Tech Stack

- **Programming Language:** Java 21  
- **Build Tool:** Maven 3.9
- **Testing Framework:** JUnit  
- **Data Storage:** SQL files, `.java` classes, resource files  
- **Other Files:** `emojis.txt`, `.gitignore`, `pom.xml`, `hash_test.py`

---

## Getting Started

### Prerequisites

Make sure the following are installed:

- Java 21 or higher  
- Apache Maven 3.9 or higher  

---

### Installation & Run

Clone the repository:

```bash
git clone https://gitlab.com/dawson-cst-cohort-2027/331/section-3/username/quizproject.git
git checkout feature_Hashing
```

initialize and populate a db with the given .sql files 
(must have your own db.properties with credentials)

look at cmd.txt to activate emojis on windows

Using Maven (recommended):

```bash
mvn clean install
mvn exec:java -Dexec.mainClass="project.App"
```

## Project Structure
```
├── code
│   ├── pom.xml
│   ├── src
│   │   ├── main
│   │   │   └── java
│   │   │       └── database2
│   │   │           └── quizproject
│   │   │               ├── App.java
│   │   │               ├── classes
│   │   │               │   ├── Answers.java
│   │   │               │   ├── Options.java
│   │   │               │   ├── Questions.java
│   │   │               │   ├── quiz_questions.java
│   │   │               │   ├── Quizzes.java
│   │   │               │   ├── Scores.java
│   │   │               │   └── User.java
│   │   │               ├── dao
│   │   │               │   ├── AnswersDAO.java
│   │   │               │   ├── QuestionsDAO.java
│   │   │               │   ├── QuizzesDAO.java
│   │   │               │   ├── ScoresDAO.java
│   │   │               │   └── UsersDAO.java
│   │   │               ├── menus
│   │   │               │   ├── Admin.java
│   │   │               │   ├── Authentication.java
│   │   │               │   ├── Player.java
│   │   │               │   ├── QuestionCreator.java
│   │   │               │   ├── QuestionManager.java
│   │   │               │   ├── QuizManager.java
│   │   │               │   └── UserManager.java
│   │   │               └── util
│   │   │                   ├── ColorCodes.java
│   │   │                   ├── DbConnection.java
│   │   │                   ├── GameBanner.java
│   │   │                   └── InputHandling.java
│   │   └── test
│   │       └── java
│   │           └── database2
│   │               └── quizproject
│   │                   └── AppTest.java
│   └── target
│       ├── classes
│       │   └── database2
│       │       └── quizproject
│       │           ├── App.class
│       │           ├── classes
│       │           │   ├── Answers.class
│       │           │   ├── Options.class
│       │           │   ├── Questions.class
│       │           │   ├── quiz_questions.class
│       │           │   ├── Quizzes.class
│       │           │   ├── Scores.class
│       │           │   └── User.class
│       │           ├── dao
│       │           │   ├── AnswersDAO.class
│       │           │   ├── QuestionsDAO.class
│       │           │   ├── QuizzesDAO.class
│       │           │   ├── ScoresDAO.class
│       │           │   └── UsersDAO.class
│       │           ├── menus
│       │           │   ├── Admin.class
│       │           │   ├── Authentication.class
│       │           │   ├── Player.class
│       │           │   ├── QuestionCreator.class
│       │           │   ├── QuestionManager.class
│       │           │   ├── QuizManager.class
│       │           │   └── UserManager.class
│       │           └── util
│       │               ├── ColorCodes.class
│       │               ├── DbConnection.class
│       │               ├── GameBanner.class
│       │               └── InputHandling.class
│       └── test-classes
│           └── database2
│               └── quizproject
│                   └── AppTest.class
├── db.properties (must be added by user)
├── emojis.txt
├── hash_test.py
├── init-tables.sql
└── README.md
```

## Features
- User registration and authentication
- Admin menu's to manage users, questions and quizzes
- Player game and leaderboard
- Add/remove questions from a quiz
- create/delete quizzes
- database data storage (sql)

## Testing

No unit testing for this program

## Authors
Matthew Maldari
@Dawson College

## License

This project is for academic and educational purposes only.