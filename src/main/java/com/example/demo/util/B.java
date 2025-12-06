package com.example.demo.util;

public interface B {
	
	default void print() {
		System.out.println("I am print method from interface B");
	}

}
