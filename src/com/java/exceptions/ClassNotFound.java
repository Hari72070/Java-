package com.java.exceptions;

class A {
}

class B extends A {
}

public class ClassNotFound {
	public static void main(String[] args) {
		B obj = (B) new A();
	}
}
