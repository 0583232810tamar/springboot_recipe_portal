package com.example.lessona.DTOs;

import com.example.lessona.entity.Ingredient;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.List;

public class RecipeDto {
    public String id;
    public String name;
    public String description;
    public String category;
    public String author;
    public List<Ingredient> ingredients;
    public String explanation;
    public String imageUrl;
}
