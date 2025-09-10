package com.example.demo.dto;

/**
 * 用于向前端返回的用户信息 DTO
 */
public class UserInfoDTO {
    private String email;   // 用户的 Email
    private String sex;     // 性别
    private Float height;   // 身高 (cm)
    private Float weight;   // 体重 (kg)
    private Float bmi;      // BMI
    private String eat;     // 饮食类型

    public UserInfoDTO() {
    }

    public UserInfoDTO(String email, String sex, Float height, Float weight, Float bmi, String eat) {
        this.email = email;
        this.sex = sex;
        this.height = height;
        this.weight = weight;
        this.bmi = bmi;
        this.eat = eat;
    }

    // ===== Getter & Setter =====

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getSex() {
        return sex;
    }
    public void setSex(String sex) {
        this.sex = sex;
    }

    public Float getHeight() {
        return height;
    }
    public void setHeight(Float height) {
        this.height = height;
    }

    public Float getWeight() {
        return weight;
    }
    public void setWeight(Float weight) {
        this.weight = weight;
    }

    public Float getBmi() {
        return bmi;
    }
    public void setBmi(Float bmi) {
        this.bmi = bmi;
    }

    public String getEat() {
        return eat;
    }
    public void setEat(String eat) {
        this.eat = eat;
    }
}
