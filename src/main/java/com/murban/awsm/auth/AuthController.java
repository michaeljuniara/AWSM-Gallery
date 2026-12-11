package com.murban.awsm.auth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;

import java.util.Map;

@Controller
public class AuthController
{
    @Autowired
    private AuthService authService;

    @GetMapping("/auth")
    public String auth(HttpSession session)
    {
        if (session.getAttribute("username") != null) return "redirect:/pictures";

        return "auth";
    }

    @PostMapping("/auth/login")
    @ResponseBody
    public boolean login(HttpSession session, @RequestBody Map<String, Object> body)
    {
        return authService.login(session, (String) body.get("email"), (String) body.get("password"));
    }
}