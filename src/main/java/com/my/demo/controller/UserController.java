package com.my.demo.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import com.my.demo.service.UserService;
import com.my.demo.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.Map;
import java.util.HashMap;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("api/user")
public class UserController {

    @Autowired
    private UserService userService;


    @PostMapping("delete-user")
    public Map<String, Object> deleteUser(@RequestParam int idx) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("message", "");
        response.put("data", null);

        //유호성 검사
        if (idx <= 0) {
            response.put("message", "회원 번호를 입력해주세요");
            return response;
        }

        //회원 삭제
        int result = userService.deleteUser(idx);
        if (result > 0) {
            response.put("success", true);
            response.put("message", "회원 삭제가 완료되었습니다");
            response.put("data", null);
        } else {
            response.put("message", "회원 삭제에 실패했습니다");
        }

        return response;
    }


    @PostMapping("update-user-address")
    public Map<String, Object> updateUserAddress(@RequestBody User user) {
       
        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("message", "");
        response.put("data", null);

        //유호성 검사
        if (user.getAddress() == null || user.getAddress().isEmpty()) {
            response.put("message", "주소를 입력해주세요");
            return response;
        }

        //주소 업데이트
        int result = userService.updateUserAddress(user);
        if (result > 0) {
            response.put("success", true);
            response.put("message", "주소 업데이트가 완료되었습니다");
            response.put("data", user);
        } else {
            response.put("message", "주소 업데이트에 실패했습니다");
        }

        return response;
    }

    @GetMapping("find-user/{idx}")
    public User findUser(@PathVariable int idx) {
        return userService.findByIdx(idx);
    }


    @PostMapping("insert-user")
    public Map<String, Object> insertUser(@RequestBody User user) {

        //응답 객체 생성
        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("message", "");
        response.put("data", null);
        
        //유호성 검사
        if (user.getId() == null || user.getId().isEmpty()) {
            response.put("message", "아이디를 입력해주세요");
            return response;
        }
        if (user.getPw() == null || user.getPw().isEmpty()) {
            response.put("message", "비밀번호를 입력해주세요");
            return response;
        }
        if (user.getNick() == null || user.getNick().isEmpty()) {
            response.put("message", "닉네임을 입력해주세요");
            return response;
        }

        if (user.getAddress() == null || user.getAddress().isEmpty()) {
            response.put("message", "주소를 입력해주세요");
            return response;
        }


        //아이디 중복 검사
        User existingUser = userService.findUserById(user.getId());
        if (existingUser != null) {
            response.put("message", "이미 존재하는 아이디입니다");
            return response;
        }

        //닉네임 중복 검사
        existingUser = userService.findUserByNick(user.getNick());
        if (existingUser != null) {
            response.put("message", "이미 존재하는 닉네임입니다");
            return response;
        }

        //유효성 검사 통과 시 회원 가입 처리
        int result = userService.insertUser(user);
        if (result > 0) {
            response.put("success", true);
            response.put("message", "회원 가입이 완료되었습니다");
            response.put("data", user);
        } else {
            response.put("message", "회원 가입에 실패했습니다");
        }

        return response;
    }
}
