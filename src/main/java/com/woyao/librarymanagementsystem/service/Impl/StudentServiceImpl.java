package com.woyao.librarymanagementsystem.service.Impl;

import com.woyao.librarymanagementsystem.mapper.StudentMapper;
import com.woyao.librarymanagementsystem.mapper.impl.StudentMapperImpl;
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
        return studentMapper.insert(student);
    }

    @Override
    public Student update(Student student) {
        return studentMapper.existsById(student.getId())
                ? studentMapper.update(student) : null;
    }

    @Override
    public void deleteById(String id) {
        studentMapper.deleteById(id);
    }
}
