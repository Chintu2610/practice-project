package com.example.demo.stream;

import java.util.Arrays;
import java.util.Optional;

public class FindLongestWord {
	public static void main(String[] args) {
		String str=new String("my name isqqqqqqqq chintu");
		Optional<String> str1= Arrays.stream(str.split(" ")).reduce(
				(a,b)-> a.length() >b.length()  ?a:b );
		str1.ifPresent(System.out::println);
		
	}
}
