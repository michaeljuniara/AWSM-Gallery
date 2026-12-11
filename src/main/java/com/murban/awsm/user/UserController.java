package com.murban.awsm.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;
import org.springframework.ui.Model;

@Controller
public class UserController {
    @Autowired
    private UserRepository userRepository;

    @GetMapping("/PopUpLogin")
    public String login() {
        return "PopUpLogin";
    }

    @PostMapping("/login")
    public String checkLogin(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session) {

        UserInfo userInfo = userRepository.getUserInfo(email);

        if (userInfo != null && userInfo.getPasswordHash().equals(password)) {
            //simpan ke session agar showBeranda() tahu user sudah login
            session.setAttribute("loggedInUser", userInfo);

            return "redirect:/";
        } else {
            return "redirect:/PopUpLogin?error";
        }
    }

    @GetMapping("/")
    public String showBeranda(HttpSession session, Model model) {
        UserInfo user = (UserInfo) session.getAttribute("loggedInUser");

        boolean isLoggedIn = (user != null);
        boolean isAdmin = (user != null && "ADMIN".equalsIgnoreCase(user.getRole().name()));

        model.addAttribute("isLoggedIn", isLoggedIn);
        model.addAttribute("isAdmin", isAdmin);

        return "Pictures"; 
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}