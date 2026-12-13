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

### Superclasses and Subclasses
### IS-A vs. HAS-A
### Access Modifiers
### Constructors and super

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