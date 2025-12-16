package com.example.demo.controller;

import com.example.demo.dto.UserDto;
import com.example.demo.model.User;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users/update")
@RequiredArgsConstructor
public class UpdateUserController {

    private final UserService userService;

    public UpdateUserController() {
        this.userService = null;
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto> update(
            @PathVariable Long id,
            @RequestBody User request
    ) {
        UserDto dto = userService.updateUser(
                id,
                request.getNome(),
                request.getEmail()
        );
        return ResponseEntity.ok(dto);
    }
}
