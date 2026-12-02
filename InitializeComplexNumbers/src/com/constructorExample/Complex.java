package com.constructorExample;

public class Complex {

	    private double real;
	    private double imaginary;

	    
	    public Complex() {
	        this.real = 0.0;
	        this.imaginary = 0.0;
	    }

	    
	    public Complex(double real, double imaginary) {
	        this.real = real;
	        this.imaginary = imaginary;
	    }

	    
	    public Complex(double real) {
	        this.real = real;
	        this.imaginary = 0.0;
	    }

	    
	    public Complex(Complex other) {
	        this.real = other.real;
	        this.imaginary = other.imaginary;
	    }

	    
	    public void display() {
	        System.out.println(real + " + " + imaginary + "i");
	    }

	    public static void main(String[] args) {
	        Complex c1 = new Complex();            
	        Complex c2 = new Complex(3.5, 4.2);    
	        Complex c3 = new Complex(7.0);         
	        Complex c4 = new Complex(c2);          

	        c1.display();
	        c2.display();
	        c3.display();
	        c4.display();
	    }
	

}
