package com.example.demo.test;

public class Pattern1 {

	public static void main(String[] args) {
		int row=5,col=4;
		int count1;
		int count2;
		boolean flag=true;
		for(int i=0;i<row;i++)
		{
			count1=i*col+1;
			count2=(i+1)*col;
			for(int j=0;j<col;j++)
			{
				if(flag)
				{
					System.out.print(count1++ +" ");
				}else {
					System.out.print(count2-- +" ");
				}

			}
			if(flag) {flag=false;}else {flag=true;}
			System.out.println();
		}

	}

}
