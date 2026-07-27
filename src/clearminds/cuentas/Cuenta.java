package clearminds.cuentas;

public class Cuenta {
    private String id;
    private String tipo;
    private double saldo;

    // constructores
    public Cuenta(String id) { this.id = id; }
    public Cuenta(String id, String tipo, double saldo) {
        this.id = id;
        this.tipo = tipo;
        this.saldo = saldo;
    }

    // getters
    public String getId() { return id; }
    public String getTipo() { return tipo; }
    public double getSaldo() { return saldo; }

    // setters
    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }

    // métodos
    public void imprimir() {
        System.out.println("************************************");
        System.out.println("               Cuenta               ");
        System.out.println("************************************");
        System.out.println("Número de Cuenta: %s".formatted(id));
        System.out.println("Tipo: %s".formatted(tipo));
        System.out.println("Saldo: %.2f".formatted(saldo));
        System.out.println("************************************");
    }

    public void imprimirConMiEstilo() {
        System.out.println("+----------------------------------+");
        System.out.println("|              Cuenta              |");
        System.out.println("+----------------------------------+");
        System.out.println("| Número de Cuenta: %-14s |".formatted(id));
        System.out.println("| Tipo: %-26s |".formatted(tipo));
        System.out.println("| Saldo: %-25.2f |".formatted(saldo));
        System.out.println("+-----------------------------------");
    }
}
