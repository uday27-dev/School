package com.example.school.service;

import com.example.school.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import java.util.*;
import com.example.school.model.Student;
import com.example.school.model.StudentRowMapper;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@Service
public class StudentH2Service implements StudentRepository{

    @Autowired
    private JdbcTemplate db;

    @Override
    public ArrayList<Student> getStudents(){
        List<Student> studentList = db.query("select * from STUDENT", new StudentRowMapper());
        ArrayList<Student> students = new ArrayList<>(studentList);
        return students;
    }

    @Override
    public Student addStudent(Student student){
        db.update("insert into student(studentName, gender, standard) values(?,?,?)", student.getStudentName(), student.getGender(), student.getStandard());
        Student savedStudent = db.queryForObject("select * from student where studentName = ? and gender = ? and standard = ?", new StudentRowMapper(),
                            student.getStudentName(), student.getGender(), student.getStandard());
        return savedStudent;
    }

    @Override
    public String addStudents(ArrayList<Student> students){
        int arrLen = students.size();
        for(int i=0; i<arrLen; i++){
            db.update("insert into student(studentName, gender, standard) values(?,?,?)", students.get(i).getStudentName(), students.get(i).getGender(), students.get(i).getStandard());
        }

        return "Successfully added " + arrLen + " students";
    }

    @Override
    public Student getStudentById(int studentId){
        try{
            Student student = db.queryForObject("select * from student where studentId = ?", new StudentRowMapper(), studentId);
            return student;
        } catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @Override
    public Student updateStudent(int studentId, Student student){
        
        if (student.getStudentName() != null){
            db.update("update student set studentName = ? where studentId = ?", student.getStudentName(), studentId);
        }

        if (student.getGender() != null){
            db.update("update student set gender = ? where studentId = ?", student.getGender(), studentId);
        }

        if (student.getStandard() != null){
            db.update("update student set standard = ? where studentId = ?", student.getStandard(), studentId);
        }

        return getStudentById(studentId);
    }

    @Override
    public void deleteStudent(int studentId){
        db.update("delete from student where studentId = ?", studentId);
    }


}















/*
 * You can use the following import statements
 * import org.springframework.beans.factory.annotation.Autowired;
 * import org.springframework.http.HttpStatus;
 * import org.springframework.jdbc.core.JdbcTemplate;
 * import org.springframework.stereotype.Service;
 * import org.springframework.web.server.ResponseStatusException;
 * import java.util.ArrayList;
 *
 */

// Write your code here