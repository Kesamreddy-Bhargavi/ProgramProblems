package com.pack;

import java.util.ArrayList;
import java.util.Scanner;

public class ProgramProblem3 
{
	public static void main(String[] args)
    {
     Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a = sc.nextInt();
     ArrayList<Integer> list = new ArrayList<>();
     int num;
        if (a % 2 == 1)
        {
            num = 2 * a - 1;  
        }
        else 
        {
            num = 2 * a - 3;
        }
     for (int i = 1; i <= num; i += 2) 
        {
            list.add(i);
        }
        System.out.println(list);
    }


}
