# College Admission Portal

Welcome to the College Admission Portal! This is a simple and easy-to-use desktop application designed to handle student registrations, course applications, and basic fee payments.

## ✨ Features
*   **Student Registration & Login:** Create an account with your academic details (CET scores, Board scores) and log in securely.
*   **Course Selection Dashboard:** Once logged in, you can see your current application status and apply for different engineering courses (Computer Science, Electronics, Mechanical, IT).
*   **Payment Gateway Interface:** Simply enter your mock payment details to finalize your application and mark it as "Paid".

## 🛠️ Technology Stack
*   **Java Swing:** The technology used to build the visual windows, buttons, and text fields you interact with.
*   **PostgreSQL:** The database system used to safely store user accounts and application records behind the scenes.
*   **JDBC (Java Database Connectivity):** The bridge that allows the visual application to talk to the database.

## 🚀 How to Run the Project

This project is designed so that anyone can run it easily. All you need is having **Java** and **PostgreSQL** installed on your computer.

### Step 1: Set up the Database

1. Open your PostgreSQL database management tool (like pgAdmin).
2. Create a new database and name it exactly **`college_admission`**.
3. Open the Query Tool for this new database, copy all the text inside the `schema.sql` file provided in this folder, and execute it to create the necessary tables.
4. *Optional:* If your PostgreSQL password is not `postgres`, open the `.env` file in this folder using Notepad and change `DB_PASSWORD=postgres` to match your actual password.

### Step 2: Start the Application

1. Double-click on the **`compile_and_run.bat`** file located in this folder.
2. The script will automatically compile the code and open the College Admission Portal window.
3. Start by clicking **Register** to create a new user account, then log in and try applying for a course! 