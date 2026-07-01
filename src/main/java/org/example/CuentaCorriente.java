package org.example;

public class CuentaCorriente extends CuentaBancaria{

    private double limiteSobregiro;
    private double tasaInteres = 0.0;

    public CuentaCorriente(String nroCuenta, String titular, double saldoInicial, double IVA, double limiteSobregiro) {
        super(nroCuenta, titular, saldoInicial, IVA);
        this.limiteSobregiro = limiteSobregiro;
        if (tasaInteres < 0) {
            System.out.println("Tasa inválida");
        }
    }

    public double getLimiteSobregiro() {
        return limiteSobregiro;
    }

    public double getTasaInteres() {
        return tasaInteres;
    }

    @Override
    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Depositado: " + monto + " Saldo: " + saldo);
        } else {
            System.out.println("Monto inválido");
        }
    }

    @Override
    public void retirar(double monto) {
        if (monto > 0 && monto <= (saldo + limiteSobregiro)) {
            saldo -= monto;
            System.out.println("Retiro: " + monto + " Saldo: " + saldo);
        } else {
            System.out.println("Saldo insuficiente");
        }
    }

    @Override
    public void aplicarIVA() {
        System.out.println("No aplica IVA");
    }

    @Override
    public String info() {
        return "Cuenta: " + getNroCuenta() +
                " Titular: " + getTitular() +
                " Saldo: " + saldo +
                " Sobregiro: " + limiteSobregiro;
    }

    public void aplicarInteres() {
        double interes = saldo * tasaInteres;
        saldo += interes;
        System.out.println("Interes: " + interes + " Saldo: " + saldo);
    }
}
