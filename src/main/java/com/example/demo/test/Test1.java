package com.example.demo.test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Test1 {
	public static void main(String[] args) {
//		CopyOnWriteArrayList<Integer> list=new CopyOnWriteArrayList<>();
//		list.add(1);
//		list.add(2);
//		for(Integer i:list)
//		{
//			System.out.println(i);
//			list.add(3);
//		}
//		System.out.println(list);
		List myList=new ArrayList();
		myList.add(10);
		myList.add(20);
		myList.add("abc");
		myList.add(5);
		myList.add("def");
		for(Object temp:myList)
		{
			//System.out.println(temp);
		}
		//Collections.synchronizedList(null);
		Comparator myComp=(Object obj1,Object obj2)->{
			if(obj1 instanceof Integer)
			{
				if(obj2 instanceof Integer)
				{
					Integer a1=(Integer)obj1;
					Integer a2=(Integer)obj2;
					if(a1>a2) {
					return a1-a2;
					}else if(a1<a2)
					{
						return a1-a2;
					}else {
						return 0;
					}
				}else {
					return -1;
				}
			}
			return 0;
		};
		Collections.sort(myList,myComp);
		//System.out.println( Collections.binarySearch(myList, 5,myComp));
		System.out.println(myList);
	}
}
