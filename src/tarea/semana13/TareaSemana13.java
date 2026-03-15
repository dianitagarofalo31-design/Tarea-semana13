/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea.semana13;

/**
 *
 * @author GF65
 */
public class TareaSemana13 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    double baseRectangulo = 22.5;
    double alturaRectangulo = 9.0;
    double resultado = calcularAreaRectangulo(baseRectangulo, alturaRectangulo);
    System.out.println("El area del rectangulo con base" + baseRectangulo + "y altura" + alturaRectangulo + "es:" + resultado);
    }
    public static double calcularAreaRectangulo(double base, double altura) {
        double area = base * altura;
        return area;
    }
    
}
