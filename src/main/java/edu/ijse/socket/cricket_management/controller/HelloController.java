package edu.ijse.socket.cricket_management.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@PreAuthorize("hashRole('ADMIN')")
@RestController
@RequestMapping("/hello")
public class HelloController {
    @GetMapping
    @PreAuthorize( "hasRole('USER') or hashRole('ADMIN')")
    public String hello1() {
        return "Hello World- User";
    }
}
