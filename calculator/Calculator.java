package com.example.calculator;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class Calculator {
    public static void main(String[] args) {
        final String INP_EXP = ReadInput.read();

        String[] numbersArr = INP_EXP.split("[-*+/]");
        String[] operatorsArr = INP_EXP.split("[0-9]+");

        Queue<String> numbers = new LinkedList<String>(Arrays.asList(numbersArr));
        Queue<String> operators = new LinkedList<String>(Arrays.asList(operatorsArr));

        Double res = Double.parseDouble(numbers.poll());

        while(!numbers.isEmpty()){
            String opr = operators.poll();

            Operate operate;
            switch(opr){
                case "+":
                    operate = new Add();
                    break;
                case "-":
                    operate = new Subtract();
                    break;
                case "*":
                    operate = new Multiply();
                    break;
                case "/":
                    operate = new Divide();
                    break;
                default:
                    continue;
            }

            Double num = Double.parseDouble(numbers.poll());

            res = operate.getResult(res, num);
        }
        System.out.println(res.toString());
    }
}
























