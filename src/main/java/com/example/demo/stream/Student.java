package com.example.demo.stream;

import java.util.Objects;

public class Student {
	private String name;
	private String department;
	@Override
	public String toString() {
		return "Student [name=" + name + ", department=" + department + "]";
	}
	public Student(String name, String department) {
		super();
		this.name = name;
		this.department = department;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	 @Override
	    public boolean equals(Object o) {
	        if (this == o) return true;
	        if (!(o instanceof Student)) return false;
	        Student e = (Student) o;
	        return this.department.equals(e.department) && e.name.equals(this.name);
	    }
	 @Override
	 public int hashCode()
	 {
		 return Objects.hash(name,department);
	 }
}
