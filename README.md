# Online Reservation System

## 📌 Project Overview

The **Online Reservation System** is a Java-based console application that allows users to **book train tickets, cancel reservations, and manage booking details** efficiently.

This project was developed as part of the **Oasis Infobyte Internship Task**. The system simulates a real-world reservation process using simple Java programming concepts and data structures.

---

## 🚀 Features

### 1. Login Module

* Users must enter a valid **Login ID** and **Password** to access the system.
* Multiple users are supported.

Example Login Credentials:

| Login ID | Password |
| -------- | -------- |
| admin    | 1234     |
| nandhini | 2026     |
| user1    | 1111     |

---

### 2. Reservation Module

Users can reserve tickets by entering the following details:

* Passenger Name
* Train Number
* Train Name
* Class Type
* Date of Journey
* From Location
* Destination

After successful booking, the system generates a **unique PNR number**.

---

### 3. Cancellation Module

* Users can cancel their tickets by entering the **PNR number**.
* The system displays reservation details before confirming cancellation.

---

## 🛠 Technologies Used

* **Java**
* **Java Collections (HashMap)**
* **Console-based application**

---

## 📂 Project Structure

Online-Reservation-System
│
├── OnlineReservationSystem.java
└── README.md

---

## ▶️ How to Run the Project

1. Download or clone the repository.

2. Compile the Java file:

```bash
javac OnlineReservationSystem.java
```

3. Run the program:

```bash
java OnlineReservationSystem
```

4. Enter valid login credentials and start using the reservation system.

---

## 📸 Sample Output

Example Flow:

Login → Main Menu → Reservation / Cancellation → Exit

---

## 🔮 Future Improvements

* Database integration using **MySQL**
* GUI implementation using **Java Swing**
* User registration system
* Online payment integration

---

## 👩‍💻 Author

**Nandhini Patel**

Internship Project – Online Reservation System
