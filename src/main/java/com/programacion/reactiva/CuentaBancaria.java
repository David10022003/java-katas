package com.programacion.reactiva;

public class CuentaBancaria {

    private String titular;
    private String numeroCuenta;
    private double saldo;

    public CuentaBancaria(String titular, String numeroCuenta) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = 0;
    }

    public boolean depositar(double monto) {
        if(monto <= 0) {
            System.out.println("El monto monto para depositar debe ser mayor a 0");
            return false;
        }
        saldo += monto;
        System.out.println("Deposito exitoso:" + consultarSaldo());
        return true;
    }

    public boolean retirar(double monto) {
        if(monto <= 0 || monto > saldo) {
            System.out.println("Debe ingresar un monto valido para retirar o tiene saldo insuficiente");
            return false;
        }
        saldo -= monto;
        System.out.println("Retiro exitoso:" + consultarSaldo());
        return true;
    }

    public String consultarSaldo() {
        return "Cuenta " + numeroCuenta + " - " + titular+ ": $" + String.valueOf(saldo);
    }

    public String getTitular() {
        return titular;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }



}
