package com.codemonk.ecom_application.controller;

import com.codemonk.ecom_application.dto.UserRequest;
import com.codemonk.ecom_application.dto.UserResponse;
import com.codemonk.ecom_application.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // #2 type Implementation ResponseEntity
    @GetMapping("/api/users")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return new ResponseEntity<>(userService.fetchAllUser(), HttpStatus.OK);
    }

    // #2 type Implementation ResponseEntity
    @GetMapping("api/users/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable Long id) {
//        User user =  userService.fetchUser(id);
//        if (user == null){
//            return ResponseEntity.notFound().build();
//        }
//
//        return ResponseEntity.ok(user);

        return userService.fetchUser(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }


    @PostMapping("/api/users")
    public String createUser(@RequestBody UserRequest user) {
        userService.addUser(user);
        return "User Added Successfully..!";
    }

    @PostMapping("/api/users/bulk")
    public ResponseEntity<String> addMultiUser(@RequestBody List<UserRequest> listUsers) {
        userService.addMultiUser(listUsers);
        return ResponseEntity.status(HttpStatus.CREATED).body("Users Added Successfully!");
    }

    @PutMapping("api/users/{id}")
    public ResponseEntity<String> updateUser(@PathVariable Long id, @RequestBody UserRequest updatedUser) {

        boolean updated = userService.updateUser(id, updatedUser);

        if (updated) {
            return ResponseEntity.ok("User Updated Successfully!");
        }
        return ResponseEntity.notFound().build();
    }


    @DeleteMapping("api/users/{id}")
    public String deleteUser(@PathVariable Long id) {
        return userService.deleteUser(id);
    }
}
