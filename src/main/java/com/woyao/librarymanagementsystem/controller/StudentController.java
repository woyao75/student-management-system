package com.woyao.librarymanagementsystem.controller;

import com.woyao.librarymanagementsystem.pojo.Result;
import com.woyao.librarymanagementsystem.pojo.Student;
import com.woyao.librarymanagementsystem.service.StudentService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/students")
@Validated
public class StudentController{
    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @GetMapping
    public Result list(){
        log.info("查询所有学生");
        return Result.success(studentService.findAll());
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable @NotBlank(message = "Student id must not be blank") String id){
        Student student = studentService.getById(id);
        log.info("根据id查询学生,id={}",id);
        return student == null ? Result.error("student not found")
            : Result.success(student);
    }

    @PostMapping
    public Result add(@Valid @RequestBody Student student){
        log.info("新增学生，name={}, age={}, grade={}",
                student.getName(),
                student.getAge(),
                student.getGrade());
        return Result.success(studentService.add(student));
    }

    @PutMapping
    public Result update(@Valid @RequestBody Student student){
        log.info("开始修改,id={}",student.getId());
        Student update = studentService.update(student);
        return update == null ? Result.error("student not found") : Result.success(update);
    }

    @DeleteMapping
    public Result delete(@RequestParam @NotBlank(message = "Student id must not be blank") String id){
        if (studentService.getById(id) == null) return Result.error("student not found");
        studentService.deleteById(id);
        log.info("删除学生,id={}",id);
        log.warn("删除失败，学生不存在，id={}",id);
        return Result.success();
    }
}
