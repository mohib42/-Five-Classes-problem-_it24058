package ict._22.ClassName;

public class DivisorMultipleClass {
    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }  
     // LCM using GCD
    public static int lcm(int a, int b) {
        return (a * b) / gcd(a, b);
    }
}
