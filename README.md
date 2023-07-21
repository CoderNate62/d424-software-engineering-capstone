D424 Software Engineering Capstone Project for WGU
Student: Nathaniel Allen
Student email: nall171@wgu.edu


Simple Food & Beverage Inventory Management – Web Application

Description:
This is a Spring Boot application demonstrating the use of a database to interact with a user for a store environment. The target customer for this sample application might be a small business owner who needs help with inventory management and the planning of ingredients ("parts") ordering for product sales. The database is that of a PostgreSQL database hosted on AWS RDS. The application uses the PostgreSQL to store and retrieve data for an inventory management system, offering a robust solution for managing complex data relationships. User Guide documentation will be issued in a seperate document. 

Features:
Manage an inventory of parts and products
Track sales data
Track inventory data
The issuance of reports using data collected
Complex relationships between data entities
PostgreSQL integration
AWS RDS hosting


Usage Instructions
This application will be hosted using AWS Elastic Beanstalk, which would allow for direct online acces. However, if running locally:
Run the Spring Boot application: mvn spring-boot:run
Navigate to http://localhost:5000 to interact with the application
Note: The current PostgresSQL database is hosted on AWS RDS, but if a local instance is desired: Ensure your PostgreSQL database is properly set up and accessible. Please refer to src/main/resources/application.properties to manage your database connection details.

Contribution Guidelines
Feel free to fork this project, create a feature branch, and submit a pull request.

Code Structure
src/main/java: Contains all the Java classes segregated into different packages based on their functionality (controller, model, repository, etc.)
src/main/resources: Contains all the application configurations, properties, and resources used by the application
src/test: Contains unit tests for the project.

Dependencies
Spring Boot
PostgreSQL JDBC Driver
Spring Data JPA
Hibernate
AWS SDK

License Information
This project is an unlicensed student project.

Contact Information
This project is maintained by Nathaniel (Nate) Allen. You can reach out to me at nall171@wgu.edu or nallen1@gmail.com for any questions or if you need any further information.

