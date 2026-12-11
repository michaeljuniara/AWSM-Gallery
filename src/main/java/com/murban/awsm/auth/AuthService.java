package com.murban.awsm.auth;

import org.springframework.stereotype.Service;

import com.murban.awsm.user.UserInfo;
import com.murban.awsm.user.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import jakarta.servlet.http.HttpSession;

@Service
public class AuthService
{
    @Autowired
    private UserRepository userRepo;

    private static final BCryptPasswordEncoder hasher = new BCryptPasswordEncoder(12);

    public boolean login(HttpSession session, String email, String password)
    {
        if (email == null || password == null) return false;
        
        UserInfo userInfo = userRepo.getUserInfo(email);
        if (userInfo != null && hasher.matches(password, userInfo.getPasswordHash()))
        {
            session.setAttribute("user_id", userInfo.getUserID());
            session.setAttribute("username", userInfo.getUsername());
            session.setAttribute("fullname", userInfo.getFullname());
            session.setAttribute("role", userInfo.getRole());
        }

        if (userInfo == null) return false;
        else return true;
    }

    public boolean register(String username, String email, String fullname, String password)
    {
        if (username == null || email == null || fullname == null || password == null) return false;

        if (password.length() < 8) return false;

        if (userRepo.addUser(username, email, fullname, hasher.encode(password), "user")) return true;
        else return false;
    }

    public void logout(HttpSession session)
    {
        session.invalidate();
    }
}