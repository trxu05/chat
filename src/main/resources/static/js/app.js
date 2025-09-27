// Global variables
let stompClient = null;
let currentUser = null;
let currentChat = null;
let currentChatType = null;
let users = [];

// Demo data
const demoUsers = [
    { id: 1, username: 'alice', email: 'alice@example.com', isOnline: true },
    { id: 2, username: 'bob', email: 'bob@example.com', isOnline: true },
    { id: 3, username: 'charlie', email: 'charlie@example.com', isOnline: true },
    { id: 4, username: 'diana', email: 'diana@example.com', isOnline: false },
    { id: 5, username: 'eve', email: 'eve@example.com', isOnline: true },
    { id: 6, username: 'frank', email: 'frank@example.com', isOnline: false },
    { id: 7, username: 'grace', email: 'grace@example.com', isOnline: false },
    { id: 8, username: 'henry', email: 'henry@example.com', isOnline: false }
];

const demoMessages = {
    'bob': [
        { content: "Hey Bob! How's the project going?", sender: 'alice', timestamp: '5m ago' },
        { content: "Going great! Just finished the backend API", sender: 'bob', timestamp: '4m ago' },
        { content: "Awesome! Can't wait to see it in action", sender: 'alice', timestamp: '3m ago' }
    ],
    'charlie': [
        { content: "Charlie, are we still on for lunch tomorrow?", sender: 'alice', timestamp: '2h ago' },
        { content: "Yes! 12:30 at the usual place?", sender: 'charlie', timestamp: '1h ago' },
        { content: "Perfect! See you there", sender: 'alice', timestamp: '30m ago' }
    ],
    'diana': [
        { content: "Diana, did you get the meeting notes?", sender: 'alice', timestamp: '1d ago' },
        { content: "Yes, I'll send them over in a bit", sender: 'diana', timestamp: '1d ago' }
    ],
    'eve': [
        { content: "Eve, thanks for helping with the presentation!", sender: 'alice', timestamp: '6h ago' },
        { content: "No problem! It turned out great", sender: 'eve', timestamp: '5h ago' }
    ],
    'general': [
        { content: "Hey everyone! Welcome to our team chat", sender: 'alice', timestamp: '2d ago' },
        { content: "Thanks Alice! Great to be here", sender: 'bob', timestamp: '2d ago' },
        { content: "Looking forward to working with everyone", sender: 'charlie', timestamp: '2d ago' },
        { content: "Don't forget about the team meeting tomorrow at 2 PM", sender: 'alice', timestamp: '12h ago' },
        { content: "Got it! Thanks for the reminder", sender: 'diana', timestamp: '11h ago' },
        { content: "I'll be there!", sender: 'eve', timestamp: '10h ago' }
    ]
};

// Initialize app
document.addEventListener('DOMContentLoaded', function() {
    showAuthModal();
});

// Authentication functions
function switchTab(tab) {
    const loginForm = document.getElementById('loginForm');
    const registerForm = document.getElementById('registerForm');
    const loginTab = document.querySelector('.tab-btn:first-child');
    const registerTab = document.querySelector('.tab-btn:last-child');
    
    if (tab === 'login') {
        loginForm.classList.add('active');
        registerForm.classList.remove('active');
        loginTab.classList.add('active');
        registerTab.classList.remove('active');
    } else {
        registerForm.classList.add('active');
        loginForm.classList.remove('active');
        registerTab.classList.add('active');
        loginTab.classList.remove('active');
    }
}

async function login(event) {
    event.preventDefault();
    showLoading(true);
    
    const username = document.getElementById('loginUsername').value;
    const password = document.getElementById('loginPassword').value;
    
    try {
        const response = await fetch('/api/auth/login', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify({ username, password })
        });
        
        const data = await response.json();
        
        if (response.ok) {
            localStorage.setItem('token', data.token);
            localStorage.setItem('username', data.username);
            currentUser = data.username;
            showChatApp();
            connectWebSocket();
        } else {
            showNotification(data.error || 'Login failed', 'error');
        }
    } catch (error) {
        showNotification('Connection error', 'error');
    } finally {
        showLoading(false);
    }
}

