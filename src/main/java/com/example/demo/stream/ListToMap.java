package com.example.demo.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ListToMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Employee emp1=new Employee("chintu", 3, "hyd", "M");
//		Employee emp2=new Employee("pintu", 4, "hyd", "M");
//		Employee emp3=new Employee("chintu", 5, "hyd", "M");
//		List<Employee> emps=Arrays.asList(emp1,emp2,emp3);
//		int[] temp= {1,1,1,2,3,3};
//		Entry<Integer,Long> ans= Arrays.stream(temp).boxed().collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue()).get();
//		System.out.println(ans);
		Student s1=new Student("chintu", "IT");
		Student s2=new Student("chintu", "IT");
		Map<Student,Integer> test=new HashMap<>();
		test.put(s1,12);
		test.put(s2,13);
		
		System.out.println(test.get(s1));
	}

}  
