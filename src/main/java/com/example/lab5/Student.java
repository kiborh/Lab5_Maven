package com.example.lab5;

public record Student(String name, int age, double grade) implements Comparable<Student>{
    @Override public int compareTo(Student o){ return this.name.compareTo(o.name); }
}
