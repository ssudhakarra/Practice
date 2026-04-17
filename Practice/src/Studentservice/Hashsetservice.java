package Studentservice;
import Studentmain.com.Student;
import java.util.HashSet;

public class Hashsetservice {
	public HashSet<Student> getHashSet() {
		HashSet<Student> set = new HashSet<>();
		set.add(new Student(1, "Ram", "Java"));
		set.add(new Student(2, "Ravi", "Python"));
		set.add(new Student(1, "DuplicateRam", "Java"));
		System.out.println("\n HashSet");
		for (Student s : set) {
			System.out.println(s);
			}
		return set;
		}
	}


