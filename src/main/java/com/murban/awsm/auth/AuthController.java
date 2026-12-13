package com.murban.awsm.auth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;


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
    public String login(
        HttpSession session, @RequestParam(required = true) String email,
        @RequestParam(required = true) String password, RedirectAttributes model
    )
    {
        if (authService.login(session, email, password))
            return "redirect:/pictures";
        
        model.addFlashAttribute("error", "Kredensial Login Invalid");
        return "redirect:/auth";
    }

    @PostMapping("/register")
    public String register(
        @RequestParam(required = true) String username, @RequestParam(required = true) String email,
        @RequestParam(required = true) String fullname, @RequestParam(required = true) String password,
        RedirectAttributes model)
    {
        if (authService.register(username, email, fullname, password))
            model.addFlashAttribute("success", "Pendaftaran berhasil");
        else model.addFlashAttribute("error", "Pendaftaran gagal");

        return "redirect:/auth";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session)
    {
        authService.logout(session);
        return "redirect:/auth";
    }
}