package com.example.grpc.controller;

import com.example.grpc.client.GreetingClient;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/greet")
public class GreetingController {

    @Autowired
    private GreetingClient greetingClient;

    @GetMapping("/{name}")
    public String greet(@PathVariable String name, HttpServletRequest httpServletRequest) {
        return greetingClient.sendGreeting(name, httpServletRequest);
    }

    @GetMapping("/personalized")
    public String greetPersonalized(
            @RequestParam String firstName,
            @RequestParam String lastName,
            @RequestParam(defaultValue = "") String title,
            HttpServletRequest httpServletRequest) {
        return greetingClient.sendPersonalizedGreeting(firstName, lastName, title, httpServletRequest);
    }
}
