package com.example.lab5;

import java.util.*;

public class StudentRepository extends GenericRepository<Student>{
    public StudentRepository(){
        super(Student::name);
    }

    public List<Student> sortByGrade(){
        return getAll().stream().sorted(Comparator.comparing(Student::grade)).toList();
    }

    public List<Student> sortByAge(){
        return getAll().stream().sorted(Comparator.comparing(Student::age)).toList();
    }
}
