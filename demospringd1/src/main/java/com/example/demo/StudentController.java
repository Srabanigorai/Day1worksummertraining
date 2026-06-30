package com.example.demo;

	import com.example.demo.Studentnotfoundexception; 
	import org.springframework.web.bind.annotation.GetMapping;
	import org.springframework.web.bind.annotation.PathVariable;
	import org.springframework.web.bind.annotation.RestController;
    import com.example.demo.Student;
	import java.util.ArrayList;
	import java.util.List;

	@SuppressWarnings("unused")
	@RestController
	public class StudentController {
	    private List<Student> students = new ArrayList<>();
	    public StudentController(){
	        students.add(new Student(1,"Anand"));
	        students.add(new Student(2,"Ravi"));
	        
	    }
	    @GetMapping("/student/{id}")
	    public Student getStudentById(@PathVariable int id){
	        for(Student s:students){
	            if(s.getId()==id){
	                return s;
	            }
	        }
	        throw new Studentnotfoundexception("Student not found with this id "+id);
	    }
	}

