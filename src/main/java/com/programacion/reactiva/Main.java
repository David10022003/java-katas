package com.programacion.reactiva;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class Main {

    public static void main(String[] args) {

        //Variables
        final CuentaBancaria cuentaBancaria = new CuentaBancaria("David", "1234567890");
        final CuentaBancaria cuentaBancaria2 = new CuentaBancaria("Claude", "0987654321");
        ArrayList<Transaccion> transacciones = new ArrayList<>();
        ReporteTransacciones reporte;

        //Depositar 100000
        cuentaBancaria.depositar(100000);
        //Retirar 30000
        cuentaBancaria.retirar(30000);
        //Retirar 80000
        cuentaBancaria.retirar(80000);
        //Depositar -500
        cuentaBancaria.depositar(-500);
        //Depositar cuenta 2
        cuentaBancaria2.depositar(5000);
        //Retirar cuenta 2
        cuentaBancaria2.retirar(10000);
        //Retirar cuenta 2
        cuentaBancaria2.retirar(500);

        //Crear transacciones
        /*for (int i = 0; i<4; i++) {
            transacciones.add(new Transaccion("Pepito", 1000000 + Math.random() * (20000000 - 1000000 + 1) ));
            transacciones.add(new Transaccion("Oracio",1000000 + Math.random() * (20000000 - 1000000 + 1)  ));
            transacciones.add(new Transaccion("Pedro", 1000000 + Math.random() * (20000000 - 1000000 + 1) ));
            transacciones.add(new Transaccion("Pablo", 1000000 + Math.random() * (20000000 - 1000000 + 1) ));
            transacciones.add(new Transaccion("Claude", 1000000 + Math.random() * (20000000 - 1000000 + 1) ));
        }*/

        transacciones.add(new Transaccion("Pepito", 1000000 + Math.random() * (20000000 - 1000000 + 1) ));
        transacciones.add(new Transaccion("Oracio",1000000 + Math.random() * (20000000 - 1000000 + 1)  ));

        reporte = new ReporteTransacciones(transacciones);


        System.out.println("-----------------------------------------------------------------------");

        System.out.println(reporte.obtenerResumenTransacciones());
        System.out.println("-----------------------------------------------------------------------");

        System.out.printf("Monto total: %,.2f%n", reporte.obtenerMontoTotal());
        System.out.println("-----------------------------------------------------------------------");

       Transaccion mayorMonto = reporte.obtenerMayorMonto();
       if (mayorMonto == null)
           System.out.println("No hay transacciones realizadas");
       else
            System.out.printf("Transacción más grande: " +mayorMonto.getCliente() + " $ %,.2f%n", mayorMonto.getMonto());
       System.out.println("-----------------------------------------------------------------------");

        System.out.println("Superan 10 millones: ");
        ArrayList<Transaccion> mayor10m = reporte.obtenerMayor10M();
        if (mayor10m.isEmpty())
            System.out.println("No hay transacciones realizadas");
        else
            for (Transaccion t : mayor10m)
                System.out.printf(t.getCliente() + " $" + "%,.2f%n", t.getMonto());
        System.out.println("-----------------------------------------------------------------------");

        HashMap<String, Double> totalCliente = reporte.obtenerTotalPorCliente();
        if (totalCliente.isEmpty())
            System.out.println("No hay transacciones realizadas");
        else {
            System.out.println("Total por cliente: ");
            for(Map.Entry<String, Double> transaccion : totalCliente.entrySet())
                System.out.printf(transaccion.getKey() + " $" + "%,.2f%n", transaccion.getValue());
        }
        System.out.println("-----------------------------------------------------------------------");

        Transaccion[] top3montos = reporte.obtenerTop3();
        System.out.println("Top 3 montos mas altos: ");
        for (Transaccion top3monto : top3montos) {
            if(top3monto == null)
                continue;
            System.out.printf(top3monto.getCliente() + " $" + "%,.2f%n", top3monto.getMonto());
        }
        System.out.println("-----------------------------------------------------------------------");
    }
}