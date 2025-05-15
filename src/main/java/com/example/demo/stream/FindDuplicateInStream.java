package com.example.demo.stream;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FindDuplicateInStream {
	
	private static <T>  Set<T> FindDuplicate(Stream<T> stream) {
		// TODO Auto-generated method stub
		Set<T> items=new HashSet<>();
		return stream.filter(n->! items.add(n)).collect(Collectors.toSet());
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stream<Integer> stream= Stream.of(2,4,5,5,6,6);
		System.out.println(FindDuplicate(stream));
	}
	

}
