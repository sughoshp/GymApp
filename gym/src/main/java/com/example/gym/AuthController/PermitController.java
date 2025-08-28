package com.example.gym.AuthController;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/noauth")
public class PermitController {


    @GetMapping("/permit")
    public String getPermit() {
        return "Permit granted!";
    }

    @GetMapping("/protected")
    public String getProtected() {
        return "Protected resource accessed!";
    }
}
