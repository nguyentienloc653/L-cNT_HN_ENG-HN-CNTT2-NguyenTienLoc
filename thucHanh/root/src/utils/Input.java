package utils;

import java.util.Scanner;

public class Input {

    static Scanner sc = new Scanner(System.in);

    public static int inputInt(String msg) {
        System.out.print(msg);
        return Integer.parseInt(sc.nextLine());
    }

    public static double inputDouble(String msg) {
        System.out.print(msg);
        return Double.parseDouble(sc.nextLine());
    }

    public static String inputString(String msg) {
        System.out.print(msg);
        return sc.nextLine();
    }

}