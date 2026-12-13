package com.murban.awsm.user;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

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

        if (page < 1) page = 1;
        //cek size supaya tidak negatif
        int pageSize = size < 1 ? 10 : size;
        List<User> users = userService.searchUsers(page, pageSize + 1, filter, sortBy, asc);
        boolean hasNext = users.size() > pageSize; //cek apakah ada halaman berikutnya
        if (hasNext) users = users.subList(0, pageSize);

        model.addAttribute("users", users);
        model.addAttribute("domain", "users");
        model.addAttribute("pageCount", hasNext ? page + 1 : page);
        model.addAttribute("filter", filter);
        model.addAttribute("page", page);
        model.addAttribute("size", size);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("asc", asc);
        model.addAttribute("isAdmin", isAdmin);

        return "Users"; 
    }

    //delete user (admin only)
    @PostMapping("/users/delete")
    public String deleteUser(@RequestParam int id, HttpSession session, RedirectAttributes model) {
        Object role = session.getAttribute("role");
        //menyimpan id dengan key "user_id"
        Integer currentUserId = (Integer) session.getAttribute("user_id");

        if (userService.deleteUser(id, role, currentUserId))
            model.addFlashAttribute("success", "deletion success");
        else model.addFlashAttribute("error", "deletion failed");

        return "redirect:/users";
    }
}
