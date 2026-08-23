package com.jmunoz.sec03;

public class Lec05Calculator {
    static void main() {
        Operation sum = (a, b) -> a + b;
        Operation subtract = (a, b) -> a - b;
        Operation multiply = (int a, int b) -> a * b;
        Operation divide = (int a, int b) -> {
            if (b == 0) return 0;
            return a / b;
        };
        Operation module = (int a, int b) -> {
            if (b == 0) return 0;
            return a % b;
        };

        var calculator = new Lec05Calculator();
        calculator.operateAndPrint(5, 2, sum);
        calculator.operateAndPrint(5, 2, subtract);
        calculator.operateAndPrint(5, 2, multiply);
        calculator.operateAndPrint(5, 2, divide);
        calculator.operateAndPrint(5, 2, module);
        calculator.operateAndPrint(5, 0, module);
        calculator.operateAndPrint(5, 0, divide);
    }

    public void operateAndPrint(int a, int b, Operation op) {
        var result = op.operate(a, b);
        System.out.println("Resultado: " + result);
    }
}
