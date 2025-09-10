package com.example.demo.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.entity.Recipe;
import com.example.demo.mapper.RecipeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecipeServiceImpl extends ServiceImpl<RecipeMapper, Recipe> implements RecipeService{
    @Autowired
    RecipeMapper mapper;
    @Override
    public List<Recipe> getRecipesByBmi(double bmi) {
        List<Recipe> allRecipes = mapper.listall();

        Comparator<Recipe> comparator = Comparator.comparingDouble(recipe -> {
            try {
                return Double.parseDouble(recipe.getPower());
            } catch (NumberFormatException e) {
                return Double.MAX_VALUE;
            }
        });

        if (bmi < 18.5) {
            // 过轻，推荐热量高的菜谱，降序
            return allRecipes.stream()
                    .sorted(comparator.reversed())
                    .limit(8)
                    .collect(Collectors.toList());
        } else if (bmi >= 24) {
            // 超重，推荐低热量菜谱，升序
            return allRecipes.stream()
                    .sorted(comparator)
                    .limit(8)
                    .collect(Collectors.toList());
        } else {
            // 正常体重，随机8个
            Collections.shuffle(allRecipes);
            return allRecipes.stream()
                    .limit(8)
                    .collect(Collectors.toList());
        }
    }

}
