package com.example.demo.test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
class Chintu {
	    public static void main(String[] args) {
	    	List<Integer> numbers=Arrays.asList(10,20,30,40,40);
	    	OptionalDouble ans= numbers.stream().mapToInt(Integer::valueOf).average();
	    	System.out.println(ans.getAsDouble()); 
	    }
}


