package com.example;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double a = scanner.nextDouble();
        Cube cube = new Cube(a);
        System.out.println((int)cube.getVolume() + " " + (int)cube.getSurfaceArea());
    }
}