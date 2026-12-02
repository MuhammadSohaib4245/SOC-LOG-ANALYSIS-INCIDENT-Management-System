SOC Log Analysis & Incident Management System

A Java-based Security Operations Center (SOC) application designed to manage security logs, identify suspicious activities, generate alerts, track incidents, and maintain investigation records.

Project Overview

The SOC Log Analysis & Incident Management System provides a centralized desktop interface for basic security monitoring and incident management.

It uses Java Swing for the graphical user interface and MySQL for database management. Its detection engine applies predefined keyword-based rules to security logs and generates alerts for further investigation.

Features

- User Authentication: Login and user management.
- Dashboard: Overview of security logs, alerts, and incidents.
- Security Log Management: Add, view, update, and delete security logs.
- Log Analysis: Analyze logs using predefined detection rules.
- Alert Management: Generate, view, and manage security alerts.
- Incident Management: Create, update, track, and delete incidents.
- Investigation Notes: Record investigation activities and findings.
- Reports: Display security statistics and alert severity summaries.
- Database Integration: Store and retrieve information using MySQL and JDBC.

Technologies Used

Technology| Purpose
Java 27| Core programming language
Java Swing| Graphical user interface
MySQL| Database management
JDBC| Database connectivity
Maven| Dependency management
jBCrypt| Password hashing
IntelliJ IDEA| Development environment

Project Architecture

The project follows an object-oriented, layered structure:

- Model: Represents application data.
- DAO: Handles database operations.
- Service: Contains authentication and log-analysis logic.
- GUI: Provides application screens.
- Config: Manages database connectivity.

Detection Rules

The current detection engine uses predefined keyword-based rules to identify indicators such as:

- Failed login activity
- Possible malware activity
- Unauthorized access indicators
- Firewall blocked events

Note: These rules are educational, keyword-based indicators. Generated alerts require human investigation and do not independently prove that a security incident occurred.

Database Structure

The application uses five main MySQL tables:

1. "users"
2. "security_logs"
3. "alerts"
4. "incidents"
5. "investigation_notes"

Requirements

- Java Development Kit (JDK) 27
- MySQL Server
- IntelliJ IDEA or another Java IDE
- Maven

Setup Instructions

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Create a MySQL database named "soc_log_system".
4. Create the required database tables and relationships.
5. Configure your local database credentials in "DBConnection.java".
6. Reload Maven dependencies.
7. Run "com.soc.Main".

Security note: Never commit real database passwords or other credentials to a public repository. Use private local configuration for your own environment.

Future Improvements

- Advanced rule-based detection
- CSV log import
- Interactive dashboards
- Improved GUI navigation
- Exportable security reports
- Role-based access control enhancements

Author

Muhammad Sohaib

BS Cyber Security
University of Engineering and Technology (UET), Lahore

Project Purpose

Developed as an academic cybersecurity project to demonstrate Java OOP, database connectivity, security log analysis, alert generation, and incident management concepts.
