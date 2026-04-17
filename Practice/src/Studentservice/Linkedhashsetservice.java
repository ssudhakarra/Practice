package Studentservice;
import Studentmain.com.Student;
import java.util.LinkedHashSet;

public class Linkedhashsetservice {
	public void getLinkedHashSet() {
		LinkedHashSet<Student> set = new LinkedHashSet<>();
		set.add(new Student(1, "Ram", "Java"));
        set.add(new Student(2, "Ravi", "Python"));
        set.add(new Student(3, "Sita", "C++"));

        System.out.println("\n LinkedHashSet");
        for (Student s : set) {
            System.out.println(s);
        }
    }
}
	

