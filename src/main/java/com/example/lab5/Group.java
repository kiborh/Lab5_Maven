package com.example.lab5;

public record Group(String groupName, int studentsCount) implements Comparable<Group>{
    @Override public int compareTo(Group o){ return this.groupName.compareTo(o.groupName); }
}
