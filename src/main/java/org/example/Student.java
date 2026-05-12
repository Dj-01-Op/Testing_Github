package org.example;

import lombok.Getter;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
@Getter
public class Student{
    String name;
    public static void main(String[] args) {
    Student student = new Student();
    String name = student.name;
        System.out.println(name);
    }
}