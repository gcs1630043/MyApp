package com.example.demo.util;

public interface A {
	
	default void print() {
		System.out.println("I am print method from interface A");
	}

}
