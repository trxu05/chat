# Demo Instructions for HR Presentation

## 🎯 Quick Demo Guide

### 1. Start the Application
```bash
./start.sh
```
Or with Docker:
```bash
docker-compose up --build
```

### 2. Access the Application
- Open browser to: `http://localhost:8080`
- You'll see a beautiful login/register modal

### 3. Demo Users (Pre-created)
The application comes with demo users:
- **Username**: `alice`, **Password**: `password123`
- **Username**: `bob`, **Password**: `password123`
- **Username**: `charlie`, **Password**: `password123`
- **Username**: `diana`, **Password**: `password123`

### 4. Demo Flow

#### Step 1: Login
1. Use any of the demo credentials above
2. Click "Login" button
3. You'll be redirected to the main chat interface

#### Step 2: Explore Features
1. **User List**: See all registered users in the sidebar
2. **Private Chat**: Click on any user to start a private conversation
3. **Group Chat**: Click on "General" for group messaging
4. **Real-time Messaging**: Send messages and see them appear instantly

#### Step 3: Multi-User Demo
1. Open multiple browser tabs/windows
2. Login with different users (alice, bob, charlie, diana)
3. Start conversations between users
4. Show real-time message delivery

### 5. Key Features to Highlight

#### 🔐 Security Features
- JWT-based authentication
- Password encryption with BCrypt
- Secure WebSocket connections
- CORS configuration

#### 💬 Real-time Communication
- WebSocket with SockJS fallback
- Instant message delivery
- Online user status
- Message history persistence

#### 🎨 Modern UI
- Responsive design
- Beautiful gradient backgrounds
- Smooth animations
- Mobile-friendly interface

#### 🏗️ Technical Architecture
- Spring Boot 3.2.0
- Spring Security
- Spring WebSocket
- H2 Database (in-memory)
- Maven build system
- Docker support

### 6. API Endpoints to Mention

#### Authentication
- `POST /api/auth/register` - User registration
- `POST /api/auth/login` - User login
- `POST /api/auth/logout` - User logout

#### Chat
- `GET /api/chat/users` - Get all users
- `GET /api/chat/users/online` - Get online users
- `GET /api/chat/conversation/{user1}/{user2}` - Get conversation history

#### WebSocket
- `/ws` - WebSocket endpoint
- `/app/send` - Send general messages
- `/app/send.private` - Send private messages
- `/app/send.group` - Send group messages

### 7. Database Console
- Access H2 console at: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: `password`

### 8. Docker Commands
```bash
# Build and run with Docker
docker-compose up --build

# Run tests
./mvnw test

# Build JAR
./mvnw clean package
```

### 9. Troubleshooting
- If port 8080 is busy, change it in `application.yml`
- Check Java version (requires Java 17+)
- Ensure Maven is installed for local development

### 10. Presentation Talking Points

1. **Real-time Architecture**: "This application demonstrates real-time communication using WebSocket technology with SockJS fallback for maximum browser compatibility."

2. **Security**: "We've implemented JWT-based authentication with Spring Security, ensuring secure user sessions and protected endpoints."

3. **Scalability**: "The modular architecture allows for easy scaling and integration with external databases and message brokers."

4. **Modern UI**: "The frontend uses modern CSS3 features and responsive design principles for an excellent user experience."

5. **DevOps Ready**: "The application is containerized with Docker and includes comprehensive testing and build automation."

---

**Ready for your HR presentation! 🚀**
