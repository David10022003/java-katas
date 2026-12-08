package com.programacion.reactiva;

public class Transaccion {
    private String cliente;
    private double monto;

    public Transaccion(String cliente, double monto) {
        this.cliente = cliente;
        this.monto = monto;
    }



    public String getCliente() {
        return cliente;
    }
    public double getMonto() {
        return monto;
    }
}
