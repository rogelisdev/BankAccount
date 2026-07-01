package org.example;

public class CuentaEmpresarial extends CuentaBancaria{
    private double limiteSobregiro = 50000;
    private double porcentajeComisionSobregiro = 5.0;

    public CuentaEmpresarial(String nroCuenta, String titular, double saldoInicial, double IVA,  double limiteSobregiro, double porcentajeComisionSobregiro) {
        super(nroCuenta, titular, saldoInicial, IVA);
        this.limiteSobregiro = limiteSobregiro;
        this.porcentajeComisionSobregiro = porcentajeComisionSobregiro;
    }

    public CuentaEmpresarial(String nroCuenta, String titular, double saldoInicial, double IVA) {
        super(nroCuenta, titular, saldoInicial, IVA);
    }

    public double getLimiteSobregiro() {
        return limiteSobregiro;
    }

    public double getPorcentajeComisionSobregiro() {
        return porcentajeComisionSobregiro;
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
            System.out.println("Retiro exitoso");

            if (saldo < 0) {
                double sobregiro = -saldo;
                double comision = sobregiro * (porcentajeComisionSobregiro / 100);
                saldo -= comision;
                System.out.println("Comision por sobregiro: " + comision);
            }

            System.out.println("Nuevo saldo: " + saldo);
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
                " Limite: " + limiteSobregiro +
                " Comision: " + porcentajeComisionSobregiro;
    }

    public void aplicarInteres() {
        System.out.println("No genera interes");
    }
}
