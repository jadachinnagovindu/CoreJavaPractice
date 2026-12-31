package com.multithreading;

class customer1 extends Thread {
	customer2 c2;
	customer1(customer2 c2)
	{
		this.c2=c2;
	}
	
	@Override
	public void run() {

		for (int i = 0; i <=50; i++) {
			if(i==25)
			{
				try {
					c2.join();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				
			}

			System.out.println("customer1 : " + i);
		}

	}
}

class customer2 extends Thread {
	customer3 c3;

	public customer2(customer3 c3) {
		this.c3 = c3;
	}

	@Override
	public void run() {

		for (int i = 50; i < 100; i++) {
			if (i == 75) {
				try {
					c3.join();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}

			System.out.println(" customer2 : " + i);
		}

	}
}

class customer3 extends Thread {
	@Override
	public void run() {

		for (int i = 100; i < 150; i++) {

			System.out.println("customer3 : " + i);
		}

	}
}

public class TestThreadJoinMethod {

	public static void main(String[] args) {
		
		customer3 c3 = new customer3();
		customer2 c2 = new customer2(c3);
		customer1 c1 = new customer1(c2);
		c1.start();
		c3.start();
		c2.start();

	}

}