async function register(event) {
    event.preventDefault();
    showLoading(true);
    
    const username = document.getElementById('registerUsername').value;
    const email = document.getElementById('registerEmail').value;
    const password = document.getElementById('registerPassword').value;
    
    try {
        const response = await fetch('/api/auth/register', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify({ username, email, password })
        });
        
        const data = await response.json();
        
        if (response.ok) {
            localStorage.setItem('token', data.token);
            localStorage.setItem('username', data.username);
            currentUser = data.username;
            showChatApp();
            connectWebSocket();
        } else {
            showNotification(data.error || 'Registration failed', 'error');
        }
    } catch (error) {
        showNotification('Connection error', 'error');
    } finally {
        showLoading(false);
    }
}

function logout() {
    const token = localStorage.getItem('token');
    
    fetch('/api/auth/logout', {
        method: 'POST',
        headers: {
            'Authorization': `Bearer ${token}`
        }
    });
    
    localStorage.removeItem('token');
    localStorage.removeItem('username');
    currentUser = null;
    
    if (stompClient) {
        stompClient.disconnect();
    }
    
    showAuthModal();
}

// UI functions
function showAuthModal() {
    document.getElementById('authModal').style.display = 'flex';
    document.getElementById('chatApp').style.display = 'none';
}

function showChatApp() {
    document.getElementById('authModal').style.display = 'none';
    document.getElementById('chatApp').style.display = 'flex';
    document.getElementById('currentUser').textContent = currentUser;
    
    // Load demo users immediately
    loadUsers();
}

function showLoading(show) {
    document.getElementById('loadingSpinner').style.display = show ? 'block' : 'none';
}

function showNotification(message, type = 'success') {
    const notification = document.getElementById('notification');
    notification.textContent = message;
    notification.className = `notification ${type}`;
    notification.classList.add('show');
    
    setTimeout(() => {
        notification.classList.remove('show');
    }, 3000);
}

// WebSocket functions
function connectWebSocket() {
    const token = localStorage.getItem('token');
    const socket = new SockJS('/ws');
    stompClient = Stomp.over(socket);
    
    stompClient.connect(
        { 'Authorization': `Bearer ${token}` },
        function(frame) {
            console.log('Connected: ' + frame);
            
            // Subscribe to general messages
            stompClient.subscribe('/topic/group/general', function(message) {
                const chatMessage = JSON.parse(message.body);
                displayMessage(chatMessage);
            });
            
            // Subscribe to private messages
            stompClient.subscribe('/user/queue/messages', function(message) {
                const chatMessage = JSON.parse(message.body);
                displayMessage(chatMessage);
            });
        },
        function(error) {
            console.log('STOMP error: ' + error);
            showNotification('Connection lost. Please refresh the page.', 'error');
        }
    );
}

// Chat functions
function selectChat(chatId, type) {
    currentChat = chatId;
    currentChatType = type;
    
    // Update UI
    document.querySelectorAll('.chat-item').forEach(item => {
        item.classList.remove('active');
    });
    event.target.closest('.chat-item').classList.add('active');
    
    // Show chat area
    document.getElementById('welcomeScreen').style.display = 'none';
    document.getElementById('chatArea').style.display = 'flex';
    
    // Update chat header
    if (type === 'group') {
        document.getElementById('chatTitle').textContent = 'General';
        document.getElementById('chatSubtitle').textContent = 'Group chat';
    } else {
        const user = users.find(u => u.username === chatId);
        document.getElementById('chatTitle').textContent = user ? user.username : chatId;
        document.getElementById('chatSubtitle').textContent = 'Online';
    }
    
    // Load messages
    loadMessages(chatId, type);
}

