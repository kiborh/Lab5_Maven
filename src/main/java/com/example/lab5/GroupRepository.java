package com.example.lab5;

import java.util.*;

public class GroupRepository extends GenericRepository<Group>{
    public GroupRepository(){
        super(Group::groupName);
    }

    public List<Group> sortByStudentCount(){
        return getAll().stream().sorted(Comparator.comparing(Group::studentsCount)).toList();
    }
}
