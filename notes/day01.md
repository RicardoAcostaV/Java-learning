# Day 01 — Java Fundamentals

Date: December 7, 2026

## Objetivos

## Conceptos teóricos
-Objetos
-Metodos
-Clases
-Parametros

-Fields
-Constructors
-Parameters
-Methods
-Assignment and conditional statement
### Definición
La poo describe un modelo de alguna parte del mundo, con objetos que describen este modelo o problema. Los objetos son categorizados y las clases describen todos los objetos de ese tipo especifico.
Los objetos son creados de las clases. La clase describe el tipo de objeto y los objetos representan instancias individuales de la clase

Nos podemos comunicar con los objetos usando metodos en ellos.

Lo metodos pueden tener parametros para que tengan informacion adicional para alguna tarea

"Multiple instances": Varios objetos similares para una misma clase

"State": Loa objetos tienen "state"/estado, es el conjunto de valores que tienen sus atributos/propiedades en un momento especifico

Todas los objeto comparten los mismos "fields"/campos, que son definidos en la clase, asi como los metodos

Constructor: Metodo que se llama igual que la clase, no devuelve nada, ni void y se ejecuta una sola vez. Es para inicializar la clase

-Mutator methods: son los metoods que cambian los estados de los objetos

### Ejemplo


clase Circulo:
    int diametro
    int x
    int y
    string color
    bool esVisible

circulo1: Circulo
    50
    0
    0
    azul
    true

## Diferencias entre C y Java

Para lograr lo mismo en c tienes que definir diferentes estructuras y funciones por separado, las cuales no estan asignadas esclusivamente para alguna clase en particular, sino son generales, en java los datos y las operaciones se agrupan en una clase


## Ejercicios realizados
-Calculator
-HelloWorld
-Producto
-Lab01-TicketMachine

## Errores encontrados

| Error | Causa | Solución |
|---|---|---|
| | | |

## Preguntas pendientes

## Conclusiones

## Autoevaluación

1	¿Qué es un paradigma de programación?	4
    Enfoque o estilo para resolver o programar soluciones

2	¿Cuál es la diferencia entre una clase y un objeto?	4
    La clase define el tipo de lo que va a ser cada objeto, y los objetos representan una instancia individual de la clase

3	¿Qué es el estado de un objeto?	4
    Los valores que tiene un objeto en un momento especifico
    

4	¿Cuál es la diferencia entre un campo y un parámetro?	4
    El campo guarda datos y caracteristicas, los metodos las acciones o comportamiento de los objetos

5	¿Qué es un constructor y qué características posee?	4
    Un constructor es necesario para la creacion y primera interaccion del objeto, se le tienen que asignar estados base a los campos

6	¿Qué diferencia existe entre public y private?	4
    Public permite acceder a los datos o metodos desde el codigo principal, en cambio los datos private tienen que ser accedidos desde un metodo publico

7	¿Qué representa this?	4
    Hace enfasis de que se trata del objeto ejecutado en ese momento y evita mezclar parametros con campos

8	Explica las diferencias entre JVM, JDK y JRE.	4
    JVM: es la maquina virtual, lee y ejecuta el codigo compilado
    JRE: El paquete minimo para ejecutar aplicaciones hechas con java
    JDk:Es el paquete completo para programar y desarrollar java

9	¿Qué sucede al ejecutar javac?	4
    Genera el archivo .class que son los bytecodes especiales para la maquina virtual que puede ejcutar cualquier dispositivo y SO.

10	¿Cuál es la diferencia entre un método de acceso y uno de modificación?
    Un metodo de acceso solo es para leer el valor de un campo sin cambiarlo, uno de modificacion altera el valor privado
Calificación: /10