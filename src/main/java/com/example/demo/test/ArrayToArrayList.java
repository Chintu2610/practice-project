package com.example.demo.test;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class ArrayToArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,3,4,32,4};
		List arr1=Arrays.asList(arr);
		arr[0]=100;
		for(int a:arr)
		{
			//System.out.println(a);
		}
		testMap();
		
	}

	private static void testMap() {
		// TODO Auto-generated method stub
		ConcurrentHashMap concurrentHashMap=new ConcurrentHashMap();
		concurrentHashMap.put(10, "Chintu");
		concurrentHashMap.remove(10,"Chintu");
		System.out.println(concurrentHashMap);
		
	} 
	
}
