package com.murban.awsm;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController
{
    @Autowired
    private AuthService authService;

    public record LoginCredentials(String email, String password) {};

    @GetMapping("/auth")
    public String auth(HttpSession session)
    {
        if (session.isNew()) return "redirect:/pictures";

        return "auth";
    }

    @GetMapping("/auth/login")
    public String login(HttpSession session, @RequestBody LoginCredentials body, RedirectAttributes model)
    {
        String res = authService.login(session, body.email, body.password);

        if (res.equals("Login success")) return "redirect:/pictures";
        else
        {
            model.addFlashAttribute("message", res);
            return "redirect:/auth";
        }
    }
}