package com.example.lessona.services;

import com.example.lessona.entity.Recipe;
import com.example.lessona.entity.User; // נדרש אם אתה משייך למשתמש
import com.example.lessona.repository.RecipeRepository;
import com.example.lessona.repository.UserRepository; // נדרש אם יש לך רפוזיטורי למשתמשים
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RecipeService {

    private final RecipeRepository recipeRepository;
    private final UserRepository userRepository; // הוסף רפוזיטורי למשתמשים

    @Autowired
    public RecipeService(RecipeRepository recipeRepository, UserRepository userRepository) {
        this.recipeRepository = recipeRepository;
        this.userRepository = userRepository; // יודא שיש לך את ה-UserRepository
    }

    // Retrieve all recipes
    public List<Recipe> getAllRecipes() {
        return recipeRepository.findAll();
    }

    // Create a new recipe
    public Recipe createRecipe(Recipe recipe) {
        return recipeRepository.save(recipe);
    }

    // Update an existing recipe
    public Recipe updateRecipe(Long id, Recipe recipeDetails) {
        Recipe existingRecipe = recipeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recipe not found for id: " + id));

        existingRecipe.setName(recipeDetails.getName());
        existingRecipe.setIngredients(recipeDetails.getIngredients());

        return recipeRepository.save(existingRecipe);
    }

    // Delete a recipe by ID
    public void deleteRecipe(Long id) {
        if (!recipeRepository.existsById(id)) {
            throw new RuntimeException("Recipe not found for id: " + id);
        }
        recipeRepository.deleteById(id);
    }

    // Assign a recipe to a user
    public void assignRecipeToUser(Long recipeId, Long userId) {
        Recipe recipe = recipeRepository.findById(recipeId)
                .orElseThrow(() -> new RuntimeException("Recipe not found for id: " + recipeId));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found for id: " + userId));
        // השייך את המתכון למשתמש (נניח שיש קשר ב-Recipe):
        recipeRepository.save(recipe);
    }
}