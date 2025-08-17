package org.example.webdemomybatis;

import org.example.webdemomybatis.entity.User;
import org.example.webdemomybatis.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class WebDemoMybatisApplicationTests {
    @Autowired
    private UserMapper userMapper;
   //测试UserMapper
    @Test
    void findAllTest() {
        List<User> userList = userMapper.findAll();
        userList.forEach(System.out::println);
        }
        @Test
        void deleteByIdTest() {
        userMapper.deleteById(6);
        System.out.println("删除成功");
        userMapper.findAll().forEach(System.out::println);
        }
        @Test
        void addUserTest() {
        User user = new User();
        user.setUsername("zhangsan");
        user.setPassword("123456");
        user.setName("张三");
        user.setAge(54);
        userMapper.addUser(user);
        System.out.println("添加成功");
        userMapper.findAll().forEach(System.out::println);
        }
        @Test
        void updateUserTest() {
        User user = userMapper.findById(8);
        user.setName("张叁");
        userMapper.updateUser(user);

        }
        @Test
        void findByUsernameAndPasswordTest() {
        User user = userMapper.findByUsernameAndPassword("wangzhaojun", "123456");
        //判断user是否为空
            if (user != null) {
                System.out.println("查询成功");
            }
            else {
                System.out.println("用户名或密码错误");
            }
        }
    }

