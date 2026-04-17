package Studentservice;
import Studentmain.com.Student;
import java.util.ArrayList;

public class Duplicateservice {
	public void addStudent(ArrayList<Student> list, Student newStudent) {
		for (Student s : list) {
			if (s.getId() == newStudent.getId()) {
				System.out.println("Duplicate not added!");
				return;
				}
			}
		list.add(newStudent);
		System.out.println("Student added: " + newStudent);
		}
	}

