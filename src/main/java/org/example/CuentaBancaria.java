package org.example;

public abstract class CuentaBancaria {
    protected String nroCuenta;
    protected String titular;
    protected double saldo;
    protected double IVA;


    public CuentaBancaria(String nroCuenta, String titular, double saldoInicial, double IVA){
        this.nroCuenta = nroCuenta;
        this.titular = titular;
        this.IVA = IVA;
        this.saldo = saldoInicial;
        if(IVA <0){
            System.out.println("El IVA no puede ser negativo");
        }
        if(saldoInicial <= 0){
            System.out.println("El saldo no puede ser 0 o negativo");
        }
    }

    public String getNroCuenta() {
        return nroCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getIVA() {
        return IVA;
    }

    //METODOS GENERAL

    public abstract void depositar(double monto);
    public abstract void retirar(double monto);
    public abstract void aplicarIVA();
    public abstract String info();

}


