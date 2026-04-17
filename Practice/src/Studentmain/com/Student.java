package Studentmain.com;

public class Student {
	private int id;
	private String name;
	private String course;
	public Student(int id, String name, String course) {
		this.id = id;
		this.name = name;
		this.course = course;
		}
	public int getId() {
		return id;
		}
	public String toString() {
		return "ID: " + id + ", Name: " + name + ", Course: " + course;
		}
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (!(obj instanceof Student)) return false;
		Student s = (Student) obj;
		return this.id == s.id;
		}
	public int hashCode() {
		return id;
		}
	}