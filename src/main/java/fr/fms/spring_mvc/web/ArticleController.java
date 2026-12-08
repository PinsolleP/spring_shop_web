package fr.fms.spring_mvc.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ArticleController {

    @GetMapping("/home")
    public String home(){
        return "articles";
    }
}
