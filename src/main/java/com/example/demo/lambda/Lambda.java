package com.example.demo.lambda;

import java.util.function.Function;

public class Lambda {
	public static void main(String[] args)
	{ 
		Function<Integer,Integer> addition=a-> a+5;
		Function<Integer,Integer> substraction=a->a-5;
//		System.out.println(addition.operate(2, 5)); 
//		System.out.println(substraction.operate(9, 5));
		int result=calculate(4,substraction);
		System.out.println(result);
		
	}
	public static int calculate(int a , Function<Integer, Integer> opt)
	{
		return opt.apply(a);
	}
}
