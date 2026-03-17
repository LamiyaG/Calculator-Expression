package com.example.calculator;

import java.util.Scanner;

public class ReadInput {

    public static String read(){
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the whole expression (Eg: 4*3/2) : ");

        String inputLine = input.nextLine();
        input.close();
        return  inputLine;
    }
}
