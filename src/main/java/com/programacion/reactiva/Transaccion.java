package com.programacion.reactiva;

public class Transaccion {
    private final String cliente;
    private final double monto;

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
