package com.murban.awsm.tag;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/tags")
public class TagController
{
    @Autowired
    private TagService tagService;
    private static final int pageSize = 20;

    @GetMapping("")
    public String search(
        @RequestParam(defaultValue = "1") int page,
        @RequestParam(defaultValue = "") String filter,
        @RequestParam(defaultValue = "") String sortBy,
        @RequestParam(defaultValue = "true") boolean asc,
        Model model
    )
    {
        List<Tag> tags = tagService.getTags(page, pageSize, filter, sortBy, asc);
        int pageCount = tagService.getPageCount(pageSize, filter);

        model.addAttribute("results", tags);
        model.addAttribute("pageCount", pageCount);

        return "Tags";
    }
import org.springframework.web.bind.annotation.ResponseBody;


@Controller
public class TagController
{
    @Autowired
    private TagRepository tagRepo;

    @GetMapping("/n-of-pics-of-all-tags")
    @ResponseBody
    public List<NOfPicsOfTagData> stringifyAllNPOD()
    {
        return tagRepo.nOfPicsOfAllTags();
    }

    // TODO:ini harusnya dilakukan pada controller lain mungkin.
    @GetMapping("/admin-dashboard")
    public String pictures(Model model)
    {
        return "AdminDashboard";
    }
    // public boolean register(String username, String email, String fullname, String password)
    // {
    //     if (username == null || email == null || fullname == null || password == null) return false;

    //     if (password.length() < 8) return false;

    //     if (userRepo.addUser(username, email, fullname, hasher.encode(password), "user")) return true;
    //     return false;
    // }

    // public void logout(HttpSession session)
    // {
    //     session.invalidate();
    // }
}