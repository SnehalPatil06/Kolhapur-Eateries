# 🍽️ Kolhapur Eateries — Food Distribution Service

> A full-stack **Android App & Web Application** for online food ordering and delivery, supporting dual roles (Consumer & Producer) with real-time order tracking via Google Maps and multiple payment options.

![Android](https://img.shields.io/badge/Platform-Android-green?style=flat-square&logo=android)
![Firebase](https://img.shields.io/badge/Database-Firebase-orange?style=flat-square&logo=firebase)
![Android Studio](https://img.shields.io/badge/Tool-Android%20Studio-blue?style=flat-square&logo=androidstudio)
![Google Maps](https://img.shields.io/badge/Maps-Google%20Maps%20API-red?style=flat-square&logo=googlemaps)
![License](https://img.shields.io/badge/License-MIT-yellow?style=flat-square)

---

## 🏛️ Institution

**K.E. Society's Rajarambapu Institute of Technology, Rajaramnagar**
Department of Computer Science & Information Technology Engineering
Project Mentor: **Prof. Varsha Lokare**

---

## 👥 Technical Team

| Sr. | Student Name | Roll No. | Department |
|-----|-------------|----------|------------|
| 1 | Sujit Kate | 1803059 | Computer Science |
| 2 | Radhika Nibandhe | 1803020 | Computer Science |
| 3 | Sanket Kale | 1804025 | CS & IT |
| 4 | Snehal Patil | 1954011 | CS & IT |

---

## 🌐 Live Demo

Open `kolhapur_eateries_demo.html` in any browser to try the interactive food ordering demo — no installation needed!

---

## 📌 Problem Statement

> *"An online food ordering system that sets up a food menu online where customers can easily place orders, track deliveries, rate food items, and make payments online or cash on delivery — with separate secure accounts for each user."*

Businesses must adapt to the digital world as more people prefer ordering food via apps. This project addresses the need for a local, village/college-level food distribution app that supports both consumers and producers.

---

## 🎯 Objectives

1. Implement a food service application (Android App & Web) to satisfy customers' food ordering needs
2. Manage details of item categories, food items, delivery addresses, orders, and shopping cart
3. Display attractive, appealing dishes on the restaurant dashboard
4. Improve communication between client and server and minimise ordering time
5. Achieve high performance and scalability of the application

---

## 🛠️ Tech Stack

| Component | Technology |
|-----------|-----------|
| Mobile App | Android Studio (Java) |
| Web Application | HTML, CSS, JavaScript |
| Backend Database | Firebase Realtime Database |
| Authentication | Firebase Authentication |
| Location & Maps | Google Maps API |
| Payment | UPI (Paytm, GPay, PhonePe), Card, COD |

---

## 📱 Key Features

### Consumer Side
- 🔐 User registration & login (Email/Password)
- 🏠 Home screen with top food categories (Pizza, Burger, Steak, etc.)
- 🔍 Search food items
- 🛒 Add to cart with quantity management
- 📍 Real-time location detection via Google Maps
- 💳 Multiple payment options (Amazon Pay, Paytm, Google Pay, PhonePay, COD)
- 📦 Order tracking and order history

### Producer Side
- 📋 Register as food producer/restaurant
- ➕ Add food items with name, price, and image upload
- 📊 View payment status per order (Payment Done / Delivered / Not Delivered Yet / Failed)
- 📬 Receive consumer delivery details (address, payment info)

---

## 🏗️ System Architecture

```
Consumer App                    Producer App
     |                               |
     ▼                               ▼
Firebase Authentication ←──────────────────
     |                               |
     ▼                               ▼
Firebase Realtime Database ─────────────────
     |
     ▼
Google Maps API (Location)
     |
     ▼
Payment Gateway (UPI / Card / COD)
```

---

## 📁 Project Structure

```
Kolhapur-Eateries/
│
├── kolhapur_eateries_demo.html    # Interactive web demo
├── android/
│   ├── MainActivity.java          # Main entry point
│   ├── LoginActivity.java         # Login & Registration
│   ├── HomeActivity.java          # Consumer home screen
│   ├── CartActivity.java          # Shopping cart
│   ├── PaymentActivity.java       # Payment methods
│   ├── ProducerActivity.java      # Producer dashboard
│   └── OrderStatusActivity.java   # Order tracking
├── README.md                      # Project documentation
└── screenshots/
    ├── login.png
    ├── register.png
    ├── home.png
    └── cart.png
```

---

## 🚀 Setup & Installation

### Android App
1. Clone the repository
```bash
git clone https://github.com/SnehalPatil06/Kolhapur-Eateries.git
```
2. Open in **Android Studio**
3. Connect your **Firebase project** (`google-services.json`)
4. Enable **Firebase Authentication** and **Realtime Database**
5. Add your **Google Maps API key** in `AndroidManifest.xml`
6. Run on emulator or physical Android device

### Web Demo
Simply open `kolhapur_eateries_demo.html` in any browser!

---

## 📊 Scope

- ✅ Colleges and hostel canteens
- ✅ Hotels and restaurants
- ✅ Hospital patients and staff
- ✅ Travellers on the go

## ⚠️ Limitations

- Internet connection required
- Producer must be active and online
- Product availability depends on producer

---

## 📅 Project Timeline

| Phase | Tasks | Duration |
|-------|-------|----------|
| Planning | Problem definition, literature survey | Week 1–2 |
| Design | Login, home screen, cart, payment UI | Week 3–5 |
| Development | Firebase integration, Maps, payment | Week 6–8 |
| Testing & Demo | Final testing, bug fixes | Week 9–10 |

---

## 📚 References

1. Dr. Mitali Gupta. *A Study on Impact of Online Food Delivery App on Restaurant Business — Special Reference to Zomato and Swiggy.*
2. *A Study of E-Payment System on Food Delivery Industry: A Case Study on Swiggy.* IJRTBT Journal.
3. *A Study on Online Food Delivery Service Market (Swiggy).* Indian Journals, Vol. 9, Issue 4.

---

## 📄 License

This project is licensed under the MIT License.
