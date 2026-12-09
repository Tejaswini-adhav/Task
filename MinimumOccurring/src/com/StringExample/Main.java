package com.StringExample;

public class Main {
  public static void main(String[] args)
    {
        String str = "programming";

        int minCount = str.length() + 1;
        char minChar = ' ';

        for(int i = 0; i < str.length(); i++)
        {
            int count = 0;

            for(int j = 0; j < str.length(); j++)
            {
                if(str.charAt(i) == str.charAt(j))
                {
                    count++;
                }
            }

            if(count < minCount)
            {
                minCount = count;
                minChar = str.charAt(i);
            }
        }

        System.out.println("Least Frequent Character: " + minChar);
        System.out.println("Frequency: " + minCount);
    }
}
