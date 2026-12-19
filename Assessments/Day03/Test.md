# Theory test

## Diferencia entre un arreglo y un ArrayList
    Un arreglo es estatico de tamaño fijo y el arrayList en java es de tamaño variable

## Qué son los genericos y que problema resuelven?
    Se refiere a la parametrizacion de los ArrayList desde la declaracion para definir el tipo de los datos a guardar

## Qué es un iterador y cuando combiene usarlo?
    Es un objeto de una libreria de java que permite iterar una colección de forma segura para eliminar elementos.
    Tiene diferentes métodos para el manejo de las colecciones
 
## Qué diferencia existe entre ArrayList y HashMap?
    Son diferentes estructuras de datos, los ArrayList funcionan mediante iteradores y se forman de manera lineal y secuencial. Mientras que los HashMap son estructuras con una key y un value, los valores se tienen que acceder con una llave especifica si o si.

## Qué es la herencia y cuándo debemos utilizarla?
    Es un mecanismo cuando otras clases pueden o dependen de otra para evitar la repeticion y mejorar el codigo, esta dependencia es para crear subclases las cuales comparten los field y methods de las superclases.

## Diferencias entre sobrecarga y sobrescritura
    La sobrecarga es cuando tratamos con dos metodos que comparten el mismo nombre en una clase, pero se decide cual usar dependiendo la diferencia en el paso de parametros,
    La sobrescritura esta relacionada con la herencia, se trata cuando las subclases comparten un método declarado en una superclase generalmente de manera abstracta pero cada subclase define lo que este método va a hacaer para sus objetos

## Polimorfismo y enlace dinámico
    El polimorfismo es la capacidad de un objeto o método de adoptar múltiples formas, permitiendo tratarlos de diferentes maneras según la referencia
    El enlace dinámico es cuando java decide en tiempo de ejecución que versión de un método sobrescrito usar.

## Diferencias entre un tipo estático y dinámico
    El tipo estatico se decide desde el codigo fuente en la declaracion
    El dinámico se escoge en tiempo de ejecución según el tipo del objeto

## Qué son upcasting y downcasting?
    El upcasting es tratar a los objetos hijos como su forma general(clase padre)
    Y downcasting para pasar de una forma general a una especifica(clase hija)

## Qué es una clase abstracta y qué características tiene
    Concepto relacionado con la herencia, se trata de una plantilla de clase, pero no para crear objetos como deberia de ser, esta clase abstracta no se puede instanciar, sino que es usada para crear mas clases que hereden de esta.
    Indican el "Es/ser"