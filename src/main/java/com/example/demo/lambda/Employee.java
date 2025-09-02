package com.example.demo.lambda;

public class Employee {
	int id;
	String name;

	@Override
	public boolean equals(Object obj) {
		// TODO Auto-generated method stub
		if(this==obj) return true;
		if(obj instanceof Employee)
		{
			Employee emp=(Employee) obj;
			if(emp.id==this.id && emp.name.equals(this.name))
				{
				return true;
				}else {
					return false;
				}
				
		}
		return false;
	}
	public Employee(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
}