function loadMessages(chatId, type) {
    const messagesContainer = document.getElementById('messagesContainer');
    messagesContainer.innerHTML = '';
    
    // Use demo data instead of API calls
    const messages = demoMessages[chatId] || [];
    messages.forEach(message => displayMessage(message));
}

function displayMessage(message) {
    const messagesContainer = document.getElementById('messagesContainer');
    const messageDiv = document.createElement('div');
    messageDiv.className = `message ${message.sender === currentUser ? 'sent' : 'received'}`;
    
    const messageContent = document.createElement('div');
    messageContent.className = 'message-content';
    messageContent.textContent = message.content;
    
    const messageInfo = document.createElement('div');
    messageInfo.className = 'message-info';
    
    // Use "just now" for new messages, otherwise use the timestamp from server
    const timestamp = message.timestamp || 'just now';
    messageInfo.textContent = `${message.sender} • ${timestamp}`;
    
    messageDiv.appendChild(messageContent);
    messageDiv.appendChild(messageInfo);
    messagesContainer.appendChild(messageDiv);
    
    // Scroll to bottom
    messagesContainer.scrollTop = messagesContainer.scrollHeight;
}

function sendMessage() {
    const messageInput = document.getElementById('messageInput');
    const content = messageInput.value.trim();
    
    if (!content) return;
    
    // Create message object for demo
    const message = {
        content: content,
        sender: currentUser,
        timestamp: 'just now'
    };
    
    // Add to demo messages
    if (!demoMessages[currentChat]) {
        demoMessages[currentChat] = [];
    }
    demoMessages[currentChat].push(message);
    
    // Display the message immediately
    displayMessage(message);
    
    // Clear input
    messageInput.value = '';
    
    // Simulate WebSocket sending (for demo purposes)
    if (stompClient) {
        if (currentChatType === 'group') {
            message.groupId = currentChat;
            stompClient.send('/app/send.group', {}, JSON.stringify(message));
        } else {
            message.receiver = currentChat;
            stompClient.send('/app/send.private', {}, JSON.stringify(message));
        }
    }
}

function handleKeyPress(event) {
    if (event.key === 'Enter') {
        sendMessage();
    }
}

// User management
async function loadUsers() {
    try {
        // Use demo data instead of API call
        users = demoUsers.filter(user => user.username !== currentUser);
        displayUsers();
    } catch (error) {
        console.error('Error loading users:', error);
    }
}

function displayUsers() {
    const usersList = document.getElementById('usersList');
    usersList.innerHTML = '';
    
    users.forEach(user => {
        if (user.username !== currentUser) {
            const userDiv = document.createElement('div');
            userDiv.className = 'chat-item';
            userDiv.onclick = () => selectChat(user.username, 'user');
            
            userDiv.innerHTML = `
                <div class="chat-avatar">
                    <i class="fas fa-user"></i>
                </div>
                <div class="chat-info">
                    <h4>${user.username}</h4>
                    <p>${user.email}</p>
                </div>
                <div class="chat-status ${user.isOnline ? 'online' : 'offline'}"></div>
            `;
            
            usersList.appendChild(userDiv);
        }
    });
}

function searchUsers() {
    const searchTerm = document.getElementById('searchUsers').value.toLowerCase();
    const userItems = document.querySelectorAll('#usersList .chat-item');
    
    userItems.forEach(item => {
        const username = item.querySelector('h4').textContent.toLowerCase();
        const email = item.querySelector('p').textContent.toLowerCase();
        
        if (username.includes(searchTerm) || email.includes(searchTerm)) {
            item.style.display = 'flex';
        } else {
            item.style.display = 'none';
        }
    });
}

function createGroup() {
    const groupName = prompt('Enter group name:');
    if (groupName) {
        showNotification(`Group "${groupName}" created!`, 'success');
        // In a real app, you would create the group on the server
    }
}

// Check if user is already logged in
window.addEventListener('load', function() {
    const token = localStorage.getItem('token');
    const username = localStorage.getItem('username');
    
    if (token && username) {
        currentUser = username;
        showChatApp();
        connectWebSocket();
    }
});
