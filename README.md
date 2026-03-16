# Rate My CSUSM

## Overview

**Rate My CSUSM** is a web-based platform designed to help students at California State University San Marcos make more informed decisions when selecting courses and professors.

The system allows students to view professor profiles, read anonymous reviews from other students, submit their own ratings and feedback, and connect with other students who share similar academic interests.

The goal of the project is to provide a centralized academic feedback and networking platform that improves the course selection process and strengthens the student community at CSUSM.

This project was developed as part of **CS 370 – Software Engineering Principles**.

---

## Team Members

Team #13 – Cougar Connect

* Ren Umali
* Matthew Ganan
* Sergio Torices
* Jordan Burgo

---

## Project Goals

The main objectives of the system are:

* Allow students to **search for professors and courses**
* Provide **anonymous student reviews and ratings**
* Help students **make informed course selections**
* Allow students to **connect with other students**
* Provide professors with **aggregated feedback on teaching performance**

---

## Core Features

### User Accounts

Users can create accounts using a valid university email address. Authentication ensures that only legitimate students can submit reviews.

### Professor Profiles

Each professor has a profile that displays:

* Department
* Courses taught
* Overall rating
* Anonymous student reviews

### Review System

Students can submit anonymous reviews for professors they have taken courses with. Reviews include:

* Numerical rating (1–5)
* Written feedback
* Associated course information

Students can also edit or delete their reviews.

### Student Profiles

Each student profile includes:

* Major
* Graduation year
* Interests
* Optional public visibility settings

Profiles allow students to discover and connect with peers who share similar academic paths.

### Messaging and Forums

The system supports student interaction through:

* Direct messaging
* Forum posts
* Comments on posts

These features allow students to discuss courses, share experiences, and build connections.

### Administrative Controls

Administrators can moderate the platform by:

* Removing inappropriate reviews
* Resolving flagged content
* Deactivating user accounts

---

## System Architecture

The system is designed using object-oriented principles. The core entities in the system include:

* User
* Student
* Professor
* Admin
* Review
* Course
* CourseSection
* Message
* Forum
* Post
* Comment

User-related functionality is managed through the **UserService** class, which handles:

* User registration
* Authentication
* Email validation
* User lookup
* Account deactivation

---

## Technology Stack

Planned technologies for development include:

Backend:

* Java

Database:

* Relational database (planned)

Platform:

* Web-based application accessible through modern browsers

---

## Repository Structure

Example project structure:

```
src/
 ├── UserService.java
 ├── User.java
 ├── Student.java
 ├── Professor.java
 ├── Admin.java
 ├── Review.java
 ├── Course.java
 ├── Message.java
 ├── Forum.java
 ├── Post.java
 └── Comment.java
```

---

## Deployment Requirements

The system is designed to run as a **web-based application** accessible through modern browsers such as:

* Chrome
* Firefox
* Safari
* Edge

Users will only need an internet connection and a standard device to access the platform.

---

## Security Considerations

The system includes several security measures:

* Passwords are stored using **hashed encryption**
* Only authenticated users can submit reviews
* Reviews are displayed **anonymously**
* Administrative logs track moderation actions

---

## Future Improvements

Potential future features include:

* Integration with the MyCSUSM system for real-time course data
* Automated professor data import
* Mobile application support
* Enhanced recommendation algorithms for courses and professors
* Expanded networking and club features

---

## Course Information

CS 370 – Software Engineering Principles
California State University San Marcos

Semester Project – Team #13
