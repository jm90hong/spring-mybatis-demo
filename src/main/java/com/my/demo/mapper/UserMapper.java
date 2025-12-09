package com.my.demo.mapper;

import org.apache.ibatis.annotations.Mapper;
import com.my.demo.entity.User;



@Mapper
public interface UserMapper {
    
    User findByIdx(int idx);

    int insertUser(User user);

    User findUserById(String id);

    User findUserByNick(String nick);

    int updateUserAddress(User user);

    int deleteUser(int idx);

}
