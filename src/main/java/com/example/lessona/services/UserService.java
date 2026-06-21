package com.example.lessona.services;
import com.example.lessona.entity.Recipe;
import com.example.lessona.entity.User;
import com.example.lessona.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    /**
     * מוצא משתמש לפי כתובת האימייל שלו
     */
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    /**
     * מוצא משתמש לפי ה-ID שלו
     */
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    /**
     * מוסיף מתכון למשתמש קיים בצורה בטוחה ותקינה
     */
    @Transactional // מבטיח שהשינויים יישמרו בבסיס הנתונים בסוף הפעולה
    public void addRecipeToUser(Long userId, Recipe recipe) {
        // 1. שליפת המשתמש מתוך ה-DB, ואם הוא לא קיים - זריקת שגיאה
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        // 2. הוספת המתכון לאוסף המתכונים של המשתמש
        // (בהנחה שיש לך שדה בשם recipes בתוך מחלקת User עם getter מתאים)
        user.getRecipes().add(recipe);

        // 3. שמירת המשתמש המעודכן חזרה ל-DB (בגלל @Transactional זה קורה גם אוטומטית, אבל בטוח יותר לכתוב)
        userRepository.save(user);
    }
    /**
     * מחזיר את כל המשתמשים בבסיס הנתונים
     */
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}