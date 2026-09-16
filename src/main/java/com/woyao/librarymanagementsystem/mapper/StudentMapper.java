package com.woyao.librarymanagementsystem.mapper;

import com.woyao.librarymanagementsystem.pojo.Student;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface StudentMapper {
    @Select("select id, name, age, grade, phone, email from student")
    List<Student> findAll();
    @Select("select id, name, age, grade, phone, email from student where id = #{id}")
    Student findById(@Param("id") String id);
    @Select("select count(*) > 0 from student where id =#{id}")
    boolean existsById(@Param("id") String id);
    @Insert("insert into student (id, name, age, grade, phone, email) values (#{id}, #{name}, #{age}, #{grade}, #{phone}, #{email}")
    int insert(Student student);
    @Update("update student set name = #{name}, age = #{age}, grade = #{grade}, phone = #{phone}, email = #{email} where id = #{id}")
    int update(Student student);
    @Delete("delete from student where id = #{id}")
    int deleteById(@Param("id") String id);
}
