package com.example.demo.functionalInterface;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

import com.example.demo.lambda.Employee;

public class Test {

	public static void main(String[] args) {
		String input="hello";
		String ans= Arrays.stream(input.split("")).sorted().collect(Collectors.joining());
		System.out.println(ans);
	}

}
