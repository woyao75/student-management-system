package com.woyao.librarymanagementsystem.service;

import com.woyao.librarymanagementsystem.pojo.Student;

import java.util.List;

public interface StudentService {
    List<Student> findAll();
    Student getById(String id);
    Student add(Student student);
    Student update(Student student);
    void deleteById(String id);

}
