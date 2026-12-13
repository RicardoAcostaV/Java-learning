# Day 03 — Collections, Inheritance and Polymorphism

## Learning Objectives

    [ ] Dominar arreglos de objetos y ArrayList.
    [ ] Comprender genéricos, for-each e iteradores.
    [ ] Aprender a utilizar HashMap.
    [ ] Comprender la herencia y las relaciones IS-A.
    [ ] Utilizar extends, super y protected.
    [ ] Distinguir sobrecarga y sobrescritura.
    [ ] Comprender polimorfismo y enlace dinámico.
    [ ] Comprender clases abstractas y conversiones de tipos.
    [ ] Implementar un sistema de gestión de empleados.
## Collections
    Las colecciones pueden almacenar un numero arbitrario de elementos, y cada elemento es un objeto

### Arrays of Objects


### ArrayList
    java.util.ArrayList
    Libreria collection para para crear arreglos dinamicos

    add,get,set,remove,contains,isEmpty,clear

### Generics
    Se refiere a parametrizar los arreglos desde el inicio con los tipos de datos que va a manejar el arreglo en todo el codigo.
    Si no se usa genericos el arreglo puede guardar datos de cualquier tipo, pero se tendria que usar cast

    No aceptan los tipos primitivos, se necesita la "clase envoltorio": 
    Primitivo	Clase envoltorio
    int	Integer
    double	Double
    float	Float
    long	Long
    char	Character
    boolean	Boolean

### Iterators
    Se puede recorrer con un for completo(int i = 0; i < arreglo.size(), i++)
    o con un for-each for(Tipo c: arreglo)

    Con un iterator:
        import java.util.Iterator;

        Iterator<BankAccount> it = accounts.iterator();

            while(it.hasNext()){
            BankAccount account = it.next();

            System.out.println(account.getBalance());
        }


### HashMap
    Estructura de datos de key/value, 
    import java.util.HashMap;

    HashMap<Integer, BankAccount> accounts = new HashMap<>();

    accounts.put(1001, account1);
    accounts.put(1002, account2);

    BankAccount account = accounts.get(1001);

## Inheritance
    Mecanismo que nos da una solucion a la duplicacion de clases, nos permite definir una clase como la extension de otra

### Superclasses and Subclasses
    La clase de la cual otras heredan es llamada superclase y las que heredan son sublcases
    Es posible crear jerarquias con subclases como superclases de mas subclases

### IS-A vs. HAS-A
    IS-A(es un): Criterio de herencia, por ejemplo la superclase vehiculo <es un> subclase carro
    HAS-A(tiene un): Criterio de composicion, por ejemplo la superclase carro <tiene un> subclase motor

### Access Modifiers

    Modificador	Misma-clase	Mismo paquete	Subclase externa	Otras clases externas
    public	        Sí	        Sí	              Sí	Sí
    protected	    Sí	        Sí	              Sí*	No
    Sin modificador	Sí	        Sí	              No	No
    private	        Sí	        No	              No	No

* El acceso protected desde una subclase de otro paquete tiene restricciones adicionales respecto a la referencia utilizada.

Aunque exista herencia, generalmente recomiendo mantener los atributos como private y proporcionar métodos de acceso cuando sean necesarios.

La herencia no debería romper la encapsulación.
### Constructors and super
    La palabra resevada super es una instruccion para los constructores de las subclases, es una llamada al constructor de la superclase

## Polymorphism

### Method Overriding
### Dynamic Dispatch
### Upcasting and Downcasting
### Abstract Classes

## UML Class Diagrams

## Exercises

## Laboratory 03

## Errors and Solutions

## Conclusions

## Self-assessment

Score: /10