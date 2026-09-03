package com.woyao.librarymanagementsystem.pojo;

import jakarta.validation.constraints.*;

import java.io.Serializable;

public class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;

    @NotBlank(message = "Name must not be blank")
    @Size(max = 50, message = "Name must be exceed 50 characters")
    private String name;

    @NotNull(message = "Age must not be null")
    @Min(value =  1,message = "Age must be greater than 0")
    @Max(value = 120, message = "Age must not exceed 120")
    private Integer age;

    @NotBlank(message = "Grade must not be blank")
    @Size(max = 30,message = "Grade must not exceed 30 characters")
    private String grade;

    @NotBlank(message = "Phone must not be blank")
    // @Pattern用于正则表达式验证，通过定义复杂的字符串格式规则
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "Phone format is invaild")
    // "^" -> 起始锚点，匹配字符串开头;
    // "1" -> 数字一，电话号必须以1开头;
    // "[3-9]" -> 3到9之间的任意一个数字，第二位必须是3-9之一;
    // "\\d" -> 任意数字，等价于[0-9];
    // "{9}" -> 重复九次，前面的`\\d`要出现恰好9次;
    // "$" -> 结束锚点，匹配字符串的结尾.
    private String phone;

    @Email(message = "Email format is invalid")
    @Size(max = 100,message = "Email must not exceed 100 characters")
    private String email;

    public Student(){}

    public Student(String id, String name, Integer age, String grade, String phone, String email) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.grade = grade;
        this.phone = phone;
        this.email = email;
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }
    public void setAge(Integer age) {
        this.age = age;
    }

    public String getGrade() {
        return grade;
    }
    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}
