package com.example.demo.util;

public    class Box {
	
	private int size;
	double volumn;
	
	public void message() {
		System.out.println("Inside Box class");
	}

	public Box(int size, double volumn) {
		super();
		this.size = size;
		this.volumn = volumn;
	}
	

}
class WeightBox extends Box{
	
	public int length;
	public void message() {
		System.out.println("Inside weight box class");
	}
	public WeightBox() {
		super(2,4.0);
	}
}

