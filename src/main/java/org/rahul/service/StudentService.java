package org.rahul.service;

import org.rahul.Controller.Student;
import org.rahul.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    public StudentRepo getStudentRepo() {
        return studentRepo;
    }
    @Autowired
    public void setStudentRepo(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    private StudentRepo studentRepo;

    public void addStudent(Student student) {
        studentRepo.save(student);
    }
    public List<Student> getStudents() {
        return studentRepo.getAll();
    }
}
