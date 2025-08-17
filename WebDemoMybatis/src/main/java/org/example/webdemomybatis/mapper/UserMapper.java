package org.example.webdemomybatis.mapper;

import org.apache.ibatis.annotations.*;
import org.example.webdemomybatis.entity.User;

import java.util.List;

@Mapper //应用程序运行中, 会自动创建实现类对象(代理对象),并自动注入到IOC容器中 -bean
public interface UserMapper {

    // 查询所有用户
     List<User> findAll();
    //根据id删除 用户
     void deleteById(Integer id);
    //新增一个用户
     void addUser(User user);
    //根据id来更改用户信息
     void updateUser(User user);
    //根据id查询用户
     User findById(Integer id);
    //根据用户名和密码查询用户
    //基于官方骨架创建的springboot项目,可以省略@Param注解
     User findByUsernameAndPassword(@Param("username") String username, @Param("password") String password);
}
