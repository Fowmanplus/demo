package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "ingredient")
public class Ingredient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IngredientID")
    private Integer IngredientID; // 食材ID

    @Column(name = "IngredientName", nullable = false, length = 100)
    private String IngredientName; // 食材名称
}
