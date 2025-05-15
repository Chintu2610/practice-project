package com.example.demo.functionaChaining;

import java.util.function.Function;

public class FunctionChaining {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Function<Integer, Integer> doubleNum= i-> 2*i;
		Function<Integer, Integer> cubeNum= i-> i*i*i;
		System.out.println(doubleNum.apply(2)); 
		System.out.println(cubeNum.apply(2)); 
		System.out.println(doubleNum.andThen(cubeNum).apply(2)); 
		System.out.println(doubleNum.compose(cubeNum).apply(2)); 
	}

}
