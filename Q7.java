package WEEK1;

import java.util.Scanner;

public class Q7 {
	  public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter principal amount: ");
	        double p = sc.nextDouble();

	        System.out.print("Enter rate: ");
	        double r = sc.nextDouble();

	        System.out.print("Enter time: ");
	        double t = sc.nextDouble();

	        double interest = (p * r * t) / 100;

	        System.out.println("Simple Interest = " + interest);
	    }

}
