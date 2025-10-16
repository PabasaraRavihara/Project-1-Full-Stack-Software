package com.example.SpringMongoProject.Controller;

import com.example.SpringMongoProject.Entity.Student;
import com.example.SpringMongoProject.Service.StudentServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    private StudentServices studentServices;

    @GetMapping("/")
    public String home() {
        return "Spring Boot + MongoDB is working!";
    }

    @PostMapping("/save")
    public String saveStudent(@RequestBody Student students) {
        studentServices.saveorUpdate(students);
        return students.get_id();
    }

    @GetMapping("/getall")
    public Iterable<Student> getStudents() {
        return studentServices.listAll();
    }

    @PutMapping("/edit/{id}")
    public Student update(@RequestBody Student student, @PathVariable("id") String _id) {
        student.set_id(_id);
        studentServices.saveorUpdate(student);
        return student;
    }

    @DeleteMapping("/delete/{id}")
    public void deleteStudent(@PathVariable("id") String _id) {
        studentServices.deleteStudent(_id);
    }

    @GetMapping("/search/{id}")
    public Student getStudents(@PathVariable("id") String studentid) {
        return studentServices.getStudentByID(studentid);
    }


}
