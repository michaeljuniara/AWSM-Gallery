package com.murban.awsm.auth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;

import java.util.Map;

@Controller
public class AuthController
{
    @Autowired
    private AuthService authService;

    @GetMapping("/Auth")
    public String auth(HttpSession session)
    {
        if (session.isNew()) return "redirect:/pictures";

        return "auth";
    }

    @GetMapping("/auth/login")
    public String login(HttpSession session, @RequestBody Map<String, Object> body, RedirectAttributes model)
    {
        boolean success = authService.login(session, (String) body.get("email"), (String) body.get("password"));

        if (success) return "redirect:/pictures";
        else
        {
            model.addFlashAttribute("message", "Login Credentials Invalid");
            return "redirect:/auth";
        }
    }
}