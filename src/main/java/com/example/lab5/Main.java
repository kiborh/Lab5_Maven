package com.example.lab5;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
    private static final Logger log=LoggerFactory.getLogger(Main.class);

    public static void main(String[] args){
        log.info("Lab5 demo start");

        StudentRepository repo=new StudentRepository();
        repo.add(new Student("Alex",20,95.5));
        repo.add(new Student("Mary",19,88.0));
        repo.add(new Student("Bob",22,75.3));

        log.info("Sort by grade: {}", repo.sortByGrade());
        log.info("Sort by age: {}", repo.sortByAge());
        log.info("Sort by identity (desc): {}", repo.sortByIdentity("desc"));

        GroupRepository gRepo=new GroupRepository();
        gRepo.add(new Group("A1",30));
        gRepo.add(new Group("B2",25));
        gRepo.add(new Group("A2",40));

        log.info("Groups by count: {}", gRepo.sortByStudentCount());
    }
}
