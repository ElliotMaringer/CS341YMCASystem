# YMCA Registration System

This project is a Java-based desktop application developed as part of the CS341 Software Engineering course. It simulates a YMCA registration system, allowing users to create accounts, register for programs, and manage family members. The graphical user interface was created using WindowBuilder, and a MySQL database serves as the backend for managing users, programs, and registration data.

## Project Overview

The system replicates key functionalities of the real YMCA registration platform, including:

- Account creation for individual users
- Support for family accounts with dependent member management
- Viewing and registering for available YMCA programs
- Displaying program information (schedule, description, age requirements, etc.)
- Integration with a relational MySQL database for persistent data storage

## Features

- Login and account creation with user role differentiation (e.g., user vs. staff)
- Register or drop programs for self or family members
- View registered programs with filtering options
- Admin capabilities: add/edit/delete programs
- Input validation and dynamic GUI updates based on database changes

## Technologies Used

- Java (Swing, WindowBuilder for GUI)
- MySQL for backend data storage
- JDBC for database connectivity
- SQL for querying and data manipulation
