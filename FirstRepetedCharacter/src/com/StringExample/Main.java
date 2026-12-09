package com.StringExample;

public class Main {
    public static void main(String[] args)
    {
        String str = "programming";

        for(int i = 0; i < str.length(); i++)
        {
            for(int j = i + 1; j < str.length(); j++)
            {
                if(str.charAt(i) == str.charAt(j))
                {
                    System.out.println("First Repeated Character: " + str.charAt(i));
                    return;
                }
            }
        }

        System.out.println("No Repeated Character Found");
    }
}
