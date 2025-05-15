package com.example.demo.stream;

import java.util.function.Function;

public class FunctionDemo {
	public static void main(String[] args) {
		Function<String, Integer> myfunc=(T)-> Integer.parseInt(T);
		System.out.println(myfunc.apply("3"));
	}
}
