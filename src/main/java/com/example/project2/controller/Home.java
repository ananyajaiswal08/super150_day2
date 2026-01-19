package com.example.project2.controller;
import java.util.*;
import com.example.project2.model.Student_Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Home {
    @GetMapping("about")
    public List<Student_Model> getStudent(){
        List<Student_Model> std=new ArrayList<>();
        std.add(new Student_Model(1,"ananya","ananya@gmail.com"));
        std.add(new Student_Model(2,"anantika","anantika@gmail.com"));
        std.add(new Student_Model(3,"khushi","khushi@gmail.com"));
        std.add(new Student_Model(4,"sampada","sampada@gmail.com"));
        std.add(new Student_Model(5,"pavitra","pavitra@gmail.com"));
        return std;

    }
}
