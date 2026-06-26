package com.example.usermanager.users;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UsersController {

    private final UserRepository userRepository;

    public UsersController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public ResponseEntity<List<GetUsersResponse>> getUsers() {
        List<GetUsersResponse> users = userRepository.findAll()
            .stream()
            .map(GetUsersResponse::from)
            .toList();

        return ResponseEntity.ok(users);
    }

    @PostMapping
    public ResponseEntity<CreateUsersResponse> createUsers(@Valid @RequestBody CreateUsersRequest request) {
        List<User> savedUsers = request.users.stream()
            .map(u -> new User(u.firstName, u.lastName, u.phoneNumber))
            .map(userRepository::save)
            .toList();

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(new CreateUsersResponse(savedUsers.stream().map(GetUsersResponse::from).toList()));
    }
}
