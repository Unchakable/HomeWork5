package com.example.userService.controller;

import com.example.userService.model.dto.UserRequestDTO;
import com.example.userService.model.dto.UserResponseDTO;
import com.example.userService.service.UserProducerService;
import com.example.userService.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserProducerService userProducerService;

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody @Valid UserRequestDTO userDTO) {
        try {
            ResponseEntity<?> responseEntity = userService.createUser(userDTO);
            userProducerService.sendMassageCreateUser(userDTO.getEmail());
            return responseEntity;
        } catch (Exception e) {
            log.error("user creation error, name = {}", userDTO.getUserName());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUsersById(@PathVariable int id) {
        log.info("Get /api/users/{}", id);
        try {
            return ResponseEntity.ok(userService.getUserById(id));
        } catch (Exception e) {
            log.error("Error getting the user by id /api/users/{}", id);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e);
        }
    }

    @GetMapping
    public ResponseEntity<?> getAllUsers() {
        log.info("GET all users");
        try {
            return ResponseEntity.ok(userService.getAllUsers());
        } catch (Exception e) {
            log.error("Error getting all users");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable int id, @RequestBody @Valid UserRequestDTO userDTO) {
        log.info("PUT /api/users/{}", id);
        try {
            return userService.updateUser(id, userDTO);
        } catch (Exception e){
            log.error("Error updating user {}", id);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUserByID(@PathVariable int id) {
        log.info("DELETE /api/users/{}", id);
        try {
            String email = userService.getUserById(id).getEmail();
            ResponseEntity<?> responseEntity = userService.deleteUserById(id);
            userProducerService.sendMassageDeleteUser(email);
            return responseEntity;
        }catch (Exception e){
            log.error("Error deleting a user by id {}", id);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e);
        }
    }

    @DeleteMapping
    public ResponseEntity<?> deleteAllUsers() {
        log.info("DELETE all users");
        try {
            List<UserResponseDTO> userList = new ArrayList<>();
            userList = userService.getAllUsers();
            ResponseEntity<?> responseEntity = userService.deleteAllUsers();
            for (UserResponseDTO userResponseDTO : userList){
                userProducerService.sendMassageDeleteUser(userResponseDTO.getEmail());
            }
            return responseEntity;
        } catch (Exception e) {
            log.error("Error deleting all users");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e);
        }
    }
}
