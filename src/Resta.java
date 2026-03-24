package calc_e9;

public class Resta extends Operacion {
    
    public Resta(double n1, double n2) {
        super(n1, n2); 
    }

    @Override
    public double ejecutar() {
        return num1 - num2; // 2. Usa num1 y num2 como en tu clase Operacion
    }
}