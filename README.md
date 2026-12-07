# ICC-Practica03-JRamos


### Introducción a Ciencias de la Computación
#### Autor: Jennyfer Ramos Montes
#### Profesor: Salvador López Mendoza
#### Ayudante: Yanahí Demerio Torres
#### Ayudante de Laboratorio: Rosa Victoria Villa Padilla


## Objetivo
El objetivo de sta practica es que el alumno ejercite el trabajo con arreglos de objetos
mediante la creación y manipulación de los mismos en el desarrollo de un problema cuya
solución requiere un arreglo de objetos.
## Descripción general
Escribe un programa que simule, de manera muy simple, una contestadora de teléfono con
capacidad para 10 mensajes. Lo que debe hacer es guardar mensajes en ella, “leerlos” (es
decir, mostrarlos) en el orden en que se reciben y marcarlos como borrados.

## Estructura de carpetas
/JRamos/practica03/src/icc/

## Mensaje.java

Este programa define la clase `Mensaje`, que representa un mensaje de la
contestadora. Guarda el cuerpo del mensaje en el atributo `contenido` y
guarda si ya fue escuchado o no en el atributo `escuchado`.

La clase tiene:

- Un constructor que recibe el contenido del mensaje y deja `escuchado`
  en `false`.
- Un constructor por omisión que crea un mensaje vacío y no escuchado.
- Métodos de acceso (`get`) y modificación (`set`) para los dos atributos.
- El método `escuchar()`, que devuelve el cuerpo del mensaje y cambia
  `escuchado` a `true`.
- El método `fueEscuchado()`, que devuelve el valor actual de `escuchado`.

---

## Contestadora.java

Este programa define la clase `Contestadora`, que simula una contestadora
telefónica. Usa un arreglo de objetos `Mensaje[]` para guardar los mensajes.

La clase tiene:

- Un constructor por omisión que crea una contestadora con capacidad para
  10 mensajes.
- Un constructor que recibe la capacidad de la contestadora.
- El método `agregarMensaje(Mensaje mensaje)`, que agrega el mensaje en la
  primera casilla que esté nula o que ya haya sido escuchada. Si no hay
  espacio, imprime `La Contestadora esta llena!`.
- El método `escucharMensaje()`, que muestra el mensaje más reciente que
  no se haya escuchado. Si no hay, lo indica.
- El método `escucharMensajes()`, que muestra todos los mensajes no nulos
  y no escuchados, y al final indica cuántos se escucharon o si no hay
  mensajes.
- El método `main`, que muestra un menú con las opciones:
  1. Agregar mensaje
  2. Revisar mensaje reciente
  3. Revisar mensajes
  4. Salir

---

## Compilación y ejecución

```bash
javac Mensaje.java
javac Contestadora.java
java Contestadora
