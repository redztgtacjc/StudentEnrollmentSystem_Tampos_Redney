# Student Enrollment System

This application is a desktop management system built using Java Swing for the graphical interface and MySQL for the database backend. It allows educational administrators to manage student profiles, configure course offerings, and process student enrollments.

---

## System Description

The system acts as a digital portal for school operators to handle core academic data operations. It is split into three functional modules:

* **Student Management (`StudentManagerUI.java`):** Allows administrative users to create, view, update, and delete individual student records (such as names, contact details, and identification keys).
* **Course Management (`CourseManagerUI.java`):** Manages the school's subject curriculum, allowing operators to add new course entries, edit existing credit workloads, or remove inactive options.
* **Enrollment Processing (`EnrollmentManagerUI.java`):** Connects students with courses directly. It processes academic registrations and records active enrollments within the relational database framework.

---

## Database Schema and Relationships

The database structure consists of three normalized tables to maintain clean relationships and prevent orphaned entries.

* **Student Table:** Stores foundational personal data (`student_id`, `first_name`, `last_name`, `email`, `phone_number`).
* **Course Table:** Stores structural subject metrics (`course_id`, `course_code`, `course_name`, `credits`).
* **Enrollment Table:** Acts as the bridging junction tracking real-time registration entries (`enrollment_id`, `student_id`, `course_id`, `enrollment_date`).

### Relationships
* **One Student to Many Enrollments:** A single student profile can register for multiple separate courses across an academic term.
* **One Course to Many Enrollments:** A single course offering can be selected by an unlimited number of registered students.

Foreign key constraints use `ON DELETE CASCADE` rules. If a student profile or course entry is permanently deleted from the database, all matching enrollment links are automatically scrubbed out to keep data clean.

---

## How to Run the Program

### Prerequisites
* Java Development Kit (JDK) installed on your local operating system.
* Apache NetBeans IDE.
* A local MySQL Server instance active and running.

### Step 1: Initialize the Database
1. Open your MySQL client interface (such as MySQL Workbench).
2. Create a new database schema named `enrollment_db`.
3. Open a blank query window, paste your core relational table initialization script, and execute it to compile the structural database tables.

### Step 2: Configure the Project Credentials
1. Launch Apache NetBeans.
2. Go to File > Open Project, navigate to your cloned repository folder, and open it.
3. Open the **`DBConnection.java`** source file.
4. Locate the connection properties block and modify the password string constant to match your local MySQL installation configuration password:
   ```java
   private static final String PASSWORD = "your_mysql_password";
