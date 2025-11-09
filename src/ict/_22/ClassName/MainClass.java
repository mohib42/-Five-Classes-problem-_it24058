package ict._22.ClassName;

import java.util.Scanner;

public class MainClass {

    // Static instances (shared objects)
    static SumClass sumClass = new SumClass();
    static DivisorMultipleClass dmClass = new DivisorMultipleClass();
    static NumberConversionClass ncClass = new NumberConversionClass();
    static CustomPrintClass cp1 = new CustomPrintClass("Hello from static object 1!");
    static CustomPrintClass cp2 = new CustomPrintClass("Hello from static object 2!");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        cp1.pr();
        cp2.pr();

        // 1️⃣ SumClass
        System.out.println("\nSum of series 1 + 0.9 + ... + 0.1 = " + SumClass.sumSeries());

        // 2️⃣ DivisorMultipleClass
        System.out.print("\nEnter two numbers for GCD and LCM: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("GCD = " + DivisorMultipleClass.gcd(a, b));
        System.out.println("LCM = " + DivisorMultipleClass.lcm(a, b));

        // 3️⃣ NumberConversionClass
        System.out.print("\nEnter a decimal number to convert: ");
        int dec = sc.nextInt();
        System.out.println("Binary: " + NumberConversionClass.decToBin(dec));
        System.out.println("Hexadecimal: " + NumberConversionClass.decToHex(dec));
        System.out.println("Octal: " + NumberConversionClass.decToOct(dec));

        System.out.print("\nEnter a binary number to convert to decimal: ");
        String bin = sc.next();
        System.out.println("Decimal from Binary: " + NumberConversionClass.binToDec(bin));

        sc.close();
    }
}
