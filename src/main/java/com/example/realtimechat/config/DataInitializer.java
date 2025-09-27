package com.example.realtimechat.config;

import com.example.realtimechat.model.Message;
import com.example.realtimechat.model.User;
import com.example.realtimechat.repository.MessageRepository;
import com.example.realtimechat.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private MessageRepository messageRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        // Create demo users if they don't exist
        if (userRepository.count() == 0) {
            createDemoUsers();
            createFakeChatHistory();
        }
    }
    
    private void createDemoUsers() {
        // Create demo users
        User alice = new User("alice", passwordEncoder.encode("password123"), "alice@example.com");
        User bob = new User("bob", passwordEncoder.encode("password123"), "bob@example.com");
        User charlie = new User("charlie", passwordEncoder.encode("password123"), "charlie@example.com");
        User diana = new User("diana", passwordEncoder.encode("password123"), "diana@example.com");
        User eve = new User("eve", passwordEncoder.encode("password123"), "eve@example.com");
        User frank = new User("frank", passwordEncoder.encode("password123"), "frank@example.com");
        User grace = new User("grace", passwordEncoder.encode("password123"), "grace@example.com");
        User henry = new User("henry", passwordEncoder.encode("password123"), "henry@example.com");
        
        userRepository.save(alice);
        userRepository.save(bob);
        userRepository.save(charlie);
        userRepository.save(diana);
        userRepository.save(eve);
        userRepository.save(frank);
        userRepository.save(grace);
        userRepository.save(henry);
        
        System.out.println("Demo users created:");
        System.out.println("Username: alice, Password: password123");
        System.out.println("Username: bob, Password: password123");
        System.out.println("Username: charlie, Password: password123");
        System.out.println("Username: diana, Password: password123");
        System.out.println("Username: eve, Password: password123");
        System.out.println("Username: frank, Password: password123");
        System.out.println("Username: grace, Password: password123");
        System.out.println("Username: henry, Password: password123");
    }
    
    private void createFakeChatHistory() {
        User alice = userRepository.findByUsername("alice").orElse(null);
        User bob = userRepository.findByUsername("bob").orElse(null);
        User charlie = userRepository.findByUsername("charlie").orElse(null);
        User diana = userRepository.findByUsername("diana").orElse(null);
        User eve = userRepository.findByUsername("eve").orElse(null);
        User frank = userRepository.findByUsername("frank").orElse(null);
        User grace = userRepository.findByUsername("grace").orElse(null);
        User henry = userRepository.findByUsername("henry").orElse(null);
        
        if (alice == null) return;
        
        // Set some users as online
        bob.setOnline(true);
        charlie.setOnline(true);
        eve.setOnline(true);
        userRepository.save(bob);
        userRepository.save(charlie);
        userRepository.save(eve);
        
        // Create fake chat history with Alice
        
        // Alice <-> Bob conversation
        Message msg1 = new Message("Hey Bob! How's the project going?", alice, bob);
        msg1.setCreatedAt(LocalDateTime.now().minusMinutes(5));
        messageRepository.save(msg1);
        
        Message msg2 = new Message("Going great! Just finished the backend API", bob, alice);
        msg2.setCreatedAt(LocalDateTime.now().minusMinutes(4));
        messageRepository.save(msg2);
        
        Message msg3 = new Message("Awesome! Can't wait to see it in action", alice, bob);
        msg3.setCreatedAt(LocalDateTime.now().minusMinutes(3));
        messageRepository.save(msg3);
        
        // Alice <-> Charlie conversation
        Message msg4 = new Message("Charlie, are we still on for lunch tomorrow?", alice, charlie);
        msg4.setCreatedAt(LocalDateTime.now().minusHours(2));
        messageRepository.save(msg4);
        
        Message msg5 = new Message("Yes! 12:30 at the usual place?", charlie, alice);
        msg5.setCreatedAt(LocalDateTime.now().minusHours(1));
        messageRepository.save(msg5);
        
        Message msg6 = new Message("Perfect! See you there", alice, charlie);
        msg6.setCreatedAt(LocalDateTime.now().minusMinutes(30));
        messageRepository.save(msg6);
        
        // Alice <-> Diana conversation
        Message msg7 = new Message("Diana, did you get the meeting notes?", alice, diana);
        msg7.setCreatedAt(LocalDateTime.now().minusDays(1));
        messageRepository.save(msg7);
        
        Message msg8 = new Message("Yes, I'll send them over in a bit", diana, alice);
        msg8.setCreatedAt(LocalDateTime.now().minusDays(1).plusMinutes(10));
        messageRepository.save(msg8);
        
        // Alice <-> Eve conversation
        Message msg9 = new Message("Eve, thanks for helping with the presentation!", alice, eve);
        msg9.setCreatedAt(LocalDateTime.now().minusHours(6));
        messageRepository.save(msg9);
        
        Message msg10 = new Message("No problem! It turned out great", eve, alice);
        msg10.setCreatedAt(LocalDateTime.now().minusHours(5));
        messageRepository.save(msg10);
        
        // Group chat messages
        Message groupMsg1 = new Message("Hey everyone! Welcome to our team chat", alice, "general");
        groupMsg1.setCreatedAt(LocalDateTime.now().minusDays(2));
        messageRepository.save(groupMsg1);
        
        Message groupMsg2 = new Message("Thanks Alice! Great to be here", bob, "general");
        groupMsg2.setCreatedAt(LocalDateTime.now().minusDays(2).plusMinutes(5));
        messageRepository.save(groupMsg2);
        
        Message groupMsg3 = new Message("Looking forward to working with everyone", charlie, "general");
        groupMsg3.setCreatedAt(LocalDateTime.now().minusDays(2).plusMinutes(10));
        messageRepository.save(groupMsg3);
        
        Message groupMsg4 = new Message("Don't forget about the team meeting tomorrow at 2 PM", alice, "general");
        groupMsg4.setCreatedAt(LocalDateTime.now().minusHours(12));
        messageRepository.save(groupMsg4);
        
        Message groupMsg5 = new Message("Got it! Thanks for the reminder", diana, "general");
        groupMsg5.setCreatedAt(LocalDateTime.now().minusHours(11));
        messageRepository.save(groupMsg5);
        
        Message groupMsg6 = new Message("I'll be there!", eve, "general");
        groupMsg6.setCreatedAt(LocalDateTime.now().minusHours(10));
        messageRepository.save(groupMsg6);
        
        System.out.println("Fake chat history created for Alice!");
    }
}
