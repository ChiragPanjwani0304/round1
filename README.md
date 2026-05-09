# Customer Feedback App

A simple web application where users can submit and edit feedback, and admins can manage all feedback entries.

## Tech Stack

- Java 21 + Spring Boot
- Thymeleaf
- MySQL
- Maven

## Features

**User**
- Register and log in
- Submit feedback
- Edit previously submitted feedback

**Admin**
- Full CRUD on all feedback entries via Admin Dashboard

## Role Assignment

- Registering with a `@jforce.com` email automatically assigns the **Admin** role
- All other emails are assigned the **User** role

## Setup

1. Clone the repo
2. Configure `application.properties` with your MySQL credentials
3. Run with `mvn spring-boot:run`
4. Access at `http://localhost:8080`
