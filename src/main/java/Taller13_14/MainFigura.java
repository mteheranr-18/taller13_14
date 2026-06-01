/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Taller13_14;

/**
 *
 * @author Miguel
 */
public class MainFigura {

    public static void main(String[] args) {

        Figura rectangulo = new Rectangulo(5,4);
        Figura triangulo = new Triangulo(6,3);

        System.out.println("Área Rectángulo: "
                + rectangulo.calcularArea());

        System.out.println("Área Triángulo: "
                + triangulo.calcularArea());
    }
}