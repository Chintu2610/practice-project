package com.example.demo.stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StringListToInteger {
	public static void main(String[] args) {
		List<String> mylist=Arrays.asList("2","3");
		List<Integer> converted=mylist.stream().map(Integer::parseInt).collect(Collectors.toList());
		converted.stream().forEach(System.out::println);
	}
}
