package Studentservice;
import Studentmain.com.Student;
import java.util.HashSet;
import java.util.Iterator;

public class Iteratorservice {
	  public void traverse(HashSet<Student> set) {
	        System.out.println("\n Iterator Traversal ");

	        Iterator<Student> it = set.iterator();
	        while (it.hasNext()) {
	            System.out.println(it.next());
	        }
	    }
	

}
