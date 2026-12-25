package com.java.threads;

class TrafficSignal extends Thread {

    public void run() {

        try {
            System.out.println("RED");
            Thread.sleep(5000);

            System.out.println("YELLOW");
            Thread.sleep(2000);

            System.out.println("GREEN");
            Thread.sleep(5000);

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

public class ThreadExample01 extends Thread{

	public static void main(String[] args) {
		TrafficSignal t1 = new TrafficSignal();
		t1.start();
		
				

	}
	@Override
	public void run() {

	}

}
