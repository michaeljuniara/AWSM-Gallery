package com.murban.awsm.home;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class HomeController
{
    @GetMapping("/")
    public String auth(Model model)
    {
        return "Home";
    }
}