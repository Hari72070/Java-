package com.java.threads;

class Threadst extends Thread{
	public void run() {
		System.out.println("Thread is running");
	}
}
public class ThreadsExample{
	public static void main(String[] args) {
		Threadst t1 = new Threadst();
		t1.start();
		System.out.println("Doom ");
	}
}

