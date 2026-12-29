package com.multithreading;

public class TestThread2 implements Runnable {

	public static void main(String[] args) throws InterruptedException {
		TestThread2 t1 = new TestThread2();
		TestThread2 t2 = new TestThread2();
		Thread t = new Thread(t1);
		Thread t11 = new Thread(t2);
		t.start();
		t11.start();
		
		for(int i=0;i<5;i++)
		{
			
			t.sleep(1000);
			System.out.println("Loading");
		}
		for(int i=0;i<3;i++)
		{
			
			t.sleep(2000);
			System.out.println("Please wait !!");
		}
		

	}

	@Override
	public void run() {

	}

}
