package com.example.studentprofiledemo.post;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class StudentController {
    @PostMapping("/students")//similar to @getmapping,here we use @postmapping
    public UserProfile addStudent(@RequestBody UserProfile student)//in postman,for post operation we put our code inside body so that here we use @RequestBody
    {
        return student;
    }
}

