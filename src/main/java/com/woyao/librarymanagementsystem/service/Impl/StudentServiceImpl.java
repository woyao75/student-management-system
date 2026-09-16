package com.woyao.librarymanagementsystem.service.Impl;

import com.woyao.librarymanagementsystem.mapper.StudentMapper;
import com.woyao.librarymanagementsystem.pojo.Student;
import com.woyao.librarymanagementsystem.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentMapper studentMapper;

    public StudentServiceImpl(StudentMapper studentMapper){
        this.studentMapper = studentMapper;
    }

    @Override
    public List<Student> findAll() {
        return studentMapper.findAll();
    }

    @Override
    public Student getById(String id) {
        return studentMapper.findById(id);
    }

    @Override
    public Student add(Student student) {
        int rows = studentMapper.insert(student);
        return rows == 1 ? student : null;
    }

    @Override
    public Student update(Student student) {
        int rows = studentMapper.update(student);
        return rows == 1 ? student : null;
    }

    @Override
    public void deleteById(String id) {
        studentMapper.deleteById(id);
    }
}
