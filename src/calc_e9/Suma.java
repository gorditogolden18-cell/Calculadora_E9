package calc_e9;

public class Suma extends Operacion {
    
    public Suma(double n1, double n2) {
        super(n1, n2); // Esto soluciona el error rojo en el constructor
    }

    @Override
    public double ejecutar() {
        return num1 + num2;
    }
}