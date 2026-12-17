package com.nexomega.controller;

import com.nexomega.dto.PublicUserResponse;
import com.nexomega.user.User;
import com.nexomega.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/{id}")
    public ResponseEntity<PublicUserResponse> getUserById(
            @PathVariable Long id
    ) {
        User user = userService.getUserById(id);

        PublicUserResponse response = new PublicUserResponse(
                user.getId(),
                user.getUsername(),
                user.getRole(),
                user.getCreatedAt()
        );

        return ResponseEntity.ok(response);
    }
}