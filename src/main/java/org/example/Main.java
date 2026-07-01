package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        CuentaAhorro ahorro = new CuentaAhorro("001", "Juan", 15000, 0.025, "2026-07-11");
        ahorro.depositar(5000);
        ahorro.retirar(2000);
        ahorro.aplicarInteres();
        System.out.println(ahorro.info());

        System.out.println("----------");

        CuentaCorriente corriente = new CuentaCorriente("002", "Maria", 20000, 0.0, 10000);
        corriente.depositar(3000);
        corriente.retirar(25000);
        corriente.aplicarInteres();
        System.out.println(corriente.info());

        System.out.println("----------");

        CuentaEmpresarial empresarial = new CuentaEmpresarial("003", "EmpresaX", 10000, 0.0);
        empresarial.depositar(5000);
        empresarial.retirar(40000);
        empresarial.retirar(30000);
        empresarial.aplicarInteres();
        System.out.println(empresarial.info());
    }
}
