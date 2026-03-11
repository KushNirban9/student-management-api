package com.student.controller;


import com.student.StudentNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService{

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    //methods
    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id){
        return studentRepository.findById(id)
                .orElseThrow(()->new StudentNotFoundException(id));
    }

    public Student addStudent(Student student){
        return studentRepository.save(student);
    }
    public void deleteStudent(Long id){
        studentRepository.deleteById(id);
    }
    public Student updateStudent(Long id,Student updatedStudent){
        return studentRepository.findById(id)
                .map(existingStudent -> {
                    existingStudent.setName(updatedStudent.getName());
                    existingStudent.setEmail(updatedStudent.getEmail());
                    existingStudent.setCourse(updatedStudent.getCourse());
                    return studentRepository.save(existingStudent);
                })
                .orElse(null);
    }

    public Page<Student> getStudentsPaginated(int page,int size){
        Pageable pageable = PageRequest.of(page,size);
        return studentRepository.findAll(pageable);
    }

    public List<Student> searchByName(String name){
        return studentRepository.findByNameContainingIgnoreCase(name);
    }
}























// when only service and controller was made
/*
@Service
public class StudentService {

    //private List<Student> students = new ArrayList<>();

    /*public StudentService(){
        students.add(new Student(1L, "Rahul", "rahul@email.com", "Computer Science"));
        students.add(new Student(2L, "Priya", "priya@email.com", "Mathematics"));
        students.add(new Student(3L, "John", "john@email.com", "Physics"));
    }
    /*public List<Student> getAllStudents() {
        //List<Student> students = new ArrayList<>();

        //students.add(new Student(1L, "Rahul", "rahul@email.com", "Computer Science"));
        //students.add(new Student(2L, "Priya", "priya@email.com", "Mathematics"));
        //students.add(new Student(3L, "John", "john@email.com", "Physics"));
        return students;
    }

    public Student getStudentById(Long id){
        List<Student> students  = getAllStudents();

        for(Student s:students){
            if(s.getId().equals(id)){
                return s;
            }
        } return null;
    }

    public Student addStudent(Student student){
        students.add(student);
        return student;
    }

    public void deleteStudent(Long id){
        students.removeIf(student -> student.getId().equals(id));
    }


    public Student updateStudent(Long id,Student updatedStudent){
        for(int i=0;i<students.size();i++){
            if(students.get(i).getId().equals(id)){
                students.set(i,updatedStudent);
                return updatedStudent;
            }
        }return null;
    }

}*/


