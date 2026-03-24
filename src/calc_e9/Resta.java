
import calc_e9.Operacion;

public class Resta extends Operacion {
    
    public Resta(double n1, double n2) {
        super(n1, n2); // Esto es obligatorio para que funcione la herencia
    }

    @Override
    public double ejecutar() {
        return num1 - num2;
    }
}