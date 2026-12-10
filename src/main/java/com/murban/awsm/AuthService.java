package com.murban.awsm;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import jakarta.servlet.http.HttpSession;

@Service
public class AuthService
{
    @Autowired
    private UserRepository userRepo;

    private static final BCryptPasswordEncoder hasher = new BCryptPasswordEncoder(12);

    public String login(HttpSession session, String email, String password)
    {
        User user = userRepo.find(email);
        if (user != null && hasher.matches(password, user.getPassword_hash()))
        {
            session.setAttribute("username", user.getUsername());
            session.setAttribute("fullname", user.getFullname());
            session.setAttribute("role", user.getRole());
        }

        if (user == null) return "Login credentials invalid";
        else return "Login success";
    }

    public String register(String username, String email, String fullname, String password)
    {
        if (password.length() < 8) return "Password must be at least 8 characters";

        if (userRepo.addUser(username, email, fullname, hasher.encode(password), "user"))
            return "User creation success";
        else return "User creation failed";
    }

    public void logout(HttpSession session)
    {
        session.invalidate();
    }
}