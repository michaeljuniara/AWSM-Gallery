package com.murban.awsm.auth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;

import java.util.Map;


@RequestMapping("/auth")
@Controller
public class AuthController
{
    @Autowired
    private AuthService authService;

    @GetMapping("")
    public String auth(HttpSession session)
    {
        if (session.getAttribute("username") != null) return "redirect:/pictures";

        return "Auth";
    }

    @PostMapping("/login")
    public String login(HttpSession session, @RequestBody Map<String, Object> body, RedirectAttributes model)
    {
        if (authService.login(session, (String) body.get("email"), (String) body.get("password")))
            return "redirect:/pictures";
        
        model.addFlashAttribute("error", "Kredensial Login Invalid");
        return "redirect:/auth";
    }

    @PostMapping("/register")
    public String register(@RequestBody Map<String, Object> body, RedirectAttributes model)
    {
        if (authService.register(
            (String) body.get("username"), (String) body.get("email"),
            (String) body.get("fullname"), (String) body.get("password")
        )) model.addFlashAttribute("success", "Pendaftaran berhasil");
        else model.addFlashAttribute("error", "Pendaftaran gagal");

        return "redirect:/auth";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session)
    {
        authService.logout(session);
        return "redirect:/auth/";
    }
}