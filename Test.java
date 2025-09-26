package com.codegnan.OOP;

public class Test {

	public static void main(String[] args) {
		Parent p1=new Parent();
		p1.methodOne();
		
		Child c1=new Child();
		c1.methodOne();
		c1.MethodTwo();
		
		Parent p2=new Child();
		p2.methodOne();
	}

}
