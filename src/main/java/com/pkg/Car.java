package com.pkg;

public class Car 
{
	IEngine eng;
	
//	public void setEngine(IEngine eng)
//	{
//		this.eng=eng;
//	}
	
	public Car(IEngine eng)
	{
		System.out.println("Car Constructor Called...");
		this.eng=eng;
	}
	
	
	public void journey()
	{
		eng.start();
	System.out.println("Journey Started....Thank You");	
	}

}
