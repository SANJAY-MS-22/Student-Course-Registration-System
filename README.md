# Student Course Registration System

A web-based Student Course Registration System developed using Java, Spring Boot, Thymeleaf, HTML, CSS, and MySQL.

## Project Overview

This application helps manage student course registrations. It allows users to register students for courses, view registration details, update records, delete registrations, and generate reports with search and filtering options.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Thymeleaf
- HTML5
- CSS3
- Maven
- Eclipse IDE

## Features

- Student Master Management
- Course Master Management
- Student Course Registration
- Dashboard with total student, course, and registration counts
- View Registration Reports
- Search registrations by student name
- Filter registrations by course and status
- Combined Search and Filtering
- Sort registrations by date
- Edit Registration Details
- Delete Registration Details
- Payment Amount Validation
- MySQL Database Integration

## Database Structure

The project uses three main tables:

1. `student_master` – Stores student details.
2. `course_master` – Stores course details.
3. `registration_transaction` – Stores registration transactions with student and course foreign keys.

## Project Architecture

- Entity Layer – Represents database tables.
- Repository Layer – Handles database operations.
- Service Layer – Contains business logic.
- Controller Layer – Handles web requests.
- Thymeleaf Templates – Displays the web pages.
- Static CSS – Provides application styling.

## How to Run the Project

1. Clone or download this repository.
2. Import the project into Eclipse as an existing Maven project.
3. Create a MySQL database named `student_registration`.
4. Configure your MySQL username and password in `application.properties`.
5. Run `StudentRegistrationApplication.java`.
6. Open your browser and visit:

   `http://localhost:8080`

## Author

Sanjay

Java Full Stack Developer
