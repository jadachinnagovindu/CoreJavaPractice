package com.multithreading;

public class TestThread extends Thread {

	public static void main(String[] args) {
		
		TestThread t=new TestThread();
		try {
		t.start();
//		Exception in thread "main" java.lang.IllegalThreadStateException
		t.start();
		}catch(IllegalThreadStateException e)
		{
			e.printStackTrace();
		}

	}
	@Override
	public void  run()
	{
		System.out.println("main");
	}

}
