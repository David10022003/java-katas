package com.programacion.reactiva;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private CuentaBancaria cuentaBancaria;
    private CuentaBancaria cuentaBancaria2;

    public Main() {
        cuentaBancaria = new CuentaBancaria("David", "1234567890");
        cuentaBancaria2 = new CuentaBancaria("Claude", "0987654321");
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
    }
}