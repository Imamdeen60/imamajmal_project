package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;

class User {
    String name;
    Integer age;

    User(String name, Integer age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    
}


@RestController
public class Usercontroller {
    
    @Autowired
    TestService testService;

    @GetMapping("/user-api")
    public ResponseEntity<?> get(@RequestParam String name, @RequestParam Integer age) {
        User user = new User(name, age);
        return ResponseEntity.ok(user);
    }

    @PostMapping("/user-api")
    public ResponseEntity<?> create(@RequestBody User user) {
        return ResponseEntity.ok(user);
    }

    @PutMapping("/user-api")
    public ResponseEntity<?> update() {
        return ResponseEntity.ok("update request method api response");
    }

    @DeleteMapping("/user-api")
    public ResponseEntity<?> delete() {
        return ResponseEntity.ok("delete request method api response");
    }
    
}
