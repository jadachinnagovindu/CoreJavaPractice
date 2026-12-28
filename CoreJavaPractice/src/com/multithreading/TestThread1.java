package com.multithreading;

public class TestThread1 extends Thread {
	static int n = 20;

	public static void main(String[] args) {
		TestThread1 t = new TestThread1();
		TestThread1 t1 = new TestThread1();
		t.start();
		t1.start();
		t.display();
		t1.display1();

	}

	public void display1() {
		System.out.println("Odd Numbers");
		for (int i = 1; i < 20; i++) {
			if (i % 2 == 1) {
				System.out.print(i + " ");
			}
		}

	}

	@Override
	public void run() {

	}

	public void display() {
		System.out.println("Even Numbers : ");
		for (int i = 2; i <= 20; i++) {
			if (i % 2 == 0) {
				System.out.print(i + " ");
			}
		}
		System.out.println();
	}
}
