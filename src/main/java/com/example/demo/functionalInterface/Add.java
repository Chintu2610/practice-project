package com.example.demo.functionalInterface;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Add {
	public static <T> void main(String[] args)
	{
		Calculation cl=(a,b)-> (a-b);
		Comparator<Integer> customComparator=( a, b)-> (b-a) ;
		List<Integer> arr=Arrays.asList(1,2,5,4);
		arr.sort(customComparator);
		arr.forEach(System.out::println);
		//System.out.println(cl.calculation(1, 2));
	}
}
