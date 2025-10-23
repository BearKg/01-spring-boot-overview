package com.huyhuynh.springboot.demo.myapp.rest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FunRestController {

//    inject properties
    @Value("${coach.name}")
    private String coachName;

    @Value("${team.name}")
    private String teamName;

    @GetMapping("/")
    public String sayHello() {
        return "Hello World";
    }

    // expose new route
    @GetMapping("/workout")
    public String getDailyWorkout() {
        return "Run a 5K!";
    }

    @GetMapping("/fortune")
    public String getDailyFortune() {
        return "Have a lucky day!";
    }

    @GetMapping("/team-info")
    public String getTeamInfo() {
        return "Coach: "+coachName+"\nTeam: "+teamName;
    }
}
