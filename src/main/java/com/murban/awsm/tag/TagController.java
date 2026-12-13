package com.murban.awsm.tag;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.murban.awsm.user.Role;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/tags")
public class TagController
{
    @Autowired
    private TagService tagService;
    private static final int pageSize = 7;

    @GetMapping("")
    public String search(
        HttpSession session,
        @RequestParam(defaultValue = "1") int page,
        @RequestParam(defaultValue = "") String filter,
        @RequestParam(defaultValue = "") String sortBy,
        @RequestParam(defaultValue = "true") boolean asc,
        Model model
    )
    {
        if (session.getAttribute("role") != Role.admin) return "redirect:home";

        List<Tag> tags = tagService.getTags(page, pageSize, filter, sortBy, asc);
        int pageCount = tagService.getPageCount(pageSize, filter);

        model.addAttribute("page", page);
        model.addAttribute("filter", filter);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("asc", asc);
        model.addAttribute("tags", tags);
        model.addAttribute("pageCount", pageCount);

        return "Tags";
    }

    @PostMapping("/add")
    public String add(HttpSession session, @RequestParam(required = true) String name, RedirectAttributes model)
    {
        if (tagService.addTag(session, name))
            model.addFlashAttribute("success", "addition success");
        else model.addFlashAttribute("error", "addition failed");

        return "redirect:/tags";
    }

    @PostMapping("/delete")
    public String delete(HttpSession session, @RequestParam(required = true) int id, RedirectAttributes model)
    {
        if (tagService.deleteTag(session, id))
            model.addFlashAttribute("success", "deletion success");
        else model.addFlashAttribute("error", "deletion failed");
        
        return "redirect:/tags";
    }

    @Autowired
    private TagRepository tagRepo;

    @GetMapping("/n-of-pics-of-all-tags")
    @ResponseBody
    public List<NOfPicsOfTagData> stringifyAllNPOD()
    {
        return tagRepo.nOfPicsOfAllTags();
    }

    @GetMapping("/stats")
    public String pictures(HttpSession session, Model model)
    {
        if (session.getAttribute("role") != Role.admin) return "redirect:/home";
        return "Statistics";
    }
}
