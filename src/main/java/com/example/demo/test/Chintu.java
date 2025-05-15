package com.example.demo.test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
class Chintu {
	
	    public static void main(String[] args) {
	    	ArrayList<Integer> arr=new ArrayList<>(List.of(10, 5, 3, 4, 3, 5, 6));
	    	System.out.println(solve(arr));
	    }
	   
	        public static int solve(ArrayList<Integer> A) {
	            Map<Integer,Integer> temp=new HashMap<>();
	            for(int i=0;i<A.size();i++)
	            {
	                temp.put(A.get(i),temp.getOrDefault(A.get(i),0)+1);
	                
	            }
//	            for(Map.Entry<Integer, Integer> entry:temp.entrySet())
//	            {
//	            	System.out.println(entry.getKey()+" "+entry.getValue());
//	            }
	            for(int i=0;i<A.size();i++){
	                //System.out.println("elem="+temp.get(A.get(i)));
	                if(temp.get(A.get(i))==2)
	                {
	                    return A.get(i);
	                }
	            }
	            return 0;
	        }
	    

}


