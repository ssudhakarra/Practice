package Studentmain;

import Studentmain.com.Student;
import Studentservice.*;

import java.util.ArrayList;
import java.util.HashSet;

public class Mainapp {
	
    

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Arraylistservice arrayService = new Arraylistservice();
		ArrayList<Student> list = arrayService.getStudentList();
		Duplicateservice duplicateService = new Duplicateservice();
		duplicateService.addStudent(list, new Student(3, "Duplicate", "Java"));
		Linkedlistservice linkedService = new Linkedlistservice();
		linkedService.processList(list);
		Hashsetservice hashService = new Hashsetservice();
		HashSet<Student> set = hashService.getHashSet();
		Linkedhashsetservice linkedhashsetservice  = new Linkedhashsetservice();
		linkedhashsetservice.getLinkedHashSet();
		Iteratorservice iteratorService = new Iteratorservice();
		iteratorService.traverse(set);
	    }

	}


