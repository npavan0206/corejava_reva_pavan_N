package com.tnsif.constructor;

public class Demo {
	Demo(){
		System.out.println("welcome");
	}
Demo(int a){
	System.out.println("Java");
}
Demo(int a, String b){
	System.out.println("Hello");
}
public static void main(String[] args) {
	Demo d1=new Demo(2);
	Demo d2=new Demo();
	Demo d3=new Demo(1,"REVA");
}
}