package com.example.demo.controller;

import com.example.demo.entity.Recipe;
import com.example.demo.repository.RecipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminRecipeController {

    @Autowired
    private RecipeRepository recipeRepository;

    // 获取所有菜谱
    @GetMapping("/recipes")
    public List<Recipe> getAllRecipes() {
        return recipeRepository.findAll();
    }

    // 添加菜谱
    @PostMapping("/recipe")
    public ResponseEntity<?> addRecipe(@RequestBody Recipe newRecipe) {
        if (newRecipe.getRecipeName() == null || newRecipe.getRecipeName().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("菜谱名称不能为空");
        }
        Recipe saved = recipeRepository.save(newRecipe);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // 更新菜谱
    @PutMapping("/recipe/{id}")
    public ResponseEntity<?> updateRecipe(@PathVariable("id") String id, @RequestBody Recipe updatedRecipe) {
        return recipeRepository.findById(id).map(recipe -> {
            recipe.setRecipeName(updatedRecipe.getRecipeName());
            recipe.setIngredients(updatedRecipe.getIngredients());
            recipe.setCookingMethod(updatedRecipe.getCookingMethod());
            recipe.setPhotoURL(updatedRecipe.getPhotoURL());
            recipe.setPower(updatedRecipe.getPower());
            recipeRepository.save(recipe);
            return ResponseEntity.ok().build();
        }).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body("菜谱不存在"));
    }

    // 删除菜谱
    @DeleteMapping("/recipe/{id}")
    public ResponseEntity<?> deleteRecipe(@PathVariable("id") String id) {
        if (!recipeRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("菜谱不存在");
        }
        recipeRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
