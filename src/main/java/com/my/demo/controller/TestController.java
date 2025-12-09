package com.my.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("api/test")
public class TestController {

    //body 나중에 db 연동 하고 난 후에



    //query parameter http://localhost:8080/api/test/find-item?name=값1&price=값2
    @GetMapping("find-item")
    @ResponseBody
    public String findItem(
        @RequestParam(value = "a") String name, 
        @RequestParam(value = "b") int price
    ) {
        return "item " + name + " price " + price;
    }

    //path variable
    @GetMapping("find-user/{name}")
    @ResponseBody
    public String findUser(@PathVariable String name) {
        return "hello " + name;
    }



    @GetMapping("hello")
    @ResponseBody
    public String hello() {
        return "hello 정민";
    }


}
