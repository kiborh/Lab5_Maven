package com.example.lab5;

import org.junit.jupiter.api.*;
import java.util.*;

public class RepositoryTest {

    @Test
    void testStudentSort(){
        StudentRepository repo=new StudentRepository();
        repo.add(new Student("Alex",20,90));
        repo.add(new Student("Bob",21,70));

        Assertions.assertEquals("Bob", repo.sortByGrade().get(0).name());
    }

    @Test
    void testIdentitySearch(){
        StudentRepository repo=new StudentRepository();
        repo.add(new Student("Mary",19,80));
        Assertions.assertNotNull(repo.findByIdentity("Mary"));
    }
}
