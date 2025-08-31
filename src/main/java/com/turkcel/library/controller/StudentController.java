package com.turkcel.library.controller;
import com.turkcel.library.entity.Auth;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController
{
    public static List<Auth> students = new ArrayList<>();

    // 1-öğrencileri listele
    @GetMapping
    public List<Auth> getAll(){
        return AuthController.students;
    }

    // 2. id ye göre öğrenci getir
    @GetMapping("/{id}")
    public Auth getById(@PathVariable int id){
        return AuthController.students.stream()
                .filter(students->students.getId()==id).findFirst()
                .orElse(null);
    }

    // 3- id ye göre öğrenci bilgileri güncelleme
    @PatchMapping("/{id}")
    public Auth update(@PathVariable int id, @RequestBody Auth updateStudent){
        for (Auth s: AuthController.students){
            if (s.getId()==id){
                if (s.getName() != null) s.setName(updateStudent.getName());
                if (s.getLastName() != null) s.setLastName(updateStudent.getLastName());
                if (s.getPassword() != null) s.setPassword(updateStudent.getPassword());
                return s;
            }
        }
        return null;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id){
        AuthController.students.removeIf(s -> s.getId()==id);

    }
}
