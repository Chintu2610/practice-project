package com.example.demo.stream;

public class Employee {
	private String name;
	private int age;
	private String city;
	private String gender;
	private long salary;
	private String department;
	public Employee(String name,long salary, String department) {
		
		this.name = name;
		
		this.salary = salary;
		this.department = department;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public long getSalary() {
		return salary;
	}
	public void setSalary(long salary) {
		this.salary = salary;
	}
	public Employee(String name, int age, String city, String gender, long salary) {
		super();
		this.name = name;
		this.age = age;
		this.city = city;
		this.gender = gender;
		this.salary = salary;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}

	public Employee(String name, int age, String city, String gender) {
		super();
		this.name = name;
		this.age = age;
		this.city = city;
		this.gender = gender;
	}

	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	@Override
	public String toString() {
		return "Employee [name=" + name + ", age=" + age + ", city=" + city + ", gender=" + gender + ", salary="
				+ salary + "]";
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	@Override
	public boolean equals(Object o)
	{
		if(o==this) return true;
		if(!(o instanceof Employee)) return false;
		Employee e=(Employee) o;
		return this.name.equals(e.name) && this.age==e.age && this.city.equals(e.city) && this.department.equals(e.department) && this.gender.equals(e.gender) && this.salary==e.salary ;
	}
	
}
