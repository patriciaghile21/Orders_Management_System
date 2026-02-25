# Orders Management System 🛒

## Overview
This is a Java-based enterprise application designed for processing client orders within a warehouse environment. The system handles complex operations for clients and products through a robust, automated backend, ensuring efficient inventory and order tracking.

## Key Technical Features
* **Layered Architecture**: The application is strictly designed using a 4-tier architecture pattern, separating logic into `presentation`, `businessLayer`, `dataAccessLayer`, and `model` packages.
* **Reflective DAO (Data Access Object)**: Implemented a generic Data Access class using **Java Reflection** to dynamically generate SQL queries at runtime. This allows the system to perform CRUD operations on any database table without manual query writing.
* **Dynamic Table Rendering**: Developed a reflective method to extract object properties and automatically populate the headers and rows of the graphical user interface tables.
* **Inventory Management Logic**: 
    * Implements real-time stock validation; if a requested quantity is unavailable, an "under-stock" message is triggered.
    * Automatically decrements product stock upon successful order finalization.
* **Immutable Logging**: Uses **Java Records** to create an immutable `Bill` class, generating a log for every finalized order that can be read but not modified.
* **Modern Java Techniques**: Utilizes **Lambda expressions** and **Streams** for efficient data and list processing.

## Tech Stack
* **Language**: Java
* **Database**: MySQL (Relational)
* **GUI**: Java Swing
* **Persistence**: JDBC
* **Build Tool**: Maven

## Database Setup
To run this project, you must first set up the relational database:
1. Open your MySQL environment (e.g., DataGrip or MySQL Workbench).
2. Import and run the `pt3dump.sql` file included in this repository to create the tables (`Client`, `Product`, `Order`, `Log`) and populate them with initial data.
