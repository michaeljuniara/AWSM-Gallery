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
public class UserController
{
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public String searchUsers(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "") String filter,
            @RequestParam(defaultValue = "") String sortBy,
            @RequestParam(defaultValue = "true") boolean asc,
            HttpSession session,
            Model model) {
        List<User> users = userService.searchUsers(page, size, filter, sortBy, asc);
        int pageCount = userService.getPageCount(1, "");

        model.addAttribute("users", users);
        model.addAttribute("domain", "users");
        model.addAttribute("pageCount", pageCount);
        model.addAttribute("filter", filter);
        model.addAttribute("page", page);
        model.addAttribute("size", size);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("asc", asc);

        return "Users"; 
    }

    //delete user (admin only)
    @PostMapping("/users/delete")
    public String deleteUser(@RequestParam int id, HttpSession session, RedirectAttributes model){
        if (userService.deleteUser(session, id))
            model.addFlashAttribute("success", "deletion success");
        else model.addFlashAttribute("error", "deletion failed");

        return "redirect:/users";
    }
}
