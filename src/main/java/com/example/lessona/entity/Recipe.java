package com.example.lessona.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
import java.util.Objects;
import com. example. lessona. entity.Ingredient;

@Data
@Entity
@Table(name = "recipe_tbl")
public class Recipe
{
    @Id
    public String id;
    public String name;
    public String description;
    public String category;
    public String author;
    @OneToMany(fetch = FetchType.EAGER)
    public List<Ingredient> ingredients;
    public String explanation;
    public String imageUrl;
    public Recipe(){}

    public Recipe(String id, String name, String description, String category, String author, List<Ingredient> ingredients, String explanation, String imageUrl){
        this.id = id;
        this.name = name;
        this.description = description;
        this.category = category;
        this.author = author;
        this.ingredients = ingredients;
        this.explanation = explanation;
        this.imageUrl = imageUrl;
    }
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Recipe recipe = (Recipe) o;
        return Objects.equals(id, recipe.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
