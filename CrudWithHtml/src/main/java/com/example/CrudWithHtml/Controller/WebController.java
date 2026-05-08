package com.example.CrudWithHtml.Controller;


import org.springframework.stereotype.Controller; // Change this
import org.springframework.ui.Model;             // Add this
import org.springframework.web.bind.annotation.GetMapping;


import com.example.CrudWithHtml.Services.HtmlServices;

@Controller // 1. Use @Controller, not @RestController
public class WebController {

    private final HtmlServices htmlservice;

    public WebController(HtmlServices htmlservice) {
        this.htmlservice = htmlservice;
    }

    @GetMapping("/Webtasks")
    public String getAllTasks(Model model) {
        // 2. Fetch the data from your service
        model.addAttribute("tasks", htmlservice.getAllHtmls());
        
        // 3. Return the name of the HTML file (without the .html extension)
        return "task"; 
    }
   
}
