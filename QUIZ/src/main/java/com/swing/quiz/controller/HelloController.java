package com.swing.quiz.controller;

import com.swing.quiz.model.SimpleUser;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class HelloController {
    @RequestMapping("/hello")
    public String hello(){
        System.out.println("hello world");
        return "hello world";
    }

    @RequestMapping("/simpleParam")
    public String getParam(String name,Integer age){
        System.out.println(name+":"+age);
        return "ok";
    }

    @RequestMapping("/simpleUser")
    public String getUser(SimpleUser user){
        System.out.println(user);
        SimpleUser simpleUser=new SimpleUser();
        simpleUser.setAge(user.getAge()+10);
        simpleUser.setName(user.getName());
        return simpleUser.toString();
    }
}
