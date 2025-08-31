package com.turkcel.library.controller;

import com.turkcel.library.entity.Auth;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("/api/auth")
public class AuthController
{
    public static List<Auth> students = new ArrayList<>();

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public Auth add(@RequestBody Auth student){
        Random random = new Random();
        student.setId(random.nextInt(100));
        students.add(student);
        return student;
    }

    @PostMapping("/login")
    public String login(@RequestParam String name,@RequestParam String password){
        for (Auth student: students){
            if (student.getName().equals(name) &&
                    student.getPassword().equals(password)) {
                return "merhaba "+name;
            }

        }
        return "hatalı kullanıcı adı veya şifre";
    }

}
