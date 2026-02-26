# 🚀 SocialApp (Console-Based Java Application)

A simple console-based social network system built using Java.

This project was developed to practice Object-Oriented Programming (OOP), clean project structure, and separation of responsibilities using packages.

---

## 📌 Features

- Create accounts (maximum of 10 users)
- Automatic random ID generation
- Email validation using Regex
- List all registered users
- Remove accounts by ID
- Follow other users
- Unfollow users
- View follower count

---

## 🧱 Project Structure


SocialApp
│

├── main
│   ── Main.java

│

├── model │ ── User.java

│

├── service │ ── idSearch.java

│

├── util │ ── EmailValidator.java


---

## 📂 Package Responsibilities

### main
- Application entry point
- Handles console interaction
- Controls program flow

### model
- Contains the User class
- Includes a static inner class Conta
- Stores user data (name, email, id, followers)

### service
- Contains business logic
- idSearch handles searching users by ID

### util
- Utility classes
- EmailValidator validates Gmail addresses using Regex

---

## 🛠 Technologies Used

- Java
- OOP principles
- ArrayList
- Regex (Pattern.matches)
- Scanner (console input)

---

## 🧠 Concepts Practiced

- Package organization
- Separation of responsibilities
- Static inner classes
- ID-based search logic
- Working with collections
- Input validation
- Structured thinking for scalable systems

---

## 🎯 Possible Future Improvements

- Prevent duplicate followers
- Improve encapsulation (private fields + getters/setters)
- Improve ID generation system
- Add persistent storage (file or database)
- Create a GUI version
- Migrate to Spring Boot in the future

---

## 👨‍💻 Author

Miguel Luiz  
Java Programming Student 🇧🇷  
Focused on learning backend development and building structured systems.