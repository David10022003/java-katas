package com.programacion.reactiva;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private CuentaBancaria cuentaBancaria;
    private CuentaBancaria cuentaBancaria2;
    private ArrayList<Transaccion> transacciones;

    public Main() {
        cuentaBancaria = new CuentaBancaria("David", "1234567890");
        cuentaBancaria2 = new CuentaBancaria("Claude", "0987654321");
        transacciones = new ArrayList<>();
    }

    public static void main(String[] args) {
        Main main = new Main();
        //Depositar 100000
        main.cuentaBancaria.depositar(100000);
        //Retirar 30000
        main.cuentaBancaria.retirar(30000);
        //Retirar 80000
        main.cuentaBancaria.retirar(80000);
        //Depositar -500
        main.cuentaBancaria.depositar(-500);
        //Depositar cuenta 2
        main.cuentaBancaria2.depositar(5000);
        //Retirar cuenta 2
        main.cuentaBancaria2.retirar(10000);
        //Retirar cuenta 2
        main.cuentaBancaria2.retirar(500);

        //Crear transacciones
        for (int i = 0; i<4; i++) {
            main.transacciones.add(new Transaccion("Pepito", Math.random() * (20000000 - 1000000 + 1) ));
            main.transacciones.add(new Transaccion("Oracio",Math.random() * (20000000 - 1000000 + 1)  ));
            main.transacciones.add(new Transaccion("Pedro", Math.random() * (20000000 - 1000000 + 1) ));
            main.transacciones.add(new Transaccion("Pablo", Math.random() * (20000000 - 1000000 + 1) ));
            main.transacciones.add(new Transaccion("Claude", Math.random() * (20000000 - 1000000 + 1) ));
        }

        double montoTotal = 0;
        ArrayList<Transaccion> superan10M = new ArrayList<>();
        HashMap<String, Double> totalPorCliente = new HashMap<>();
        double[] top3montos = {0,0,0};
        System.out.println("-----------------------------------------------------------------------");
        for(Transaccion transaccion : main.transacciones) {

            System.out.println("Transacción: " + transaccion.getCliente() + " $" + transaccion.getMonto());
            //Calcular monto total
            montoTotal += transaccion.getMonto();

            //Obtener mayores a 10 millones
            if(transaccion.getMonto() > 10000000)
                superan10M.add(transaccion);

            //Obtener total por cliente
            if(totalPorCliente.containsKey(transaccion.getCliente()))
                totalPorCliente.put(transaccion.getCliente(), totalPorCliente.get(transaccion.getCliente()) + transaccion.getMonto());
            else
                totalPorCliente.put(transaccion.getCliente(), transaccion.getMonto());

            //Top 3 montos mas altos
            if(top3montos[0] < transaccion.getMonto()){
                top3montos[2] = top3montos[1];
                top3montos[1] = top3montos[0];
                top3montos[0] = transaccion.getMonto();
            }
            else if(top3montos[1] < transaccion.getMonto()){
                top3montos[2] = top3montos[1];
                top3montos[1] = transaccion.getMonto();
            }
            else if(top3montos[2] < transaccion.getMonto())
                top3montos[2] = transaccion.getMonto();
        }
        System.out.println("-----------------------------------------------------------------------");
        System.out.println("Monto total: " + montoTotal);
        System.out.println("-----------------------------------------------------------------------");
        System.out.println("Transacción más grande: " +top3montos[0]);
        System.out.println("-----------------------------------------------------------------------");
        System.out.println("Superan 10 millones: ");

        for (Transaccion t : superan10M) {
            System.out.println(t.getCliente() + " $" + t.getMonto());
        }
        System.out.println("-----------------------------------------------------------------------");
        System.out.println("Total por cliente: ");
        System.out.println(totalPorCliente);

        System.out.println("-----------------------------------------------------------------------");
        System.out.println("Top 3 montos mas altos: ");
        for (int i = 0; i<top3montos.length; i++) {
            System.out.println(top3montos[i]);
        }
        System.out.println("-----------------------------------------------------------------------");
    }
}