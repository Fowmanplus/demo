package com.example.demo.repository;

import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    /**
     * 根据邮箱查找用户
     * @param email 用户邮箱
     * @return 对应的用户对象
     */
    User findByEmail(String email);
}
