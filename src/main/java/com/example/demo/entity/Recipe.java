package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "recipe")
public class Recipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "RecipeID")
    private Integer recipeID; // 菜谱ID

    @Column(name = "RecipeName", nullable = false, length = 255)
    private String recipeName; // 菜谱名称

    @Column(name = "Ingredients", columnDefinition = "TEXT")
    private String ingredients; // 所需食材（文本）

    @Column(name = "CookingMethod", columnDefinition = "TEXT")
    private String cookingMethod; // 烹饪方法

    @Column(name = "PhotoURL", length = 255)
    private String photoURL; // 图片 URL

    @Column(name = "Power", length = 255)
    private String power; // 菜谱能量
}
