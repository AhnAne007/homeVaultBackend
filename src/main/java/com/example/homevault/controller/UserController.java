package com.example.homevault.controller;

import com.example.homevault.core.globals.PathConstants;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(PathConstants.TEST)
public class UserController {

    @PostMapping
    public ResponseEntity<String> postMethodTest() {
        return ResponseEntity.status(HttpStatus.CREATED).body("Post Called");
    }

    @GetMapping("")
    public ResponseEntity<String> getMethodTest() {
        return ResponseEntity.ok("Get Called");
    }

}
