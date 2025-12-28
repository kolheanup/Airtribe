# Student & Course Management System

## 📖 Overview
The **Student & Course Management System** is a simple Java-based application designed to manage students, courses, and enrollments. It demonstrates core object-oriented programming concepts such as **inheritance**, **encapsulation**, **static members**, and **collections** (`ArrayList`).

This project is ideal for learning how to structure a small-scale management system with clean separation of concerns using **entities**, **services**, and a **main menu-driven interface**.

---

## ✨ Features
### 👩‍🎓 Student Management
- Add new students (active by default).
- View all students.
- Soft delete students (mark inactive instead of removing).
- Auto-generated unique student IDs using `IdGenerator`.

### 📚 Course Management
- Add new courses.
- View all courses.
- Activate/Deactivate courses.
- Soft delete courses (mark inactive).
- Auto-generated unique course IDs using `IdGenerator`.

### 📝 Enrollment Management
- Enroll a student in a course.
- View all enrollments for a student.
- Mark enrollment as **Completed** or **Cancelled**.
- Track enrollment date automatically.
- Auto-generated unique enrollment IDs using `IdGenerator`.

---

## 🛠️ Technologies Used
- **Java** (Core OOP concepts)
- **ArrayList** for dynamic collections
- **Enums** for enrollment status (`ACTIVE`, `COMPLETED`, `CANCELLED`)
- **Static utility class** (`IdGenerator`) for unique ID generation

---

## 📂 Project Structure

![Project Structure](Proj_structure.jpg)
