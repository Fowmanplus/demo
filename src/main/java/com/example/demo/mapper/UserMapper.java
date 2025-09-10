package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper extends BaseMapper<User>{
    @Select("select * from user where email = #{email} and password = #{password}")
    User findPerson(String email,String password);

    @Select("select * from user where email = #{email}")
    User findByEmail(String email);
}
