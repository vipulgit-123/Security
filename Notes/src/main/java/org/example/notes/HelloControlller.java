package org.example.notes;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloControlller {

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello World!";
    }

    @GetMapping("/hi")
    public String sayHi() {
        return "Hii Vipul!";
    }

    @GetMapping("/contact")
    public String sayContact() {
        return "Contacts!";
    }
}
