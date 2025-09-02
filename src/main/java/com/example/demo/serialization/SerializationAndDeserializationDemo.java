package com.example.demo.serialization;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import com.example.demo.pojo.Dog;

public class SerializationAndDeserializationDemo {
	public static void main(String[] args) {
		Dog d1=new Dog("abc",12);
		try {
			FileOutputStream fos=new FileOutputStream("a");
			ObjectOutputStream oos=new ObjectOutputStream(fos);
			oos.writeObject(d1);
			
		FileInputStream fis=new FileInputStream("a");
		ObjectInputStream ois=new ObjectInputStream(fis);
		Dog d2=(Dog)ois.readObject();
		System.out.println(d2.getAge()+" "+d2.getName());
		}catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
	}

}
