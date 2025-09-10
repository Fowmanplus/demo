package com.example.demo.repository;

import com.example.demo.entity.HealthInfo;
import com.example.demo.entity.User;
import org.apache.ibatis.annotations.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface HealthInfoRepository extends JpaRepository<HealthInfo, Integer> {

    // 根据Email查询健康信息
    @Query("SELECT h FROM HealthInfo h WHERE h.user.email = :email")
    Optional<HealthInfo> findByEmail(String email);

    /**
     * 根据用户查找健康信息
     * @param user 用户对象
     * @return 对应的健康信息对象
     */
    HealthInfo findByUser(User user);

    @Query("SELECT h.Bmi FROM HealthInfo h WHERE h.user.email = :email")
    Float findBmiByEmail(@Param("email") String email);

}
