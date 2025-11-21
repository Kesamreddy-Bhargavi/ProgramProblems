package com.pack;

import java.util.Scanner;

public class ProgramProblem1 
{
	public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a : ");
        double a = sc.nextDouble();
        System.out.print("Enter b : ");
        double b = sc.nextDouble();
        System.out.print("Enter operation (add / sub / mul / div) : ");
        String op = sc.next();
         switch (op.toLowerCase())
        {
            case "add": 
                System.out.println("Addition = " + (a + b));
                break;

            case "sub": 
                System.out.println("Subtraction = " + (a - b));
                break;

            case "mul": 
                System.out.println("Multiplication = " + (a * b));
                break;

            case "div": 
                if (b == 0)
                    System.out.println("Division by zero not allowed");
                else
                    System.out.println("Division = " + (a / b));
                break;
             default:
                System.out.println("Enter valid operation");
        }

      }

}
