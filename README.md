# TerryG-InsureRightSystem

**Student:** Terry Iwuji  
**Course/Assignment:** CO1105 - Assignment (30%)  
**Submission Deadline:** 27th March 2026, 12:00 PM  

**InsureRightSystem** is a Java-based console application designed to manage insurance clients and their policies. This project demonstrates object-oriented programming principles, encapsulation, exception handling, and proper software design.

---

## 1. Submission Details

- **Format:** Submit all source code files (`.java`) in a single compressed (zipped) folder.  
- **Documentation:** The code is fully documented with comments to facilitate understanding and assessment.  
- **GitHub Repository:** [https://github.com/Martin4dbest/TerryG-InsureRightSystem](https://github.com/Martin4dbest/TerryG-InsureRightSystem)

---

## 2. Project Overview

The system allows an insurance company to:

1. Register clients with a unique Client ID, name, and monthly income.  
2. Manage policies for each client, including **Health, Motor, and Home insurance** types.  
3. Enforce a **40% coverage rule**, ensuring the total monthly premium does not exceed 40% of the client's income.  
4. Display detailed client summaries and all registered clients in a **tabular format**.

The project emphasizes **good coding practices** like encapsulation, exception handling, and interface implementation.

---

## 3. Features

- **Client Management:** Add, view, and track insurance clients.  
- **Policy Management:** Add and remove Health, Motor, and Home policies for clients.  
- **Coverage Enforcement:** Ensures total premiums do not exceed 40% of monthly income.  
- **Detailed Reports:** Print individual client summaries or all clients in a tabular format.  
- **Robust Error Handling:** Handles invalid inputs and exceptions gracefully.  

---

## 4. Technologies Used

- Java SE 8+  
- Console-based Java application  
- Object-Oriented Programming principles  

---

## 5. Project Structure
InsureRightSystem/
│
├── InsureRight.java # Main application and menu interface
├── Client.java # Client class with policy management
├── Policy.java # Base class for insurance policies
├── HealthPolicy.java # Health insurance policy class
├── MotorPolicy.java # Motor insurance policy class
├── HomePolicy.java # Home insurance policy class
├── Assessable.java # Interface for coverage enforcement
└── README.md # Project documentation



---

## 6. Installation & Running

1. **Clone the repository:**

git clone https://github.com/Martin4dbest/TerryG-InsureRightSystem.git
cd TerryG-InsureRightSystem

2. **Compile all Java files:**
javac *.java

3. **Run the application:**
java InsureRight


## 7. Usage
1. Register Client: Add new clients with a unique ID (CL-XXXX), name, and monthly income.
2. Add Policy: Select a client, choose a policy type (Health, Motor, Home), and input policy details.
3. Remove Policy: Remove a policy from a client by index.
4. Print Client Details: View a single client's summary in a table format.
5. Print All Clients: Display all registered clients with their policies in a tabular format.
6. Exit: Close the application safely.

## 8. Sample Output
Registered Clients:
1. CL-0012 - Alice Johnson
Select client by number: 1

Client: CL-0012 Alice Johnson | Income: £4000.00/month | Policies: 2/5
Within coverage limit - YES (Total premium: £362.00 / Limit: £1600.00)

PolicyID    Type       Provider        Coverage     MonthlyPremium
PL-0001     Health     Aviva           £50000.00   £250.00
PL-0034     Motor      Admiral         £30000.00   £112.00


## 9. Developer
Name: Terry Iwuji
GitHub: 
Project Type: CO1105-Assignment 