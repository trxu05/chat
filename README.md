# 🚀 Real-Time Chat Application

<div align="center">

![Real-Time Chat](images/chat%20interface.png)

**A modern, scalable real-time messaging platform built with Spring Boot, WebSocket, and JWT authentication**

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![WebSocket](https://img.shields.io/badge/WebSocket-STOMP-blue.svg)](https://spring.io/guides/gs/messaging-stomp-websocket/)
[![JWT](https://img.shields.io/badge/JWT-Authentication-red.svg)](https://jwt.io/)
[![Docker](https://img.shields.io/badge/Docker-Ready-2496ED.svg)](https://www.docker.com/)

</div>

## 🎯 **Project Overview**

This is a **production-ready real-time chat application** that demonstrates advanced software engineering skills including microservices architecture, real-time communication, security implementation, and modern web technologies. Built as a comprehensive showcase of full-stack development capabilities.

### 🏆 **Key Achievements**

- ✅ **Real-time Communication**: WebSocket with SockJS fallback for maximum browser compatibility
- ✅ **Enterprise Security**: JWT-based authentication with Spring Security
- ✅ **Scalable Architecture**: Microservices-ready design with clean separation of concerns
- ✅ **Modern UI/UX**: Responsive design with beautiful, intuitive interface
- ✅ **Production Ready**: Docker containerization and automated deployment
- ✅ **Comprehensive Testing**: JUnit integration tests and end-to-end validation

---

## 🛠️ **Technology Stack**

### **Backend Technologies**
- **Java 17** - Latest LTS with modern language features
- **Spring Boot 3.2.0** - Enterprise-grade application framework
- **Spring Security** - Comprehensive security framework
- **Spring WebSocket** - Real-time bidirectional communication
- **Spring Data JPA** - Data persistence and ORM
- **H2 Database** - In-memory database for rapid development
- **JWT (JSON Web Tokens)** - Stateless authentication
- **Maven** - Dependency management and build automation

### **Frontend Technologies**
- **HTML5 & CSS3** - Modern, semantic markup and styling
- **JavaScript ES6+** - Advanced client-side programming
- **SockJS** - WebSocket fallback for browser compatibility
- **STOMP Protocol** - Messaging protocol for WebSocket
- **Responsive Design** - Mobile-first, cross-device compatibility

### **DevOps & Deployment**
- **Docker** - Containerization for consistent deployments
- **Docker Compose** - Multi-container orchestration
- **Maven Wrapper** - Reproducible builds across environments

---

## 🚀 **Features & Capabilities**

### **🔐 Security Features**
- **JWT Authentication**: Secure, stateless token-based authentication
- **Password Encryption**: BCrypt hashing for secure password storage
- **CORS Configuration**: Cross-origin resource sharing setup
- **WebSocket Security**: Authenticated real-time connections
- **Input Validation**: Server-side validation for all user inputs

### **💬 Real-time Communication**
- **Instant Messaging**: Real-time one-to-one conversations
- **Group Chats**: Multi-user group conversations
- **Message History**: Persistent message storage and retrieval
- **Online Status**: Real-time user presence indicators
- **Typing Indicators**: Live typing status (extensible)

### **🎨 User Experience**
- **Modern UI**: Clean, professional interface design
- **Responsive Design**: Works seamlessly on desktop and mobile
- **Real-time Updates**: Instant message delivery without page refresh
- **Intuitive Navigation**: Easy-to-use chat interface
- **Accessibility**: WCAG-compliant design principles

### **🏗️ Architecture Highlights**
- **RESTful API**: Well-designed REST endpoints
- **WebSocket Integration**: Real-time bidirectional communication
- **Database Design**: Normalized schema with proper relationships
- **Error Handling**: Comprehensive error management
- **Logging**: Structured logging for debugging and monitoring

---

## 📱 **Screenshots & Demo**

<div align="center">

### **Login & Authentication**
![Login Page](images/login%20page.png)
*Secure JWT-based authentication with modern UI*

### **Main Chat Interface**
![Chat Interface](images/chat%20interface.png)
*Real-time messaging with user list and group chats*

</div>

---

## 🚀 **Quick Start**

### **Prerequisites**
- Java 17 or higher
- Maven 3.6 or higher
- Docker (optional, for containerized deployment)

### **Local Development**

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd realtime-chat
   ```

2. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```

3. **Access the application**
   - Open your browser and go to `http://localhost:8080`
   - Register a new account or use demo credentials

### **Docker Deployment**

```bash
# Build and run with Docker Compose
docker-compose up --build

# Access the application
open http://localhost:8080
```

---

## 👥 **Demo Users**

The application comes with pre-configured demo users for testing:

| Username | Password | Role | Status |
|----------|----------|------|--------|
| `alice` | `password123` | Admin | Online |
| `bob` | `password123` | User | Online |
| `charlie` | `password123` | User | Online |
| `diana` | `password123` | User | Offline |
| `eve` | `password123` | User | Online |

---

## 🔧 **API Documentation**

### **Authentication Endpoints**
```http
POST /api/auth/register    # User registration
POST /api/auth/login       # User login
POST /api/auth/logout      # User logout
```

### **Chat Endpoints**
```http
GET  /api/chat/users              # Get all users
GET  /api/chat/users/online       # Get online users
GET  /api/chat/conversation/{user1}/{user2}  # Get conversation history
GET  /api/chat/group/{groupId}    # Get group messages
```

### **WebSocket Endpoints**
```javascript
/ws                    # WebSocket connection endpoint
/app/send              # Send general messages
/app/send.private      # Send private messages
/app/send.group        # Send group messages
/topic/group/{groupId} # Subscribe to group messages
/user/queue/messages   # Subscribe to private messages
```

---

## 🏗️ **Architecture & Design Patterns**

### **Backend Architecture**
```
├── Controller Layer
│   ├── AuthController - Authentication endpoints
│   └── ChatController - Chat and WebSocket handling
├── Service Layer
│   ├── UserService - User management
│   └── ChatService - Message handling
├── Repository Layer
│   ├── UserRepository - User data access
│   └── MessageRepository - Message data access
├── Security
│   ├── JwtUtil - JWT token handling
│   ├── JwtAuthenticationFilter - Request filtering
│   └── SecurityConfig - Security configuration
└── WebSocket
    └── WebSocketConfig - WebSocket configuration
```

### **Design Patterns Implemented**
- **MVC Pattern**: Clear separation of concerns
- **Repository Pattern**: Data access abstraction
- **Service Layer Pattern**: Business logic encapsulation
- **Filter Pattern**: Request/response processing
- **Observer Pattern**: WebSocket message broadcasting

---

## 🧪 **Testing Strategy**

### **Test Coverage**
- **Unit Tests**: Service layer and utility functions
- **Integration Tests**: API endpoints and database operations
- **WebSocket Tests**: Real-time communication validation
- **Security Tests**: Authentication and authorization

### **Running Tests**
```bash
# Run all tests
./mvnw test

# Run specific test class
./mvnw test -Dtest=ChatServiceTest

# Generate test coverage report
./mvnw jacoco:report
```

---

## 📊 **Performance & Scalability**

### **Performance Optimizations**
- **Connection Pooling**: HikariCP for database connections
- **Caching**: Spring Cache for frequently accessed data
- **Async Processing**: Non-blocking WebSocket message handling
- **Database Indexing**: Optimized queries for message retrieval

### **Scalability Considerations**
- **Stateless Design**: JWT tokens enable horizontal scaling
- **Database Sharding**: Ready for database partitioning
- **Message Broker**: Can integrate with Redis/RabbitMQ
- **Load Balancing**: Stateless design supports load balancers

---

## 🔒 **Security Implementation**

### **Authentication & Authorization**
- **JWT Tokens**: Secure, stateless authentication
- **Password Hashing**: BCrypt with salt for password security
- **Session Management**: Stateless sessions for scalability
- **CORS Configuration**: Secure cross-origin requests

### **Data Protection**
- **Input Validation**: Server-side validation for all inputs
- **SQL Injection Prevention**: JPA/Hibernate parameterized queries
- **XSS Protection**: Output encoding and CSP headers
- **CSRF Protection**: Token-based CSRF protection

---

## 🚀 **Deployment & DevOps**

### **Docker Configuration**
```dockerfile
# Multi-stage build for optimized image size
FROM openjdk:17-jdk-slim as builder
# ... build steps

FROM openjdk:17-jre-slim
# ... runtime configuration
```

### **Environment Configuration**
```yaml
# application.yml
server:
  port: 8080

spring:
  datasource:
    url: jdbc:h2:mem:testdb
  jpa:
    hibernate:
      ddl-auto: create-drop

jwt:
  secret: ${JWT_SECRET:mySecretKey}
  expiration: ${JWT_EXPIRATION:86400000}
```

### **CI/CD Pipeline**
- **Automated Testing**: Maven test execution
- **Code Quality**: SonarQube integration
- **Security Scanning**: OWASP dependency check
- **Container Registry**: Docker image publishing

---

## 📈 **Future Enhancements**

### **Planned Features**
- **File Sharing**: Image and document upload
- **Video Calls**: WebRTC integration
- **Push Notifications**: Mobile app notifications
- **Message Encryption**: End-to-end encryption
- **Admin Dashboard**: User management interface
- **Analytics**: Usage statistics and insights

### **Technical Improvements**
- **Microservices**: Service decomposition
- **Event Sourcing**: Message event history
- **CQRS**: Command Query Responsibility Segregation
- **GraphQL**: Flexible API querying
- **Kubernetes**: Container orchestration

---

## 🤝 **Contributing**

We welcome contributions! Please follow these guidelines:

1. **Fork the repository**
2. **Create a feature branch** (`git checkout -b feature/amazing-feature`)
3. **Commit your changes** (`git commit -m 'Add amazing feature'`)
4. **Push to the branch** (`git push origin feature/amazing-feature`)
5. **Open a Pull Request**

### **Development Guidelines**
- Follow Java coding standards
- Write comprehensive tests
- Update documentation
- Ensure security best practices

---

## 📄 **License**

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 👨‍💻 **About the Developer**

**Full-Stack Software Engineer** with expertise in:
- **Backend Development**: Java, Spring Boot, Microservices
- **Frontend Development**: React, Angular, Vue.js
- **Database Design**: SQL, NoSQL, Data Modeling
- **DevOps**: Docker, Kubernetes, CI/CD
- **Cloud Platforms**: AWS, Azure, Google Cloud



---

## 🙏 **Acknowledgments**

- **Spring Boot Team** - For the excellent framework
- **WebSocket Community** - For real-time communication standards
- **Open Source Contributors** - For the amazing tools and libraries
- **Design Inspiration** - Modern chat application interfaces

---

<div align="center">

**Built with ❤️ using Spring Boot, WebSocket, and modern web technologies**

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen.svg)
![WebSocket](https://img.shields.io/badge/WebSocket-STOMP-blue.svg)
![JWT](https://img.shields.io/badge/JWT-Authentication-red.svg)
![Docker](https://img.shields.io/badge/Docker-Ready-2496ED.svg)

</div>