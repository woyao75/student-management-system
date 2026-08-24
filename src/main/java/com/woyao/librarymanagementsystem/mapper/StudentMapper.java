package com.woyao.librarymanagementsystem.mapper;

import com.woyao.librarymanagementsystem.pojo.Student;

import java.util.List;

public interface StudentMapper {
    List<Student> findAll();
    Student findById(String id);
    boolean existsById(String id);
    Student insert(Student student);
    Student update(Student student);
    void deleteById(String id);
}
