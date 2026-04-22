package conectores;

public class CuentaBancaria {
    private String titular;
    private double saldo;
    private int cantidadDepositos;
    private int cantidadExtracciones;

    public CuentaBancaria(String titular){
        this.titular = titular;
        this.saldo = 0;
    }
    public String getTitular(){
        return titular;
    }
    public double getSaldo(){
        return saldo;
    }
    public int getCantidadDepositos(){
        return cantidadDepositos;
    }
    public int getCantidadExtracciones(){
        return cantidadExtracciones;
    }
    public void depositar(double cantidad){
        saldo += cantidad;
        cantidadDepositos++;
    }
    public boolean extraer(double cantidad){
        if (saldo >= cantidad) {
            saldo -= cantidad;
            cantidadExtracciones++;
            return true;
        }
        return false;
    }
    public String toString(){
        return "Titular: " + titular +
               ", Saldo: " + saldo +
               ", Depositos: " + cantidadDepositos +
               ", Extracciones: " + cantidadExtracciones;
    }
}
