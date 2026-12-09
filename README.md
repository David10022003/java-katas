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

## Cuánto tiempo te tomó cada kata y en qué parte te bloqueaste, si te pasó. Eso me dice mucho para calibrar el bloque A.
Rta: Para la kata 1, me tomó aproximadamente 20 minutos y no tuve ningún bloqueo, intente ver formas de optimizar mejor el código y aplicar mejores practicas.
Para la kata 2, me demoré entre 1 hora y hora y media, repasé ciclos, estructuras, al principio fué dicifil hacer todos esos ciclos sabiendo
que hay formas de evitarlos pero es lo que pide el ejercicio, siento que el flujo puede estar mejor estructurado con códigos de respuesta pero no vale la
pena ya que solo es la clase y el main, tuve que buscar un poco documentación de Hashmap porque sabía que era un diccionario pero 
no tenia claros como se llamaban los metodos que iba a utilizar y que era lo que recibian y devolvian, me quede estancado tratando de imprimir el
hashmap pero luego busque y encontré que se puede imprimir directo, no como los arrays y las listas. De resto sentí muy bien el ejercicio,
diría que es facil y me ayudó a repasar fundamentos de java en cuanto a estructuras de datos y sintaxis.