package com.murban.awsm.picture;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;



@Controller
public class PictureController
{
    @GetMapping("/pictures")
    public String pictures(Model model)
    {
        return "Pictures";
    }
}