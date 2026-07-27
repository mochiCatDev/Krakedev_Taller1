package clearminds.cuentas;

public class Cuenta {
    private String id;
    private String tipo;
    private double saldo;

    // getters
    public String getId() { return id; }
    public String getTipo() { return tipo; }
    public double getSaldo() { return saldo; }

    // setters
    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }
}
