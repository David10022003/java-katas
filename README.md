# java-katas

## ¿Por qué los atributos son privados?
Rta: Para que desde otro componente que no es la clase CuentaBancaria no se puedan modificar,
y así mantener la integridad de los datos y aplicar controles de supervisión y metodoso oficiales 
de modificación.

## ¿Qué podría salir mal si saldo fuera público?
Rta: Cualquier persona podría modificar el saldo de su cuenta sin una previa verificación e 
intentar generar fraude inflando su saldo.

## ¿Por qué no hay setSaldo()?
Rta: Porque la clase CuentaBancaria cuenta con los metodos oficiales para realizar la 
modificación de saldo que es mediante depositar y retirar, al hacer esto los metodos 
hacen verificaciones de calidad, por lo que otra clase externa no debería modificar el 
saldo si no es mediante estos metodos que mantienen la consistencia de la información y su 
integridad.
