package com.programacion.reactiva;

import java.awt.image.AreaAveragingScaleFilter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ReporteTransacciones {

    private ArrayList<Transaccion> transacciones;
    public ReporteTransacciones(ArrayList<Transaccion> transacciones) {
        this.transacciones = transacciones;
    }

    public double obtenerMontoTotal() {
        double montoTotal = 0.0;
        for(Transaccion transaccion : transacciones) {
            //Calcular monto total
            montoTotal += transaccion.getMonto();
        }
        return montoTotal;
    }

    public Transaccion obtenerMayorMonto() {
        if (transacciones.isEmpty())
            return  null;
        Transaccion mayorMonto = transacciones.getFirst();
        for(Transaccion transaccion : transacciones)
            if(transaccion.getMonto() > mayorMonto.getMonto())
                mayorMonto = transaccion;

        return mayorMonto;
    }

    public ArrayList<Transaccion> obtenerMayor10M() {
        ArrayList<Transaccion> mayor10m = new ArrayList<>();
        for(Transaccion transaccion : transacciones)
            if (transaccion.getMonto() > 10000000)
                mayor10m.add(transaccion);
        return mayor10m;
    }

    public HashMap<String, Double> obtenerTotalPorCliente() {
        HashMap<String, Double> dicTotalCliente = new HashMap<>();

        for(Transaccion transaccion : transacciones) {
            if (dicTotalCliente.containsKey(transaccion.getCliente()))
                dicTotalCliente.put(transaccion.getCliente(), dicTotalCliente.get(transaccion.getCliente()) + transaccion.getMonto());
            else
                dicTotalCliente.put(transaccion.getCliente(), transaccion.getMonto());
        }
        return dicTotalCliente;
    }

    public Transaccion[] obtenerTop3() {
        Transaccion[] top3 = new Transaccion[3];
        for (Transaccion transaccion : transacciones) {
            //Top 3 montos mas altos
            if(top3[0] == null || top3[0].getMonto() < transaccion.getMonto()){
                top3[2] = top3[1];
                top3[1] = top3[0];
                top3[0] = transaccion;
            }
            else if(top3[1] == null || top3[1].getMonto() < transaccion.getMonto()){
                top3[2] = top3[1];
                top3[1] = transaccion;
            }
            else if(top3[2] == null || top3[2].getMonto() < transaccion.getMonto())
                top3[2] = transaccion;
        }
        return top3;
    }

    public void setTransacciones(ArrayList<Transaccion> transacciones) {
        this.transacciones = transacciones;
    }

    public String obtenerResumenTransacciones() {
        String salida = "";
        for (Transaccion transaccion : transacciones)
            salida += "Transacción: " + transaccion.getCliente() + " $" + String.format("%,.2f%n", transaccion.getMonto()) + "\n";
        return salida;
    }
}
