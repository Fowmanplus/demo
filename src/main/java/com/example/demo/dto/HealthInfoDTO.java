package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;


public class HealthInfoDTO {
    private String email;     // 用户邮箱
    private Integer healthID;
    private Float weight;
    private Float height;
    private String sex;
    private Integer age;
    private String eat;


    public HealthInfoDTO(Integer healthID, Float weight, Float height, String sex, Integer age, String eat) {
        this.healthID = healthID;
        this.weight = weight;
        this.height = height;
        this.sex = sex;
        this.age = age;
        this.eat = eat;
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    // Getters and Setters
    public Integer getHealthID() {
        return healthID;
    }

    public void setHealthID(Integer healthID) {
        this.healthID = healthID;
    }

    public Float getWeight() {
        return weight;
    }

    public void setWeight(Float weight) {
        this.weight = weight;
    }

    public Float getHeight() {
        return height;
    }

    public void setHeight(Float height) {
        this.height = height;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getEat() {
        return eat;
    }

    public void setEat(String eat) {
        this.eat = eat;
    }
}
