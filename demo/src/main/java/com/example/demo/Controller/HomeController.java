package com.example.demo.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
 import org.springframework.web.bind.annotation.RestController;

@RestController 
public class HomeController {
@GetMapping("/welcome")
public String welcome(@RequestParam String name) {
    return new String("Welcome " + name + " to Spring Boot");
}


}
