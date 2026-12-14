# CivicConnect – Smart Complaint & Issue Resolution System

CivicConnect is a full-stack web application designed to simplify complaint submission, tracking, and resolution. It provides a centralized platform where users can report issues and administrators can manage complaints efficiently.

The application provides separate User and Admin dashboards with secure authentication and role-based access. It also integrates AI-powered functionality to make complaint management more efficient.

## 🚀 Features

### 👤 User Module
- User Registration and Login.
- Secure authentication using JWT.
- Submit complaints with title, description, category, and location.
- View submitted complaints.
- Track complaint status.
- Access personal complaint history.

### 🛡️ Admin Module
- Secure Admin Login.
- View all complaints submitted by users.
- Monitor complaint details.
- Update complaint status.
- Manage the complaint resolution process.

### 🤖 AI Integration
- AI-powered complaint summarization using Groq API.
- Generate concise summaries of lengthy complaint descriptions.
- Simplify complaint analysis for administrators.

### 📌 Complaint Status Management
- **PENDING** – Complaint has been submitted.
- **IN_PROGRESS** – Complaint is being addressed.
- **RESOLVED** – Complaint has been successfully resolved.

## 🛠️ Technology Stack

**Frontend**
- Angular
- TypeScript
- HTML5
- CSS3

**Backend**
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- Spring Security
- JWT Authentication
- REST APIs

**Database**
- PostgreSQL

**AI Integration**
- Groq API

**Development Tools**
- IntelliJ IDEA
- Visual Studio Code
- Postman
- Git & GitHub

## 🏗️ Application Architecture

CivicConnect follows a client-server architecture:

1. **Angular Frontend:** Provides the user interface and communicates with the backend through REST APIs.
2. **Spring Boot Backend:** Handles business logic, authentication, complaint management, and API requests.
3. **PostgreSQL Database:** Stores user information and complaint records.
4. **AI Service:** Uses the Groq API to generate concise summaries of complaint descriptions.

## 🔄 Application Workflow

1. Users register and log in to CivicConnect.
2. JWT authentication verifies user identity.
3. Users submit complaints with relevant details.
4. Complaint information is stored in the PostgreSQL database.
5. Users can view and track their submitted complaints.
6. Admins log in to access the Admin Dashboard.
7. Admins view all complaints and manage their statuses.
8. AI functionality helps administrators understand lengthy complaint descriptions through summarized information.
9. Updated complaint statuses are reflected in the User Dashboard.

## 🔐 Security

- Spring Security for application security.
- JWT-based authentication.
- Role-based access for Users and Admins.
- Secure password-based authentication.
- Protected backend endpoints.

## 🎯 Project Objectives

- Provide a centralized complaint management platform.
- Improve communication between users and administrators.
- Make complaint tracking easier and more transparent.
- Implement secure authentication and authorization.
- Use AI to simplify lengthy complaint descriptions.

## 👨‍💻 Developer

**Nikhil Rakesh Pise**

GitHub: [Nikhilpise06](https://github.com/Nikhilpise06)

---

⭐ If you find this project useful, consider giving it a star!

**CivicConnect – Connecting People, Resolving Issues.**
