package com.project;

import java.util.Scanner;

public class SimpleCalculator {
@SuppressWarnings("resource")
public static void main(String[] args) {
	Scanner sc =new Scanner(System.in);
	double num1,num2, result;
	char operator;
	System.out.println("Welcome to Simple Calculator");
	System.out.println("Enter your FIrst Number: ");
	num1=sc.nextDouble();
	System.out.println("Enter operator(+,-,*,/): ");
	operator=sc.next().charAt(0);
	System.out.println("Enter your Second Number: ");
	num2=sc.nextDouble();
	
	switch(operator) {
	case '+' :
		result=num1+num2;
		break;
	case '-' :
		result=num1-num2;
		break;
	case '*' :
		result=num1*num2;
		break;
	case '/' :
		if(num2 !=0) {
			result=num1/num2;
		}
		else {
			System.out.println("Error! Division by Zero");
			return;
		}
		break;
		default :
			System.out.println("Invalid Operator!");
			return;
	}
	System.out.println("Result: "+ result);
	sc.close();
}
}
