package com.string_handling;

public class TestStr5 {

	public static void main(String[] args) {
		TestStr5 t = new TestStr5();
		System.out.println(t);//Overrided toString() in TestStr5 class
		
		//If we don't Override toString() method then we will get object id 
		
		/*For Example: if we don't Override toString() method then we will get 
		"com.string_handling.TestStr5@378fd1ac" as output*/
	}
	
	public String toString() {
		return "Overrided toString() in TestStr5 class";
	}
}
