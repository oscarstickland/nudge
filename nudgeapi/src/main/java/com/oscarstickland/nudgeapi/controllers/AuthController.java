package com.oscarstickland.nudgeapi.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/auth")
public class AuthController {
    @PostMapping("/oauth/google")
    public String googleCallback() {
        return "Hello World";
    }
}
