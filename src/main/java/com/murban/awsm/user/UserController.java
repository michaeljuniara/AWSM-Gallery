package com.murban.awsm.user;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public String searchUsers(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "") String filter,
            @RequestParam(defaultValue = "0") int sortBy,
            @RequestParam(defaultValue = "true") boolean asc,
            HttpSession session,
            Model model) {

        Object role = session.getAttribute("role");
        boolean isAdmin = userService.isAdmin(role);

        List<User> users = userService.searchUsers(page, size, filter, sortBy, asc);

        model.addAttribute("users", users);
        model.addAttribute("filter", filter);
        model.addAttribute("page", page);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("asc", asc);
        model.addAttribute("isAdmin", isAdmin);

        return "Users"; 
    }

    //delete user (admin only)
    @PostMapping("/users/delete")
    public String deleteUser(@RequestParam int id, HttpSession session) {
        Object role = session.getAttribute("role");
        Integer currentUserId = (Integer) session.getAttribute("userId");

        userService.deleteUser(id, role, currentUserId);

        return "redirect:/users";
    }
}
