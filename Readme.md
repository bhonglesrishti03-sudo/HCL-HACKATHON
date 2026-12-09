# Smart Hospital Appointment Management System

This is a Java-based console application that helps manage doctors, patients and hospital appointments. The project focuses on using modern Java features to handle appointment booking, cancellations and basic hospital analytics.

I built this project to practise Core Java concepts and understand how different Java features can work together in a practical application.

## Features

### 1. Doctor Management
- Display the list of available doctors.
- Search doctors by specialization.
- Filter doctors with consultation fees above ₹600.
- Sort doctors based on consultation fees.

### 2. Patient Management
- Search patients using their Patient ID.
- Uses predefined patient records for testing.

### 3. Appointment Management
- Book appointments using Patient ID and Doctor ID.
- Automatically assign appointment IDs.
- Fetch consultation fees directly from doctor records.
- Search appointments using Appointment ID.
- Cancel existing appointments.
- View all appointments and today's appointments.
- Prevent duplicate bookings for the same doctor, date and time.
- Validate patient IDs, doctor IDs and appointment dates.

### 4. Hospital Analytics
- Calculate total appointments.
- Count booked and cancelled appointments.
- Calculate revenue from booked appointments.
- Find the doctor with the highest number of appointments.
- Display doctor-wise appointment statistics.
- Generate a complete hospital report.

### 5. Asynchronous Report Generation
- Uses `Callable` and `Future` to calculate appointment statistics.
- Uses `CompletableFuture` for asynchronous revenue calculation.
- Uses `thenApply()` and `thenAccept()` to process results.
- Uses `ExecutorService` for managing threads.

## Technologies and Java Concepts

- **Language:** Java
- **Version:** Java 22
- **Collections:** List, Map, ArrayList
- **Streams API:** filter, map, sorted, count, groupingBy
- **Functional Programming:** Lambda expressions, Predicate, Function, Consumer, Supplier
- **Modern Java:** Records, Sealed Interfaces, Pattern Matching, Switch Expressions, Text Blocks
- **Optional:** Handling potentially missing records
- **Date and Time API:** LocalDate and LocalTime
- **Multithreading:** Callable, Future, CompletableFuture, ExecutorService

## Project Structure

```text
SMART HOSPITAL APPOINTMENT MANAGEMENT SYSTEM/
│
├── HOSPITAL/
│   ├── Main.java
│   ├── Doctor.java
│   ├── Patient.java
│   ├── Appointment.java
│   ├── AppointmentStatus.java
│   ├── AppointmentCommand.java
│   ├── HospitalService.java
│   ├── HospitalAnalytics.java
│   └── AsyncReportService.java
│
├── out/                  (Generated after compilation)
│
└── README.md
```

## How to Run

### Prerequisites

- Java JDK 17 or above
- VS Code or any Java-supported IDE

### Step 1: Clone the Repository

```bash
git clone <https://github.com/bhonglesrishti03-sudo/HCL-HACKATHON.git>
```

### Step 2: Open the Project Folder

Open the downloaded project in VS Code or your preferred IDE.

### Step 3: Compile the Java Files

If you are using PowerShell from the project root directory:

```powershell
$files = (Get-ChildItem -Path .\HOSPITAL -Filter *.java).FullName
javac -d out $files
```

### Step 4: Run the Application

```bash
java -cp out hospital.Main
```

## Sample Data

The application comes with predefined records to make testing easier.

**Doctors**

| Doctor ID | Name | Specialization | Fee |
|---|---|---|---:|
| 101 | Dr. Amit | Cardiologist | ₹800 |
| 102 | Dr. Priya | Dermatologist | ₹600 |
| 103 | Dr. Rahul | Neurologist | ₹1000 |
| 104 | Dr. Neha | Dentist | ₹500 |
| 105 | Dr. Karan | Orthopedic | ₹700 |

**Patients**

Five sample patient records are included in the application.

## Important Note

This is a console-based application. The doctor and patient records are predefined, while appointments are stored in memory using an `ArrayList`.

Appointments are not saved permanently, so they will be reset when the application is restarted.

## What I Learned

While building this project, I got practical experience with Java Records, Streams, lambda expressions, Optional, sealed interfaces and the modern Date-Time API.

## Tested Response
PS C:\Users\HP\Desktop\SMART HOSPITAL APPOINMENT MANAGEMENT SYSTEM> java -cp out hospital.Main

==========================================
  SMART HOSPITAL APPOINTMENT MANAGEMENT
==========================================


------------ MAIN MENU ------------
1.  Display All Doctors
2.  Search Doctor by Specialization
3.  Search Patient by ID
4.  Book Appointment
5.  Display All Appointments
6.  Cancel Appointment
7.  Display Today's Appointments
8.  View Appointment Statistics
9.  View Total Revenue
10. Doctor-wise Appointment Report
11. Generate Asynchronous Report
12. Filter Doctors (Fee > 600)
13. Sort Doctors by Fee
14. Search Appointment by ID
15. Generate Complete Hospital Report
0.  Exit
----------------------------------

Enter your choice: 1

========== DOCTOR LIST ==========
ID: 101 | Dr. Amit     | Cardiologist    | Fee: Rs.800.00
ID: 102 | Dr. Priya    | Dermatologist   | Fee: Rs.600.00
ID: 103 | Dr. Rahul    | Neurologist     | Fee: Rs.1000.00
ID: 104 | Dr. Neha     | Dentist         | Fee: Rs.500.00
ID: 105 | Dr. Karan    | Orthopedic      | Fee: Rs.700.00

