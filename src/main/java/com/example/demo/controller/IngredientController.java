package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

@RestController
@RequestMapping("/ingredient")
public class IngredientController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private static final Logger logger = Logger.getLogger(IngredientController.class.getName());

    @GetMapping("/search")
    public List<Map<String, Object>> searchByName(@RequestParam String name) {
        String sql = "SELECT DISTINCT r.RecipeName, r.CookingMethod, r.NutritionInfo, " +
                "GROUP_CONCAT(i.IngredientName SEPARATOR ', ') AS Ingredients " +
                "FROM recipe r " +
                "JOIN recipe_ingredient ri ON r.RecipeID = ri.RecipeID " +
                "JOIN ingredient i ON i.IngredientID = ri.IngredientID " +
                "WHERE r.RecipeName LIKE ? " +
                "GROUP BY r.RecipeName, r.CookingMethod, r.NutritionInfo";

        List<Map<String, Object>> results = jdbcTemplate.queryForList(sql, "%" + name + "%");

        if (results.isEmpty()) {
            return List.of(Map.of("error", "未找到相关菜谱"));
        }

        return results;
    }

}
