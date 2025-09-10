package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "healthinfo")
public class HealthInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "HealthID")
    private Integer healthID; // 健康信息ID

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Email", referencedColumnName = "Email")
    @JsonBackReference // 避免序列化时循环引用
    private User user; // 关联的用户，以Email作为外键

    @Column(name = "Weight", nullable = false)
    private Float weight; // 体重

    @Column(name = "Height", nullable = false)
    private Float height; // 身高

    @Column(name = "BMI")
    private Float Bmi;

    public Integer getHealthID() {
        return healthID;
    }

    public void setHealthID(Integer healthID) {
        this.healthID = healthID;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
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

    public Float getBmi() {
        return Bmi;
    }

    public void setBmi(Float Bmi) {
        this.Bmi = Bmi;
    }

}
