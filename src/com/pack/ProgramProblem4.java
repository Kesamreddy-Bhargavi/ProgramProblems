package com.pack;
import java.util.LinkedHashMap;
public class ProgramProblem4 
{
	public static void main(String[] args)
    {
      int[] arr = {1,2,8,9,12,46,76,82,15,20,30};
        LinkedHashMap<Integer, Integer> map = new LinkedHashMap<>();
        for (int i = 1; i <= 9; i++)
        {
            map.put(i, 0);
        }
        for (int num : arr)
        {
            for (int i = 1; i <= 9; i++) 
            {
                if (num % i == 0)
                {
                    map.put(i, map.get(i) + 1);
                }
            }
        }
        System.out.print("{");
        int count = 1;

        for (int key : map.keySet())
        {
            System.out.print(key + ": " + map.get(key));
            if (count < map.size())
            {
                System.out.print(", ");
            }
            count++;
        }

        System.out.println("}");
       
    }
}


