package com.example;

import java.util.Scanner;

public class Solution {
    public static void task01() {
        Scanner sc = new Scanner(System.in, "852");
        
        System.out.print("Alap: ");
        String baseStr = sc.nextLine();
        double base = Double.parseDouble(baseStr);

        System.out.print("Magasság: ");
        String heightStr = sc.nextLine();
        double height = Double.parseDouble(heightStr);

        double area = Triangle.calcArea(base, height);
        System.out.printf("%.2f\n", area);
        sc.close();
    }
}
