# Intern Details

**Intern Name:** HEMAPRIYA S

**Intern ID:** CIS719

**Number of Weeks:** 4 Weeks

**Title of the Project:** Inventory Control System

---

# 📦 Inventory Control System

A desktop-based **Inventory Control System** developed using Java Swing and MySQL. This application helps businesses efficiently manage products, suppliers, purchases, sales, and inventory reports through a user-friendly graphical interface.

## 📌 Project Overview

The Inventory Control System is designed to simplify inventory management by providing a centralized platform to manage stock-related activities. It allows users to maintain product records, manage supplier information, track purchases and sales, and monitor business performance through reports and analytics.

## ✨ Features

- **Login Page** – User-friendly login interface.
- **Dashboard** – Displays total products, suppliers, purchases, and sales revenue.
- **Product Management** – Add, update, delete, search, and view product details.
- **Supplier Management** – Manage supplier names, contact details, email addresses, and locations.
- **Purchase Management** – Record and manage product purchases.
- **Sales Management** – Record sales transactions and calculate total amounts.
- **Reports & Analytics** – View product, supplier, purchase, and sales reports.
- **Search and Refresh** – Easily search records and refresh displayed information.
- **MySQL Database Integration** – Store and retrieve application data.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| Java Swing | Graphical User Interface (GUI) |
| MySQL | Database management |
| JDBC | Database connectivity |
| VS Code | Development environment |

## 📸 Screenshots

### 1. Login Page
![Login Page](screenshots/loginpage.png)

### 2. Dashboard
![Dashboard](screenshots/dashboard.png)

### 3. Products Management
![Products](screenshots/products.png)

### 4. Suppliers Management
![Suppliers](screenshots/supplier.png)

### 5. Purchases Management
![Purchases](screenshots/purchase.png)

### 6. Sales Management
![Sales](screenshots/sales.png)

### 7. Reports & Analytics
![Reports](screenshots/report.png)

## 📂 Project Structure

```text
InventoryControlSystem/
│
├── src/
│   ├── dao/
│   ├── database/
│   ├── model/
│   └── view/
│
├── lib/
│
├── screenshots/
│   ├── loginpage.png
│   ├── dashboard.png
│   ├── products.png
│   ├── supplier.png
│   ├── purchase.png
│   ├── sales.png
│   └── report.png
│
├── README.md
└── .gitignore
```

## ⚙️ Installation and Setup

Follow these steps to run the project on your computer.

### Prerequisites

- Java JDK installed.
- MySQL Server installed.
- MySQL JDBC Connector.
- Visual Studio Code or another Java IDE.

### Step 1: Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### Step 2: Open the Project

Open the downloaded `InventoryControlSystem` folder in Visual Studio Code.

### Step 3: Configure MySQL

1. Start your MySQL server.
2. Create the required database.
3. Create the necessary tables.
4. Configure your database connection details in `DBConnection.java`.

**Note:** The database name, table definitions, username, and password should match your actual project configuration.

### Step 4: Configure JDBC

Make sure the MySQL JDBC Connector is available in the project's classpath.

### Step 5: Run the Application

Run `Main.java` to launch the Inventory Control System.

## 🗄️ Database

The application uses MySQL to store and manage inventory-related information.

The database manages the following entities:

- Products
- Suppliers
- Purchases
- Sales
- Users (if configured in the project)

## 🎯 Project Objectives

- Simplify inventory management.
- Reduce manual record-keeping.
- Improve accuracy in purchase and sales tracking.
- Maintain organized product and supplier information.
- Generate useful business reports.
- Provide an easy-to-use graphical interface.

## 🚀 Future Enhancements

- PDF report generation.
- Low-stock notifications.
- Advanced sales analytics.
- User authentication and role management.
- Data visualization using charts.
- Inventory export to Excel.

## 👩‍💻 Author

**Student Name:** Hemapriya S

**Project Name:** Inventory Control System

**Developed Using:** Java Swing and MySQL


**Thank you for visiting my project!**
