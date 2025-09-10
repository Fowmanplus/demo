package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "user")
public class User {

    @Id
    @Column(name = "Email", nullable = false, length = 100)
    private String email; // 用户Email，作为主键

    @Column(name = "Password", nullable = false, length = 100)
    private String password; // 用户密码

    @Column(name = "Sex", nullable = false, length = 10, columnDefinition = "varchar(10) default 'boy'")
    private String sex = "boy"; // 性别，默认值为 "boy"

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEat() {
        return eat;
    }

    public void setEat(String eat) {
        this.eat = eat;
    }

    public HealthInfo getHealthInfo() {
        return healthInfo;
    }

    public void setHealthInfo(HealthInfo healthInfo) {
        this.healthInfo = healthInfo;
    }

    @Column(name = "Age", nullable = false, columnDefinition = "int default 20")
    private int age = 20; // 年龄，默认值为 20

    @Column(name = "Eat", nullable = false, length = 20, columnDefinition = "varchar(20) default 'normal'")
    private String eat = "normal"; // 饮食类型，默认值为 "normal"

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore // 避免序列化时无限嵌套
    private HealthInfo healthInfo; // 关联的健康信息
}
