package com.example.lessona.repository;

import com.example.lessona.entity.Recipe;
import com.example.lessona.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
    // הסרנו את addRecipeToUser מכאן, נטפל בזה ב-Service/Controller
}
