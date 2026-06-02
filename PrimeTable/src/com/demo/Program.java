package com.demo;

public class Program {
	    public static void main(String[] args) {

	        if (args.length != 3) {
	            System.out.println("Please enter exactly 3 numbers.");
	            return;
	        }

	        for (int i = 0; i < 3; i++) {

	            int num = Integer.parseInt(args[i]);
	            boolean isPrime = true;

	            if (num <= 1) {
	                isPrime = false;
	            } else {
	                for (int j = 2; j <= num / 2; j++) {
	                    if (num % j == 0) {
	                        isPrime = false;
	                        break;
	                    }
	                }
	            }

	            System.out.println("\nNumber: " + num);

	            if (isPrime) {
	                System.out.println("Prime Number");

	                for (int k = 1; k <= 10; k++) {
	                    System.out.println(num + " x " + k + " = " + (num * k));
	                }

	            } else {
	                System.out.println("Not a Prime Number");
	                double result = num / 10.0;
	                System.out.println("After dividing by 10: " + result);
	            }
	        }
	   }
}
