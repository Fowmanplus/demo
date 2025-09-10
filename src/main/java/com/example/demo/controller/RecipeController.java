package com.example.demo.controller;

import com.example.demo.entity.Recipe;
import com.example.demo.repository.HealthInfoRepository;
import com.example.demo.repository.RecipeRepository;
import com.example.demo.service.HealthInfoService;
import com.example.demo.service.RecipeService;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/recipes")
@CrossOrigin // 如果前后端分离，允许跨域访问
public class RecipeController {

    @Autowired
    private RecipeRepository recipeRepository;

    // 原有方法：查询全部菜谱
    @GetMapping
    public List<Recipe> getAllRecipes() {
        return recipeRepository.findAll();
    }

    // 新增方法：根据关键字模糊查询菜谱名
    @GetMapping("/search")
    public List<Recipe> searchRecipes(@RequestParam String keyword) {
        return recipeRepository.findByRecipeNameContainingIgnoreCase(keyword);
    }

    //轮播图查询菜谱
    @GetMapping("/{id}")
    public Recipe getRecipeById(@PathVariable String id) {
        return recipeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Recipe not found"));
    }

    //协同过滤
    @Autowired
    private RecipeService recipeService;

    @Autowired
    private HealthInfoRepository healthInfoRepository; // 用于查 BMI（你也可以用 Service）

    /**
     * 根据用户BMI获取推荐菜谱
     *
     * @param  当前登录用户信息，由Spring Security注入
     * @return 推荐的菜谱列表
     */
    @GetMapping("/recommend/{email}")
    public ResponseEntity<?> getRecommendedRecipes(@PathVariable String email) {
        try {
            if (email == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("未登录，请先登录");
            }

            //String email = principal.getName(); // Spring Security 默认返回用户名，这里是邮箱
            System.out.println("当前登录用户邮箱：" + email);

            Float bmi = getUserBmiByEmail(email);
            if (bmi == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("无法获取用户BMI信息");
            }

            List<Recipe> recommended = recipeService.getRecipesByBmi(bmi);
            return ResponseEntity.ok(recommended);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("服务器异常: " + e.getMessage());
        }
    }

    // 根据 Email 查询 BMI
    private Float getUserBmiByEmail(String email) {
        return healthInfoRepository.findBmiByEmail(email);
    }
}