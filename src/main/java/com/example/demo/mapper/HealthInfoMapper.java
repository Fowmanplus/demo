package com.example.demo.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface HealthInfoMapper {
    @Select("SELECT BMI FROM healthinfo WHERE Email = #{email}")
    Float selectBmiByEmail(@Param("email") String email);
}

