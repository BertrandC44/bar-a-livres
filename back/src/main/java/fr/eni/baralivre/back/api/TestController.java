package fr.eni.baralivre.back.api;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.PostConstruct;

@RestController
@RequestMapping("/test")
@CrossOrigin(origins = {"http://localhost","http://localhost:4200"})
public class TestController {

    @PostConstruct
    public void init() {
        System.out.println(">>> TEST CONTROLLER CHARGE");
    }

    @GetMapping
    public String test() {

        System.out.println(">>> TEST CONTROLLER APPELE");

        return "OK";
    }
}