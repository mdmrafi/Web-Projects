# Course Management System

This is a dynamic web application built with Java Servlets and JSP, backed by a MySQL database. It's designed to manage interactions for three distinct user roles: Admins, Teachers, and Students.

## Key Features

* **Secure Authentication:** Full login and registration system.
* **Admin Approval Workflow:** New user registrations must be approved by an admin before they can log in.
* **Role-Based Dashboards:** Each user role has a unique dashboard with specific functionalities.
* **Admin Panel:**
    * View and approve pending user registrations.
    * Create new courses.
    * Assign teachers to courses.
* **Student Panel:**
    * View a list of enrolled courses.
    * View a list of available courses to enroll in.
    * Enroll in and drop courses.
* **Teacher Panel:**
    * View a list of assigned courses.
    * Select a course to view the full student roster.

## Technologies Used

* **Backend:** Java Servlets
* **Frontend:** JSP, HTML, CSS, JavaScript
* **Database:** MySQL
* **Server:** Apache Tomcat

## Setup and Installation

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/mdmrafi/Web-Projects.git](https://github.com/mdmrafi/Web-Projects.git)
    ```
2.  **Database Setup:**
    * Create a MySQL database named `Course_Registration_DB`.
    * Run the SQL scripts to create the `users`, `courses`, and `registrations` tables.
3.  **Configuration:**
    * Open the project in an IDE like Eclipse.
    * Update the database password in `src/main/java/com/cms/util/DatabaseUtil.java`.
4.  **Deployment:**
    * Deploy the project on an Apache Tomcat server.
    * Access the application through `http://localhost:8080/CourseManager/`.
