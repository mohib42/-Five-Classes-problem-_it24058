package ict._22.ClassName;

public class NumberConversionClass {

    public static String decToBin(int n) {
        return Integer.toBinaryString(n);
    }

    public static String decToHex(int n) {
        return Integer.toHexString(n).toUpperCase();
    }

    public static String decToOct(int n) {
        return Integer.toOctalString(n);
    }

    public static int binToDec(String bin) {
        return Integer.parseInt(bin, 2);
    }

    public static int octToDec(String oct) {
        return Integer.parseInt(oct, 8);
    }

    public static int hexToDec(String hex) {
        return Integer.parseInt(hex, 16);
    }
}
