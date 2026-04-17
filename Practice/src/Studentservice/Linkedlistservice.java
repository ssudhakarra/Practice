package Studentservice;
import Studentmain.com.Student;
import java.util.ArrayList;
import java.util.LinkedList;

public class Linkedlistservice {
	public LinkedList<Student> processList(ArrayList<Student> arrayList) {
		LinkedList<Student> linkedList = new LinkedList<>(arrayList);
		linkedList.addFirst(new Student(100, "FirstStudent", "ML"));
		linkedList.removeLast();
		System.out.println("\n LinkedList");
		for (Student s : linkedList) {
			System.out.println(s);
			}
		return linkedList;
		}
	}

