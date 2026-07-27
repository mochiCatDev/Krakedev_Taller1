package clearminds.cuentas.test;
import clearminds.cuentas.Cuenta;;

public class TestCuenta {
    public static void main(String[] args) {
        // Creación de instancias de diferentes constructores
        Cuenta cuenta1 = new Cuenta("03476");
        Cuenta cuenta2 = new Cuenta("03477", "C", 98);
        Cuenta cuenta3 = new Cuenta("03478");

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

        // Cuentas Adicionales
        Cuenta cuenta4 = new Cuenta("03479", "C", 560.00);
        Cuenta cuenta5 = new Cuenta("03480", "A", 1200.00);
        Cuenta cuenta6 = new Cuenta("03481", "B", 702.00);

        System.out.println("\n-------- Cuentas Adicionales ---------");
        cuenta4.imprimirConMiEstilo();
        cuenta5.imprimirConMiEstilo();
        cuenta6.imprimirConMiEstilo();
    }
}
