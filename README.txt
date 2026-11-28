Title: Appointment Scheduler

Purpose: Scheduling application that can add, update, and delete appointments
and customer data. Displays data in table format.

Author: Mohammed Islam
Contact information: misla73@wgu.edu
application version: V1.0
Date: March 6, 2024

IDE: Apache NetBeans IDE 20
JDK: Java SE 21.0.2
JavaFX: javafx-sdk-21.0.2

Directions: Launch the application, and a login window should appear. Log in with username: test and password: test, or any other user info from the database.
The Appointments window should display. Appointments can be viewed on a table in the "Appointments window" and can also be filtered by the current month
or week using the radio buttons at the top. 

Click on add on the top right, and the "Add Appointments" window should display. Fill out the form and click "Add"
If all fields are filled out, then it should return you to the appointment window and show a new appointment on the table and database. 
Appointments can only be made during office hours between 8:00 am and 10:00 pm Eastern time. Appointments cannot be made in the past. 
For your convenience, the application will display the office hours in your time zone in the 
top right corner to help you make appointments. 

Appointments can be updated using the "update" button after selecting an appointment from the table. 
The "Update Appointment" window should appear upon clicking, and clicking "Update" again will return you to the "Appointments window. Any changes 
to an appointment should show in the table and database.

To delete an appointment, you select an appointment from the table and click "delete," which will remove the appointment from the table and database

Clicking on customers should display the "customers" window with a list of customers on a table. Similar to appointments, we can add, update, and delete
customers and display the appropriate window. All text fields must be filled out to add a customer, and no field can be made blank when updating.
A customer must be selected to delete a customer from the table. We can click on the "Appointments" button to return to the appointments window.

Clicking on the "report" shows the "reports window", displaying a table for the number of appointments by type and month, appointments per contact,
and customers per division.

Additional report: Using the division data of each customer, we can't count the number of divisions appearing per customer.

MySQL Connector driver version: mqsql-connector-java-8.0.25


