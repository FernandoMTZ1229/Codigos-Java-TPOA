package Distanciapuntos;

import java.util.Scanner;

public class DistanciaPuntos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa x1: ");
        double x1 = sc.nextDouble();
        System.out.print("Ingresa y1: ");
        double y1 = sc.nextDouble();

        System.out.print("Ingresa x2: ");
        double x2 = sc.nextDouble();
        System.out.print("Ingresa y2: ");
        double y2 = sc.nextDouble();

        System.out.print("Ingresa x3: ");
        double x3 = sc.nextDouble();
        System.out.print("Ingresa y3: ");
        double y3 = sc.nextDouble();

        double ladoAB = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        double ladoBC = Math.sqrt(Math.pow(x3 - x2, 2) + Math.pow(y3 - y2, 2));
        double ladoCA = Math.sqrt(Math.pow(x1 - x3, 2) + Math.pow(y1 - y3, 2));

        System.out.println("Lado AB: " + ladoAB);
        System.out.println("Lado BC: " + ladoBC);
        System.out.println("Lado CA: " + ladoCA);

        if (ladoAB == ladoBC && ladoBC == ladoCA) {
            System.out.println("El triángulo es Equilátero.");
        } else if (ladoAB == ladoBC || ladoBC == ladoCA || ladoCA == ladoAB) {
            System.out.println("El triángulo es Isósceles.");
        } else {
            System.out.println("El triángulo es Escaleno.");
        }

        sc.close();
    }
}