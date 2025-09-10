package com.example.demo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.entity.Recipe;

import java.util.List;

public interface RecipeService extends IService<Recipe> {
    List<Recipe> getRecipesByBmi(double bmi);
}
