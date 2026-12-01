package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping ("/college")
public class CollegeController {

    @GetMapping("/college")
    public String college(){
        return "mother theresa institute of engineering and technology";
    }
    @GetMapping ("/department")
    public String department(){
        return "computer science and engineering";
    }
    @GetMapping("/course")
    public String course(){
        return "B-tech computer science and enginerring";
    }

}
