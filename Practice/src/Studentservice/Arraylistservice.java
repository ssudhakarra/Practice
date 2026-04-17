package Studentservice;
import Studentmain.com.Student;
import java.util.ArrayList;

public class Arraylistservice {
	public ArrayList<Student> getStudentList() {
		ArrayList<Student> list = new ArrayList<>();
		list.add(new Student(1, "Ram", "Java"));
		list.add(new Student(2, "Ravi", "Python"));
		list.add(new Student(3, "Sita", "C++"));
		list.add(new Student(4, "Anu", "Java"));
		list.add(new Student(5, "John", "AI"));
		System.out.println("ArrayList");
		for (Student s : list) {
			System.out.println(s);
			}
		return list;
		}
	}


