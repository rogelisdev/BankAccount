package org.example;

public class CuentaAhorro extends CuentaBancaria{

    private String fechaApertura;

    public CuentaAhorro(String nroCuenta, String titular, double saldoInicial, double IVA, String fechaApertura) {
        super(nroCuenta, titular, saldoInicial, IVA);
        this.fechaApertura = fechaApertura;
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
        if (monto > 0 && monto <= saldo) {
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
                " Fecha: " + fechaApertura;
    }

    public void aplicarInteres() {
        double interes = saldo * IVA;
        saldo += interes;
        System.out.println("Interes: " + interes + " Saldo: " + saldo);
    }
}

