# ⚡ EV Charging Station Management System

A **Java-based EV Charging Station Management System** designed to efficiently manage electric vehicle registration, charging slot booking, waiting queues, payments, charging history, and nearest charging station recommendations.

This project demonstrates the practical application of **Java, Object-Oriented Programming, Data Structures, and Algorithms** to solve real-world EV charging station management problems.

---

## 📌 Project Overview

As the number of Electric Vehicles (EVs) increases, charging stations may face problems such as limited charging slots, long waiting queues, and difficulty finding alternative charging stations.

The **EV Charging Station Management System** provides a simple solution by managing charging slots, maintaining a FIFO waiting queue, tracking charging sessions, processing payments, and finding the nearest available charging station.

The system is designed to make the charging process **faster, organized, and user-friendly**.

---

## 🎯 Objectives

* Register and manage electric vehicles.
* Manage charging stations and available slots.
* Allow users to book charging slots.
* Manage waiting vehicles using a Queue.
* Reduce unnecessary waiting time.
* Suggest an alternative nearby charging station when waiting time is high.
* Manage charging and payment records.
* Maintain charging history.
* Find the nearest charging station using Graph and Dijkstra's Algorithm.

---

## 🚗 Main Features

### 1. Vehicle Registration

Users can register their EV with details such as:

* Owner Name
* Mobile Number
* Vehicle Number
* Vehicle Type
* Vehicle Brand
* Vehicle Model
* Battery Capacity

---

### 2. Charging Station Management

The system manages charging stations and their available slots.

It provides information such as:

* Station Name
* Total Charging Slots
* Available Slots
* Occupied Slots
* Charging Status

---

### 3. Charging Slot Booking

Users can select a registered vehicle and book an available charging slot.

If a slot is available:

```text
Slot Available
      ↓
Slot Assigned
      ↓
Charging Starts
```

If all slots are occupied:

```text
No Slot Available
      ↓
Vehicle Added to Queue
```

---

### 4. Queue Management

A **FIFO Queue** is used to manage vehicles waiting for charging.

Example:

```text
Front
  ↓
Car 1 → Car 2 → Car 3
                  ↑
                 Rear
```

When a charging slot becomes available, the vehicle at the front of the queue gets the slot first.

This ensures fair charging slot allocation.

---

### 5. Waiting Time Management

The system provides an estimated waiting time for vehicles in the queue.

If the waiting time becomes too high, the system can suggest an alternative nearby charging station with available slots.

This helps users avoid unnecessary waiting.

---

### 6. Find Nearest Charging Station

The charging stations are represented using a **Graph**.

Example:

```text
       Station A
       /       \
    3 km       5 km
     /           \
Station B ----- Station C
          2 km
```

**Dijkstra's Algorithm** is used to determine the shortest path and recommend a nearby charging station.

The system can display:

* Nearest Charging Station
* Shortest Distance
* Shortest Path
* Available Slots

---

### 7. Charging Process

After a slot is assigned, the vehicle enters the charging process.

The system can track:

* Charging Status
* Charging Progress
* Charging Duration
* Units Consumed

After charging is completed, the slot becomes available for the next vehicle.

---

### 8. Payment

After charging, the user can complete the payment.

Payment information includes:

* Vehicle Number
* Units Consumed
* Cost per Unit
* Total Amount
* Payment Status

A payment confirmation/receipt can be generated after successful payment.

---

### 9. Charging History

The system maintains previous charging sessions.

History includes:

* Vehicle Number
* Station Name
* Date
* Time
* Units Consumed
* Amount Paid

Users can use the history to track their previous charging sessions.

---

## 🧠 Data Structures & Algorithms Used

| Concept                  | Usage                                                |
| ------------------------ | ---------------------------------------------------- |
| **ArrayList**            | Managing vehicle and station collections             |
| **Queue**                | Managing waiting vehicles using FIFO                 |
| **Graph**                | Representing connections between charging stations   |
| **Dijkstra's Algorithm** | Finding the shortest path / nearest charging station |

---

## 🔄 System Workflow

```text
Vehicle Registration
        ↓
Select Charging Station
        ↓
Check Slot Availability
        ↓
   ┌────┴────┐
   ↓         ↓
Available   Full
   ↓         ↓
Booking    Queue
   ↓         ↓
Charging   Wait
   ↓         ↓
Payment   Slot Available
   ↓         ↓
History ← Charging
   ↓
Complete
```

If the estimated queue waiting time is too high:

```text
Waiting Queue
      ↓
Check Waiting Time
      ↓
Waiting Time > Limit?
      ↓
Find Nearby Stations
      ↓
Graph + Dijkstra Algorithm
      ↓
Suggest Nearest Available Station
```

---

## 🛠️ Technologies Used

* **Java**
* **Data Structures & Algorithms**
* **Object-Oriented Programming**
* **MySQL** *(if database integration is enabled in the implementation)*
* **HTML / CSS / JavaScript** *(if the web interface is enabled in the implementation)*
* **Visual Studio Code**

---

## 📂 Core Project Components

```text
EV-Charging-Station/
│
├── Vehicle Registration
├── Charging Station Management
├── Slot Booking
├── Queue Management
├── Charging Process
├── Payment
├── Charging History
└── Nearest Charging Station
```

---

## 🌟 Key Advantages

* Reduces charging station congestion.
* Provides fair queue management.
* Helps users avoid long waiting times.
* Suggests alternative charging stations.
* Efficiently manages charging slots.
* Demonstrates real-world usage of DSA.
* Provides organized charging and payment records.

---

## 🔮 Future Enhancements

* Real-time GPS-based nearest station detection.
* Live charger availability.
* Online payment gateway integration.
* Mobile application.
* User authentication and profiles.
* Push/SMS/WhatsApp notifications.
* AI-based charging demand prediction.
* Dynamic pricing based on demand.
* Real-time station monitoring.

---

## 👨‍💻 Project Purpose

This project was developed to demonstrate how **Java and Data Structures & Algorithms** can be applied to solve a real-world problem in the **Electric Vehicle charging ecosystem**.

The combination of **Queue for waiting management** and **Graph + Dijkstra's Algorithm for nearest station detection** forms the core DSA component of the project.
