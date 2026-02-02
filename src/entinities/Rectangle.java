package entinities;

public class Rectangle {
    public double altura;
    public double largura;

    public static double calcularArea(double altura, double largura){
    return altura * largura;
    }
    public static double calcularPerimetro (double altura, double largura){
        return 2 * (altura + largura);
    }
    public static double calcularDiagonal (double altura, double largura){
        return Math.hypot(altura, largura);
    }

}
