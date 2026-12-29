package ch06;

public class OperatorTest {
    public static void main(String[] args) {
        int num1 = 5;
        int num2 = 28;
        int num3, num4;
        double num5;

        num3 = num2 * num1; // 28 * 5 = 140
        num4 = num2 % num1; // 28 % 5 = 3
        num5 = (double) num2 / num1; //
        System.out.println(num2 + " * " + num1 + " = " + num3);
    }
}