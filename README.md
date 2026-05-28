# VRPS - Virtual Recruitment Processing System

A role-based recruitment management web application built using Spring MVC, Hibernate, JSP, Maven, and MySQL.

## Developed By

Prince Kumar

GitHub: https://github.com/Princekumarbharti-dev

---

# Project Overview

VRPS (Virtual Recruitment Processing System) is a web-based recruitment platform designed to streamline the hiring process within an organization.

The system allows:

* HR employees to post and manage jobs
* Candidates to apply for jobs
* Technical employees to review candidate applications
* Multi-stage recruitment workflow management

The application follows the MVC architecture using Spring Framework and Hibernate ORM.

---

# Features

## Authentication & Authorization

* Secure login system
* Role-based access control
* Session management

---

## Candidate Module

* Candidate registration
* Login functionality
* View available jobs
* Apply for jobs
* Add skills during application
* Track application status

---

## HR Module

* HR dashboard
* Post new jobs
* Enable/Disable jobs
* Manage job postings
* Review candidate applications
* Assign technical interview stages
* Final candidate selection management

---

## Technical Employee Module

* Technical dashboard
* Review assigned applications
* Submit interview feedback
* Update stage status
* Candidate qualification tracking

---

# Technologies Used

## Backend

* Java 17
* Spring MVC
* Spring ORM
* Hibernate

## Frontend

* JSP
* JSTL
* HTML5
* CSS3
* JavaScript

## Database

* MySQL

## Build Tool

* Maven

## Server

* Apache Tomcat 9

---

# Project Architecture

The project follows layered architecture:

* Controller Layer
* Service Layer
* DAO Layer
* Entity Layer
* View Layer (JSP)

---

# Main Controllers

* HomeController
* UserController
* HRController
* CandidateController
* TechController

---

# Key Functionalities

* Job Posting & Management
* Candidate Registration & Login
* Job Application Processing
* Technical Interview Stage Assignment
* Multi-role Dashboards
* Recruitment Workflow Tracking

---

# How to Run the Project

## Prerequisites

Install the following:

* Java 17
* Maven
* MySQL
* Apache Tomcat 9

---

## Clone Repository

```bash
git clone https://github.com/Princekumarbharti-dev/VRPS---Virtual-Recruitment-Processing-System.git
```

---

## Build Project

```bash
mvn clean package
```

WAR file will be generated inside:

```text
target/VRPS.war
```

---

## Deploy WAR File

Copy the WAR file into:

```text
apache-tomcat/webapps/
```

---

## Start Tomcat

### Windows

```bash
startup.bat
```

### Linux/Mac

```bash
sh startup.sh
```

---

## Access Application

Open browser:

```text
http://localhost:8080/VRPS
```

---

# Future Enhancements

* Spring Boot Migration
* REST API Integration
* JWT Authentication
* Resume Upload Feature
* Email Notifications
* Admin Dashboard
* Search & Pagination Optimization

---

# Author

Prince Kumar

GitHub:
https://github.com/Princekumarbharti-dev
