package com.aryan.DemorestController;


import com.aryan.DemorestController.entity.Student;
import com.aryan.DemorestController.entity.StudentErrorResponse;
import com.aryan.DemorestController.entity.StudentNotFoundException;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class DemoController {

    private List<Student> l;

    @PostConstruct
    public void loadData(){
         l=new ArrayList<>();
        l.add(new Student("aryan","siwach"));
        l.add(new Student("john","doe"));
    }

    @GetMapping("/students")
    public List<Student> getStudent(){
         return l;
    }

    @GetMapping("/students/{studentId}")
    public Student getStudents(@PathVariable  int studentId){
        if(l.size()<=studentId || studentId<0){
              throw new StudentNotFoundException("studentNotFound"+studentId);
        }
          return l.get(studentId);
    }



}
