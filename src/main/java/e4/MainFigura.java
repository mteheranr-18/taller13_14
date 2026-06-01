/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package e4;

/**
 *
 * @author Miguel
 */
public class MainFigura {

    public static void main(String[] args) {

        Figura f1 = new Circulo(5);
        Figura f2 = new Rectangulo(4,8);

        f1.calcularArea();
        f2.calcularArea();
    }
}