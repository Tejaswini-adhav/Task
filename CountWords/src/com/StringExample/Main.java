package com.StringExample;

public class Main {

    public static void main(String[] args)
    {
        String str = "Java is a programming language";

        String[] words = str.split(" ");

        System.out.println("Number of words: " + words.length);
    }
}

