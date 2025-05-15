package com.example.demo.stream;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FindDuplicateInStream1 {
	
	private static <T>  Set<T> FindDuplicate(Stream<T> stream) {
		// TODO Auto-generated method stub
		return stream.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
		.entrySet()
		.stream()
		.filter(m->m.getValue()>1)
		.map(Map.Entry::getKey)
		.collect(Collectors.toSet());
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stream<Integer> stream= Stream.of(2,4,5,5,6,6);
		System.out.println(FindDuplicate(stream));
	}
	

}
