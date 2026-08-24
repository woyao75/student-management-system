package com.woyao.librarymanagementsystem.mapper.impl;

import com.woyao.librarymanagementsystem.mapper.StudentMapper;
import com.woyao.librarymanagementsystem.pojo.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class StudentMapperImpl implements StudentMapper {

    private final ConcurrentMap<String,Student> studentMap = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(studentMap.values());
    }

    @Override
    public Student findById(String id) {
        return studentMap.get(id);
    }

    @Override
    public boolean existsById(String id) {
        return studentMap.containsKey(id);
    }

    @Override
    public Student insert(Student student) {
        student.setId(String.valueOf(sequence.incrementAndGet()));
        studentMap.put(student.getId(),student);
        return student;
    }

    @Override
    public Student update(Student student) {
        studentMap.put(student.getId(),student);
        return student;
    }

    @Override
    public void deleteById(String id) {
        studentMap.remove(id);
    }
}
