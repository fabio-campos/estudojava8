package application;

import entinities.Rectangle;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[]ar){

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Rectangle retangulo1 = new Rectangle();

        System.out.println("Please enter rectangle width and height: ");
        System.out.print("Height: ");
        retangulo1.altura = sc.nextDouble();

        System.out.print("Width: ");
        retangulo1.largura = sc.nextDouble();

        System.out.printf("This is the area of rectangle: %.2f%n", retangulo1.calcularArea(retangulo1.largura, retangulo1.altura));

        System.out.printf("This is the perimeter of rectangle: %.2f%n", retangulo1.calcularPerimetro(retangulo1.largura, retangulo1.altura));;

        System.out.printf("This is the diagonal of rectangle: %.2f%n", retangulo1.calcularDiagonal(retangulo1.largura, retangulo1.altura));
    }
}