------------ MAIN MENU ------------
1.  Display All Doctors
2.  Search Doctor by Specialization
3.  Search Patient by ID
4.  Book Appointment
5.  Display All Appointments
6.  Cancel Appointment
7.  Display Today's Appointments
8.  View Appointment Statistics
9.  View Total Revenue
10. Doctor-wise Appointment Report
11. Generate Asynchronous Report
12. Filter Doctors (Fee > 600)
13. Sort Doctors by Fee
14. Search Appointment by ID
15. Generate Complete Hospital Report
0.  Exit
----------------------------------

Enter your choice: 3
Enter Patient ID: 201
ID: 201 | Name: Rahul        | Age: 25 | Phone: 9876543210

------------ MAIN MENU ------------
1.  Display All Doctors
2.  Search Doctor by Specialization
3.  Search Patient by ID
4.  Book Appointment
5.  Display All Appointments
6.  Cancel Appointment
7.  Display Today's Appointments
8.  View Appointment Statistics
9.  View Total Revenue
10. Doctor-wise Appointment Report
11. Generate Asynchronous Report
12. Filter Doctors (Fee > 600)
13. Sort Doctors by Fee
14. Search Appointment by ID
15. Generate Complete Hospital Report
0.  Exit
----------------------------------

Enter your choice: 4
Enter Patient ID: 201
Enter Doctor ID: 101
Enter date (yyyy-MM-dd): 2026-12-12
Enter time (HH:mm): 10:30

========== CONFIRMATION ==========
Appointment ID : 5001
Patient         : Rahul (ID: 201)
Doctor          : Dr. Amit (ID: 101)
Date            : 12-12-2026
Time            : 10:30 am
Consultation Fee: Rs.800.00
Status          : BOOKED

Appointment booked successfully!

------------ MAIN MENU ------------
1.  Display All Doctors
2.  Search Doctor by Specialization
3.  Search Patient by ID
4.  Book Appointment
5.  Display All Appointments
6.  Cancel Appointment
7.  Display Today's Appointments
8.  View Appointment Statistics
9.  View Total Revenue
10. Doctor-wise Appointment Report
11. Generate Asynchronous Report
12. Filter Doctors (Fee > 600)
13. Sort Doctors by Fee
14. Search Appointment by ID
15. Generate Complete Hospital Report
0.  Exit
----------------------------------

Enter your choice: 8

===== APPOINTMENT STATISTICS =====

Total Appointments: 1
Booked Appointments: 1
Cancelled Appointments: 0
Busiest Doctor: Dr. Amit

------------ MAIN MENU ------------
1.  Display All Doctors
2.  Search Doctor by Specialization
3.  Search Patient by ID
4.  Book Appointment
5.  Display All Appointments
6.  Cancel Appointment
7.  Display Today's Appointments
8.  View Appointment Statistics
9.  View Total Revenue
10. Doctor-wise Appointment Report
11. Generate Asynchronous Report
12. Filter Doctors (Fee > 600)
13. Sort Doctors by Fee
14. Search Appointment by ID
15. Generate Complete Hospital Report
0.  Exit
----------------------------------

Enter your choice: 9
Total Revenue: Rs.800.00

------------ MAIN MENU ------------
1.  Display All Doctors
2.  Search Doctor by Specialization
3.  Search Patient by ID
4.  Book Appointment
5.  Display All Appointments
6.  Cancel Appointment
7.  Display Today's Appointments
8.  View Appointment Statistics
9.  View Total Revenue
10. Doctor-wise Appointment Report
11. Generate Asynchronous Report
12. Filter Doctors (Fee > 600)
13. Sort Doctors by Fee
14. Search Appointment by ID
15. Generate Complete Hospital Report
0.  Exit
----------------------------------

Enter your choice: 10

===== DOCTOR-WISE APPOINTMENTS =====
Dr. Amit : 1

------------ MAIN MENU ------------
1.  Display All Doctors
2.  Search Doctor by Specialization
3.  Search Patient by ID
4.  Book Appointment
5.  Display All Appointments
6.  Cancel Appointment
7.  Display Today's Appointments
8.  View Appointment Statistics
9.  View Total Revenue
10. Doctor-wise Appointment Report
11. Generate Asynchronous Report
12. Filter Doctors (Fee > 600)
13. Sort Doctors by Fee
14. Search Appointment by ID
15. Generate Complete Hospital Report
0.  Exit
----------------------------------

Enter your choice: 11

========== ASYNC HOSPITAL REPORT ==========
Total Appointments     : 1
Booked Appointments    : 1
Cancelled Appointments : 0
Total Revenue: Rs.800.00

Doctor Wise Appointments:
Dr. Amit : 1
Busiest Doctor: Dr. Amit

Async report generated successfully!

------------ MAIN MENU ------------
1.  Display All Doctors
2.  Search Doctor by Specialization
3.  Search Patient by ID
4.  Book Appointment
5.  Display All Appointments
6.  Cancel Appointment
7.  Display Today's Appointments
8.  View Appointment Statistics
9.  View Total Revenue
10. Doctor-wise Appointment Report
11. Generate Asynchronous Report
12. Filter Doctors (Fee > 600)
13. Sort Doctors by Fee
14. Search Appointment by ID
15. Generate Complete Hospital Report
0.  Exit
----------------------------------

Enter your choice: 0

Thank you for using Smart Hospital Management System!


I also worked with asynchronous programming using `Callable`, `Future` and `CompletableFuture`, which helped me understand how multiple tasks can be executed concurrently.

---

**Developed as a Core Java project.**
