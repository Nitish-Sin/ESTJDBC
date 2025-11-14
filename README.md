JDBC Assessment – Java + Oracle DB Project

This project is a Java console-based application that performs multiple database operations using JDBC (Java Database Connectivity) with an Oracle database.
It includes three major modules:

Employee Data Fetching

Product CRUD Operations

Student Management System

📌 Technologies Used

Java (JDK 17+)

Oracle Database (XE/Enterprise)

JDBC Driver (ojdbc8.jar or above)

Console-based Java Application

📂 Project Structure
src/
 └── ass/
      └── assess.java

🚀 Features
1. Employee Module

Fetch all employee details from the employeez table

Displays: EmpID, Name, Salary

2. Product CRUD Module

➕ Add Product

📄 View Products

✏️ Update Product (Price & Quantity)

🗑️ Delete Product

Works on Product table with columns:
ProductID, ProductName, Price, Quantity

3. Student Management Module

➕ Add Student

📄 View All Students

✏️ Update Marks

🗑️ Delete Student

Works on Student table with columns:
StudentID, Name, Department, Marks

🔧 How to Run the Project
1. Clone the repository
git clone https://github.com/your-username/your-repo-name.git
cd your-repo-name

2. Add Oracle JDBC Driver

Download ojdbc8.jar and add it to your project classpath.

3. Update Database Credentials

Inside assess.java, modify:

String url = "jdbc:oracle:thin:@localhost:1521:xe";
String user = "your_username";
String password = "your_password";

4. Ensure Required Tables Exist

Run the following SQL:

CREATE TABLE employeez (
    EmpID NUMBER PRIMARY KEY,
    Name VARCHAR2(50),
    Salary NUMBER
);

CREATE TABLE Product (
    ProductID NUMBER PRIMARY KEY,
    ProductName VARCHAR2(50),
    Price NUMBER,
    Quantity NUMBER
);

CREATE TABLE Student (
    StudentID NUMBER PRIMARY KEY,
    Name VARCHAR2(50),
    Department VARCHAR2(50),
    Marks NUMBER
);

5. Compile & Run
javac assess.java
java ass.assess

📸 Application Menu
MAIN MENU
1. Fetch Employee Data
2. Product CRUD Operations
3. Student Management
4. Exit
