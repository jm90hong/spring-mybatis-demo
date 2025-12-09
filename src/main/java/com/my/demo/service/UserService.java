package com.my.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.my.demo.mapper.UserMapper;
import com.my.demo.entity.User;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;


    public int insertUser(User user) {
        return userMapper.insertUser(user);
    }

    public User findByIdx(int idx) {
        return userMapper.findByIdx(idx);
    }


    public User findUserById(String id) {
        return userMapper.findUserById(id);
    }

    public User findUserByNick(String nick) {
        return userMapper.findUserByNick(nick);
    }

    public int updateUserAddress(User user) {
        return userMapper.updateUserAddress(user);
    }


    public int deleteUser(int idx) {
        return userMapper.deleteUser(idx);
    }

}
