package com.example.lessona.entity;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.util.Objects;

@Data
@Entity
@Table(name = "ingredient_tbl")
public class Ingredient {
    @Id
    public String id;
    public String name;
    public String account;

    public Ingredient() {}
    public Ingredient(String id, String name, String account) {
        this.id = id;
        this.name = name;
        this.account = account;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Ingredient ingredient = (Ingredient) o;
        return Objects.equals(id, ingredient.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
