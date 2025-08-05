package com.recipe.controller;

import com.recipe.model.Recipe;
import com.recipe.service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recipes")
@CrossOrigin(origins = "http://localhost:3000")
public class RecipeController {

    @Autowired
    private RecipeService recipeService;

    @GetMapping
    public List<Recipe> getAllRecipes() {
        return recipeService.getAllRecipes();
    }

    @GetMapping("/{id}")
    public Recipe getRecipeById(@PathVariable Long id) {
        return recipeService.getRecipeById(id);
    }

    @PostMapping
    public Recipe addRecipe(@RequestBody Recipe recipe) {
        return recipeService.addRecipe(recipe);
    }

    @DeleteMapping("/{id}")
    public void deleteRecipe(@PathVariable Long id) {
        recipeService.deleteRecipe(id);
    }

    @GetMapping("/recommend")
    public List<Recipe> recommendRecipes(
            @RequestParam String cuisine,
            @RequestParam String dietaryRestrictions) {
        return recipeService.recommendRecipes(cuisine, dietaryRestrictions);
    }

    @GetMapping("/search") // NEW
    public List<Recipe> searchRecipes(@RequestParam String title) {
        return recipeService.searchByTitle(title);
    }
}
