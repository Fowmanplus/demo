package com.example.demo.mapper;

import com.example.demo.entity.Administrator;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface AdministratorMapper {

    /**
     * 根据账号和密码查询管理员（用于登录）
     */
    @Select("SELECT * FROM administrator WHERE ManageSno = #{manageSno} AND ManagePassword = #{managePassword}")
    Administrator login(Integer manageSno, Integer managePassword);

    /**
     * 根据账号查询管理员（用于判断是否已存在）
     */
    @Select("SELECT * FROM administrator WHERE ManageSno = #{manageSno}")
    Administrator findBySno(Integer manageSno);

    /**
     * 插入新管理员。useGeneratedKeys=true 表示插入后会回写主键到 manageID。
     */
    @Insert("INSERT INTO administrator(ManageSno, ManagePassword) VALUES(#{manageSno}, #{managePassword})")
    @Options(useGeneratedKeys = true, keyProperty = "manageID")
    int insert(Administrator admin);
}
