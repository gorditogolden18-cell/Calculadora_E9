
package calc_e9;

import java.util.Scanner;

public class Calc_E9 {

    
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        System.out.println("--- Calculadora Pro ---");
        System.out.print("Número 1: ");
        double n1 = sc.nextDouble();
        System.out.print("Número 2: ");
        double n2 = sc.nextDouble();

        System.out.println("\nElija operación: \n1. Sumar \n2. Restar");
        int opcion = sc.nextInt();

        Operacion op = null;

        // Instanciamos la clase hija según la elección
        if (opcion == 1) {
           // op = new Suma(n1, n2);
        } else if (opcion == 2) {
            //op = new Resta(n1, n2);
        } else {
            System.out.println("Opción inválida.");
            return;
        }

        System.out.println("Resultado: " + op.ejecutar());
        
    }
    
}
