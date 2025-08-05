package com.recipe.repository;

import com.recipe.model.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RecipeRepository extends JpaRepository<Recipe, Long> {
    List<Recipe> findByCuisine(String cuisine);
    List<Recipe> findByDietaryRestrictions(String dietaryRestrictions);
    List<Recipe> findByCuisineAndDietaryRestrictions(String cuisine, String dietaryRestrictions);
    List<Recipe> findByTitleContainingIgnoreCase(String title); // NEW
}
