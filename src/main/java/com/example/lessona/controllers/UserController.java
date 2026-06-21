package com.example.lessona.controllers;

import com.example.lessona.entity.Recipe;
import com.example.lessona.entity.User;
import com.example.lessona.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * שליפת משתמש לפי כתובת האימייל שלו
     * נתיב לדוגמה: GET http://localhost:8080/api/users/by-email?email=test@example.com
     */
    @GetMapping("/by-email")
    public ResponseEntity<User> getUserByEmail(@RequestParam String email) {
        User user = userService.getUserByEmail(email);
        if (user != null) {
            return ResponseEntity.ok(user);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * הוספת מתכון למשתמש ספציפי
     * נתיב לדוגמה: POST http://localhost:8080/api/users/1/recipes
     * בגוף הבקשה (Body) יש לשלוח את ה-JSON של ה-Recipe
     */
    @PostMapping("/{userId}/recipes")
    public ResponseEntity<String> addRecipeToUser(
            @PathVariable Long userId,
            @RequestBody Recipe recipe) {
        try {
            userService.addRecipeToUser(userId, recipe);
            return ResponseEntity.ok("Recipe added successfully to user with ID: " + userId);
        } catch (RuntimeException e) {
            // במקרה שהמשתמש לא נמצא (השגיאה שזרקנו ב-Service)
            return ResponseEntity.status(404).body(e.getMessage());
        } catch (Exception e) {
            // לכל שגיאה כללית אחרת
            return ResponseEntity.internalServerError().body("An error occurred: " + e.getMessage());
        }
    }
    /**
     * שליפת כל המשתמשים הקיימים
     * נתיב: GET http://localhost:8080/api/users
     */
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }
}