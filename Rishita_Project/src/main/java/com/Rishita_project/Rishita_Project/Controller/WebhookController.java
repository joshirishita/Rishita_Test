package com.Rishita_project.Rishita_Project.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WebhookController {

    @GetMapping("/ping")
    public String ping() {
        return "App is running!";
    }
}
