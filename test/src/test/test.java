package test;

import java.util.Scanner;

public class test {
	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter the year:");
		int year = scanner.nextInt();

		if (year % 4 == 0 && year >= 0) {
			System.out.println("Leap Year ");
		} else {
			System.out.println("Not a Leap Year...");
		}
	}
}
