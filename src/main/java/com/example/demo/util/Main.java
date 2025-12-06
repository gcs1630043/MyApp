package com.example.demo.util;

public class Main implements A, B{	
		public static void main(String[] arg) {
			Box box=new WeightBox();
			box.message();
			Main main=new Main();
			main.print();
		}

		@Override
		public void print() {
			// TODO Auto-generated method stub
			B.super.print();
		}

		int sum(int a,int b) {
			return a+b;
		}
		
	
} 
