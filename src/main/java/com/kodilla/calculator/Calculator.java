package com.kodilla.calculator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Calculator {

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        System.out.println("2.5 + 6 = " + calculator.add(2.5,6));
        System.out.println("2.5 - 6 = " + calculator.sub(2.5,6));

    }

    public double add(double a, double b){
        return a+b;
    }


    public double sub(double a, double b){
        return a-b;
    }

}
