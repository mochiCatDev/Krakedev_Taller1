package clearminds.cuentas.test;
import clearminds.cuentas.Cuenta;;

public class TestCuenta {
    public static void main(String[] args) {
        // Creación de instancias de diferentes constructores
        Cuenta cuenta1 = new Cuenta("03476"), cuenta2 = new Cuenta("03476", "C", 98), cuenta3 = new Cuenta("03476");

        cuenta1.setSaldo(1000.50);
        cuenta1.setTipo("A");

        cuenta2.setSaldo(250.00);
        
        cuenta3.setTipo("B");
        cuenta3.setSaldo(500.00);

        // Visualización inicial
        System.out.println("------------ Valores Iniciales ------------");
        cuenta1.imprimir();
        cuenta2.imprimir();
        cuenta3.imprimir();
    }
}
