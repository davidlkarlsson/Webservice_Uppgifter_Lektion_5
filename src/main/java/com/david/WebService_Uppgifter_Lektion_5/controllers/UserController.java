package com.david.WebService_Uppgifter_Lektion_5.controllers;

import com.david.WebService_Uppgifter_Lektion_5.models.CustomUser;
import com.david.WebService_Uppgifter_Lektion_5.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/getall")
    public List<CustomUser> getCustomUsers() {

        return userService.getCustomUsers();
    }


    @GetMapping("/{id}")
    public ResponseEntity<Object> getCustomUserById(@PathVariable int id) {

        CustomUser user = userService.getCustomUserById(id);

        if (user != null) {
            return ResponseEntity.ok(user);
        }
        else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User with ID " + id + " was not found");
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Object> deleteCustomUserById(@PathVariable int id) {

        CustomUser user = userService.getCustomUserById(id);

        boolean wasDeleted = userService.deleteUserById(id);

        if (wasDeleted) {

            return ResponseEntity.ok(user + " was deleted successfully");
        }
        else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User with ID " + id + " was not found");
        }
    }
}
