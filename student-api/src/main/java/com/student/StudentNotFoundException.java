package com.student;

public class StudentNotFoundException extends RuntimeException{

    public StudentNotFoundException(Long id){

        super("Student not found with the id: " + id);
    }
}
