# Orders Management System 🛒

## Overview
This is a Java-based enterprise application designed for processing client orders within a warehouse environment. The system handles complex operations for clients and products through a robust, automated backend, ensuring efficient inventory and order tracking.

## Key Technical Features
* [cite_start]**Layered Architecture**: The application is strictly designed using a 4-tier architecture pattern, separating logic into `presentation`, `businessLayer`, `dataAccessLayer`, and `model` packages. [cite: 1169, 1187]
* [cite_start]**Reflective DAO (Data Access Object)**: Implemented a generic Data Access class using **Java Reflection** to dynamically generate SQL queries at runtime. [cite: 1186, 1191, 1192] [cite_start]This allows the system to perform CRUD operations on any database table without manual query writing. [cite: 1191, 1192]
* [cite_start]**Dynamic Table Rendering**: Developed a reflective method to extract object properties and automatically populate the headers and rows of the graphical user interface tables. [cite: 1186]
* **Inventory Management Logic**: 
    * [cite_start]Implements real-time stock validation; if a requested quantity is unavailable, an "under-stock" message is triggered. [cite: 1184, 1185]
    * [cite_start]Automatically decrements product stock upon successful order finalization. [cite: 1184, 1185]
* [cite_start]**Immutable Logging**: Uses **Java Records** to create an immutable `Bill` class, generating a log for every finalized order that can be read but not modified. [cite: 1188, 1189, 1190]
* [cite_start]**Modern Java Techniques**: Utilizes **Lambda expressions** and **Streams** for efficient data and list processing. [cite: 1193]

## Tech Stack
* [cite_start]**Language**: Java [cite: 1163, 1175]
* [cite_start]**Database**: MySQL (Relational) [cite: 1168, 1184, 1195]
* [cite_start]**GUI**: Java Swing [cite: 1184, 1321]
* [cite_start]**Persistence**: JDBC [cite: 1197]
* **Build Tool**: Maven

## Database Setup
To run this project, you must first set up the relational database:
1. [cite_start]Open your MySQL environment (e.g., DataGrip or MySQL Workbench). [cite: 1210]
2. [cite_start]Import and run the `pt3dump.sql` file included in this repository to create the tables (`Client`, `Product`, `Order`, `Log`) and populate them with initial data. [cite: 1168, 1176, 1184, 1189]
