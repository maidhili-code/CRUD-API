package com.example.studentmanagement;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.ArrayList;
@RestController
public class HelloController{
    ArrayList<Student>students=new ArrayList<>();
    public HelloController() {
        students.add(new Student(1, "james", "AI-DS", 9.1f));
        students.add(new Student(2, "bunny", "IT", 8.9f));
        students.add(new Student(3, "Maddy", "AI-DS", 9.1f));
        students.add(new Student(4, "Ruby", "CSE", 8.5f));
    }
    @GetMapping("/students")
    public ArrayList<Student>getallstudents(){
        return students;
    }
    @GetMapping("students/{id}")
    public ResponseEntity<Student>getstudentbyId(@PathVariable int id){
        for(Student s:students){
            if(s.getId()==id){
                return new ResponseEntity<>(s,HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @GetMapping("students/search")
        public ResponseEntity<ArrayList<Student>>getStudentbybranch(@RequestParam String branch){
            ArrayList<Student>res=new ArrayList<>();
            for(Student s:students){
                if (s.getBranch().equals(branch)){
                    res.add(s);
                }
            }

        return new ResponseEntity<>(res,HttpStatus.OK);
    }
    @PostMapping("/students")
    public ResponseEntity<Student> AddStudent(@RequestBody Student student){
        students.add(student);
        return new ResponseEntity<>(student,HttpStatus.CREATED);
    }
    @PutMapping("/students/{id}")
    public ResponseEntity<ArrayList<Student>> UpdateStudent(
        @PathVariable int id,
        @RequestBody Student student){
        for(int i=0;i<students.size();i++){
            if(students.get(i).getId()==id){
                students.set(i,student);
                return new ResponseEntity<>(students,HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @DeleteMapping("/students/{id}")
    public ResponseEntity<ArrayList<Student>> DeleteStudent(
        @PathVariable int id){
        for(Student s:students){
            if (s.getId()==id){
                students.remove(s);
                return new ResponseEntity<>(students,HttpStatus.NO_CONTENT);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

}