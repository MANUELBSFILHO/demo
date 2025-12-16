package com.example.demo.controller;

import com.example.demo.dto.UserDto;
import com.example.demo.model.User;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users/create")
@RequiredArgsConstructor
public class CreateUserController {

    private final UserService userService = null;

    @PostMapping
    public ResponseEntity<UserDto> create(@RequestBody User request) {
        UserDto dto = userService.createUser(
                request.getNome(),
                request.getEmail(),
                request.getPassword()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }
}
