# Train Booking System

## 🚆 Project Overview

A **Java-based Train Booking System** that provides secure user authentication and ticket management functionality. This console application demonstrates modern Java development practices with secure password hashing, object-oriented design, and JSON-based data persistence.

## 🎯 Features

- **🔐 Secure User Authentication**
  - User registration with BCrypt password hashing
  - Secure login validation
  - Password encryption using industry-standard BCrypt algorithm

- **🎫 Ticket Management**
  - Book train tickets with user details
  - View booked tickets
  - Cancel existing bookings
  - Ticket information display

- **👤 User Management**
  - User registration and profile management
  - Secure password storage
  - User session handling

- **💾 Data Persistence**
  - JSON-based local database storage
  - User data serialization/deserialization
  - File-based data management

## 🛠️ Technologies Used

### **Core Technologies**
- **Java 23** - Main programming language
- **Gradle** - Build automation and dependency management
- **Jackson ObjectMapper** - JSON processing and data binding

### **Security**
- **BCrypt** (`at.favre.lib:bcrypt:0.10.2`) - Password hashing and verification
- **Secure password storage** with salt generation

### **Development Tools**
- **IntelliJ IDEA** - IDE for development
- **Git** - Version control
- **GitHub** - Code repository hosting

### **Architecture Patterns**
- **Object-Oriented Programming** - Clean class design and encapsulation
- **Service Layer Pattern** - Business logic separation
- **Entity Design** - Domain model representation
- **Functional Programming** - Stream API and Predicates

## 📁 Project Structure

```
Spring/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── org/example/
│   │   │   │       ├── entities/
│   │   │   │       │   ├── User.java
│   │   │   │       │   ├── Ticket.java
│   │   │   │       │   └── Train.java
│   │   │   │       ├── Service/
│   │   │   │       │   └── UserBookingService.java
│   │   │   │       └── localDb.user/
│   │   │   │           └── users.json
│   │   │   └── resources/
│   │   └── test/
│   ├── build.gradle
│   └── gradle/
├── .gitignore
└── README.md
```

## 🚀 Getting Started

### **Prerequisites**
- Java 21+ installed
- Git installed
- IntelliJ IDEA (recommended) or any Java IDE

### **Installation**

1. **Clone the repository**
   ```bash
   git clone https://github.com/YOUR_USERNAME/train-booking-system.git
   cd train-booking-system
   ```

2. **Open in IntelliJ IDEA**
   - Open IntelliJ IDEA
   - Select "Open" and choose the project directory
   - Wait for Gradle to sync dependencies

3. **Build the project**
   ```bash
   ./gradlew build
   ```

4. **Run the application**
   ```bash
   ./gradlew run
   ```

## 💻 Usage

### **User Registration**
```java
// Create new user with secure password hashing
User newUser = new User("username", "plainPassword", hashedPassword, "userId", ticketList);
```

### **User Authentication**
```java
// Secure login verification
boolean isAuthenticated = UserServiceUtil.checkPassword(inputPassword, storedHashedPassword);
```

### **Booking Management**
```java
// Cancel a booking
Boolean cancelled = userBookingService.cancelBooking("TICKET_ID");
```

## 🔒 Security Features

- **BCrypt Password Hashing** with cost factor 12
- **Salt generation** for each password
- **Secure password verification** using constant-time comparison
- **Memory-safe password handling** using char arrays

## 📚 Key Classes

### **Core Entities**
- **`User`** - User information and ticket management
- **`Ticket`** - Booking details and travel information  
- **`Train`** - Train information and scheduling

### **Service Layer**
- **`UserBookingService`** - Main business logic for bookings
- **`UserServiceUtil`** - Password hashing and authentication utilities

## 🔧 Dependencies

```gradle
dependencies {
    implementation 'at.favre.lib:bcrypt:0.10.2'
    implementation 'com.fasterxml.jackson.core:jackson-databind:2.15.2'
}
```

## 🚧 Development Status

**🔄 Project In Progress**

This project is currently under active development. New features and improvements are being added regularly.

### **Recently Implemented**
- ✅ User authentication with BCrypt
- ✅ Basic ticket management
- ✅ JSON data persistence
- ✅ Booking cancellation functionality

### **Currently Working On**
- 🔨 Enhanced error handling
- 🔨 Input validation improvements
- 🔨 Code optimization and refactoring

## 🎯 Upcoming Features

- [ ] **Database Integration** - Replace JSON files with PostgreSQL/MySQL
- [ ] **REST API** - Add Spring Boot REST endpoints
- [ ] **Web Interface** - Create React/Angular frontend
- [ ] **Payment Integration** - Add payment gateway support
- [ ] **Email Notifications** - Booking confirmations and updates
- [ ] **Admin Panel** - Train management and system administration
- [ ] **Real-time Updates** - Live train status and seat availability

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request


## 🙏 Acknowledgments

- **BCrypt Library** by at.favre.lib for secure password hashing
- **Jackson Library** for JSON processing
- **IntelliJ IDEA** for excellent development environment
- **Java Community** for continuous innovation and support

***

⭐ **Star this repository if you found it helpful!**
