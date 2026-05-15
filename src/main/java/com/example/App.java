package com.example;

import com.example.App;

public class App {

    public int factorial(int n) {
        int fact = 1;

        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        return fact;
    }

    public static void main(String[] args) {
        App app = new App();
        int result = app.factorial(5);
        System.out.println("Factorial of 5 = " + result);
    }
}