/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calc_e9;

/**
 *
 * @author Pc5-27
 */
public abstract class Operacion {
     protected double num1;
     protected double num2;

    public Operacion(double n1, double n2) {
        this.num1 = n1;
        this.num2 = n2;
    }

    public abstract double ejecutar();
}
