package com.example.demo.stream;

import java.util.List;
import java.util.stream.Stream;

public class SumOfStreamData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stream<Integer> numbers=Stream.of(1,2);
		int sum= numbers.mapToInt(i->i).sum();
		System.out.println(sum);
		}

}
