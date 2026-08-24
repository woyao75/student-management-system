package com.woyao.librarymanagementsystem.controller;

import com.woyao.librarymanagementsystem.pojo.Result;
import com.woyao.librarymanagementsystem.pojo.Student;
import com.woyao.librarymanagementsystem.service.StudentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController{
    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @GetMapping
    public Result list(){
        return Result.success(studentService.findAll());
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable String id){
        Student student = studentService.getById(id);
        return student == null ? Result.error("student not found")
            : Result.success(student);
    }

    @PostMapping
    public Result add(@RequestBody Student student){
        return Result.success(studentService.add(student));
    }

    @PutMapping
    public Result update(@RequestBody Student student){
        Student update = studentService.update(student);
        return update == null ? Result.error("student not found") : Result.success(update);
    }

    @DeleteMapping
    public Result delete(@RequestParam String id){
        if (studentService.getById(id) == null) return Result.error("student not found");
        studentService.deleteById(id);
        return Result.success();
    }
}
