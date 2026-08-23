# Java Avanzado: reactividad, concurrencia y patrones

Del curso de DevTalles: https://cursos.devtalles.com/courses/java-avanzado

## Proyecto Playground

Creo el siguiente proyecto en IntelliJ.

![alt Playground](./images/01-PlaygroundProject.png)

Dentro de el iré creando paquetes `secxx` donde xx corresponde a un número 01, 02... y en cada paquete habŕan clases con nombres `LecyyTexto.java` donde yy corresponde a un número 01, 02... y Texto corresponde a un texto que hará más fácil de entender que se está probando en esa clase.

## Genéricos: Tipos Flexibles y reutilizables

### Temas puntuales de la sección

En esta sección, exploramos a fondo el poderoso concepto de genéricos en Java, una herramienta fundamental para escribir código que es tanto flexible como reutilizable, al tiempo que mantenemos la seguridad de tipos en tiempo de compilación.

Comenzamos contrastando el uso de la clase Object con los primeros pasos en el mundo de los genéricos, destacando cómo estos últimos nos permiten especificar los tipos con los que queremos trabajar, evitando costosos errores de ClassCastException en tiempo de ejecución.

Avanzamos aprendiendo a restringir los tipos que pueden ser utilizados con nuestros genéricos mediante la palabra clave extends, lo que nos permite invocar métodos específicos de esas clases o interfaces dentro de nuestro código genérico.

Un concepto clave que desglosamos son los wildcards (?), explorando sus variantes ? extends (para trabajar con subtipos) y ? super (para trabajar con supertipos), entendiendo cómo y cuándo utilizar cada uno para maximizar la flexibilidad de nuestras estructuras de datos y métodos genéricos.

Para solidificar estos conocimientos, implementamos estructuras de datos personalizadas utilizando genéricos, como una LinkedList y ejemplos clásicos como un Stack y una Queue, demostrando cómo crear contenedores de datos que pueden trabajar con cualquier tipo de objeto de manera segura.

Finalmente, culminamos la sección con una tarea práctica para construir un DataStore genérico, aplicando todos los conceptos aprendidos, y reflexionamos sobre la metáfora subyacente de los genéricos, ayudando a comprender su propósito y beneficios de una manera más intuitiva.

### Object & Genéricos: Primeros pasos

La clase Object es la superclase (el padre) de todas las clases en Java.

Características:

- Herencia Universal: Todas las clases en Java heredan de Object.
- Polimorfismo: Object permite almacenar cualquier tipo de objeto.
- Métodos básicos del objeto Object:
  - toString()
  - equals()
  - hashCode()
  - getClass()
  - ...

Ejemplo:

```java
public class ObjectExample {
  public static void main(String[] args) {
    Object obj1 = "Hola, soy un String";
    Object obj2 = 42;
    Object obj3 = new Persona("Juan", 30);

    System.out.println(obj1.toString());  // Hola, soy un String
    System.out.println(obj2.toString());  // 42
    System.out.println(obj3.toString());  // Persona{nombre='Juan', edad=30}
  }
}
```

**Object vs Objects**

La clase Objects (java.util.Objects) no es una superclase, es una clase utilitaria que contiene métodos estáticos para realizar operaciones seguras con objetos.

En el proyecto `01-Playground` creamos:

- `sec01`: Nuevo paquete
  - `Lec01Object.java`
    - Ejemplo de uso de Object.
  - `Lec02ProblematicaObject.java`
    - Vemos la problemática de Object cuando queremos usar distintos tipos de datos.
  - `Lec03PrimerGenerico.java`
    - Usamos nuestra clase genérica Box.
    - Notar el método `getValue()`
  - `dto`: Nuevo paquete
    - `Box.java`
      - Creamos una clase genérica Box.

### Uso de genéricos con restricciones

Un método genérico puede existir en cualquier clase, incluso aunque esta no sea genérica.

También vemos como restringir los tipos permitidos de un genérico.

Genérico `<T extends Number>`: se usa cuando además de leer, queremos preservar el tipo exacto dentro del método, por ejemplo para devolverlo, para usarlo como parámetro, o para crear nuevas instancias de T. Esto da más control y flexibilidad.

En el proyecto `01-Playground` creamos:

- `sec01`
  - `Lec04GenericoEnClaseNoGenerica.java`
    - Vemos como crear un método genérico dentro de una clase no genérica.
  - `Lec05RestringirTipos.java`
    - Usamos `MathUtils.java`.
  - `utils`: Nuevo paquete
    - `MathUtils.java`
      - Creamos un método genérico en una clase no genérica y lo restringimos a tipos numéricos.
      - Usamos `<T extends Number>` para indicar que permitimos cualquier tipo que extienda de Number.

### Wildcards: ? extends y ? super

Los wildcards sirven para trabajar con colecciones de tipos relacionadas sin especificar un tipo exacto.

Nos permiten manejar de manera flexible listas de objetos genéricos dentro de una jerarquía de herencia.

- Wildcard `List<?>`: puede leer cualquier tipo de dato tratándolo como Object. No pueden agregarse elementos porque no sabemos su tipo (salvo el null).
- Wildcard `List<? extends Number>`: se usa cuando solo se va a consumir (leer) elementos y no se necesita saber el tipo exacto, solo que sea un subtipo de Number. Cuando usamos `extends` en genéricos, estamos hablando de `covarianza` (permite leer objetos de ese tipo o subtipos). No pueden agregarse elementos (salvo el null) porque no sabemos el tipo concreto de Number. ¿Es int, float, double?
- Wildcard `List<? super Integer>`: trabajamos con `contravarianza` (más útil para escribir pero peor para leer). La firma indica que admite listas de tipo Integer, Number (la superclase de Integer) y Object. Solo se puede leer de tipo Object.

En el proyecto `01-Playground` creamos:

- `sec01`
  - `Lec05Wildcards.java`
    - Ejemplo de uso de Wildcards `List<?>`
    - Ejemplo de uso de Wildcards `List<? extends Number>`
    - Ejemplo de uso de Wildcards `List<? super Integer>`

### LinkedList personalizada con genéricos

Vamos a implementar nuestra propia estructura de datos genérica.

En concreto, vamos a crear una lista enlazada simple. La idea es fortalecer el uso de genéricos y de ver como funcionan de forma interna las listas.

Las estructuras de datos genéricos nos permiten almacenar cualquier tipo de dato sin perder seguridad en tiempo de compilación.

Ver documento: [Estructuras de Datos Genéricas](./Descargas/01-Estructuras_de_datos_genericas.pdf)

En el proyecto `01-Playground` creamos:

- `sec01`
  - `linkedList`: Nuevo paquete
    - `Node`
      - Clase que representa un nodo.
    - `LinkedList`
      - Clase que usa `Node`.
      - Añade elementos.
      - Imprime todos los elementos.
      - Actualizamos elementos.
      - Eliminamos elementos.
  - `Lec06LinkedListSimple.java`
    - Crea una LinkedList, pide añadir elementos, mostrarlos y actualizarlos.

### Implementando un stack con genéricos

Vamos a implementar una pila (LIFO -> Last In, First Out) usando genéricos.

La idea es trabajar la abstracción, apoyándonos en el uso de genéricos.

Ver documento: [Estructuras de Datos Genéricas](./Descargas/01-Estructuras_de_datos_genericas.pdf)

En el proyecto `01-Playground` creamos:

- `sec01`
  - `stack`: Nuevo paquete
    - `Stack`
      - Clase que añade elementos a una pila.
      - Devuelve si la pila está vacía.
      - Ver el último elemento, el que está arriba del todo de la pila, pero sin quitarlo.
      - Retirar el último elemento de la pila (y lo devuelve).
      - Imprime los elementos de la pila.
  - `Lec07Stack.java`
    - Crea un Stack y lo usa.

### Implementando una queue con genéricos

Vamos a implementar una cola (FIFO -> First In, First Out) usando genéricos.

Ver documento: [Estructuras de Datos Genéricas](./Descargas/01-Estructuras_de_datos_genericas.pdf)

En el proyecto `01-Playground` creamos:

- `sec01`
  - `queue`: Nuevo paquete
    - `Queue`
      - Clase que añade elementos a una cola (al final).
      - Devuelve si la cola está vacía.
      - Devolver el primer elemento sin eliminarlo de la cola.
      - Retirar el primer elemento de la cola (y lo devuelve).
      - Imprime los elementos de la cola.
  - `Lec08Queue.java`
    - Crea un Queue y lo usa.

### Tarea: DataStore genérico

```
Tarea: Implementación de un DataStore<T, K> Genérico

📌 Objetivo: Implementar una estructura de datos genérica llamada DataStore<T, K>, que permita almacenar, buscar y eliminar elementos de manera eficiente.

📌 Requisitos:

1. Debe ser una clase genérica, donde T representa el tipo de los elementos y K representa la clave única de cada elemento.

2. Debe usar una lista (List<T>) y un mapa (Map<K, T>) internamente para optimizar la búsqueda y el almacenamiento.

3. Debe implementar los siguientes métodos:

   • void add(K key, T item): Agrega un elemento si la clave no existe.
   • void remove(K key): Elimina un elemento por su clave.
   • T find(K key): Devuelve el elemento correspondiente a la clave o null si no existe.
   • List<T> getAll(): Retorna una lista con todos los elementos almacenados.

4. Crear una clase User con atributos id (String) y name (String), que se usará como ejemplo para probar el DataStore<T, K>.

5. Implementar una clase Main para probar la estructura, agregando, buscando y eliminando usuarios.
```

En el proyecto `01-Playground` creamos:

- `sec01`
  - `exercise`: Nuevo paquete
    - `DataStore`
      - Es la clase que representa al DataStore.
    - `User`
      - Clase que se usará como ejemplo para probar el DataStore.
    - `Main`
      - Clase para probar la estructura, agregando, buscando y eliminado usuarios.

### La metáfora de los genéricos

Los Generics en Java son como plastilina inteligente (puede tomar cualquier forma).

Ver documento: [Objects And Generics In Java](./Descargas/02-Object_and_Generics_in_Java.pdf)

## Repaso del patrón MVC y Lombok

### Introducción a la sección

Ver documento: [MVC](./Descargas/03-MVC.pdf)

Vamos a hablar de MVC (Model - View - Controller), que es un patrón arquitectónico de software.

Se usa mucho para el desarrollo web.

IMPORTANTE: Vamos a ver a quién corresponde validar qué y en qué momento, y tendremos persistencia.

### Temas puntuales de la sección

Introducción

- Presentación de la sección y objetivos clave.
- Explicación general del contenido a abordar.

Patrón MVC

- Conceptos fundamentales: Separación de responsabilidades en Modelo, Vista y Controlador.
- El Modelo: Estructura de datos y lógica de negocio.
- El Controlador: Gestión de la interacción entre modelo y vista.
- La Vista: Presentación de la información al usuario.

Implementación con persistencia

- Uso de Gson para la persistencia de datos en el modelo MVC.

Tareas prácticas

- Refactorización del manejo de entrada de datos.
- Implementación de actualización y listado de registros.

### Introducción al patrón MVC

MVC es un patrón de diseño arquitectónico que separa las responsabilidades de la aplicación en tres componentes principales:

- Modelo
- Vista
- Controlador

**Características**

- Responsabilidad
  - Cada componente tiene una responsabilidad específica.
- Organizar código
  - Fácil de mantener, escalar y entender.

**El Modelo**

- Gestiona los datos y la lógica de negocio de la aplicación.
- Se encarga de recuperar, modificar y almacenar datos.

Maneja la BD, las reglas de negocio y las operaciones relacionadas con los datos.

No debe conocer los detalles de la interfaz de usuario (vista) ni como se manejan las interacciones de los usuarios (el controlador).

**La Vista**

- Muestra los datos al usuario de manera clara y atractiva.
- Captura las interacciones del usuario (clic, entrada de texto, etc.)

La Vista es la interfaz gráfica (pantallas, botones, formularios) que el usuario ve y con la que interactúa.

Se comunica con el controlador para obtener o actualizar los datos.

**El Controlador**

- Recibe las solicitudes del usuario desde la Vista.
- Procesa esas solicitudes y decide qué acciones toamr.
- Coordina la interacción entre la Vista y el Modelo.

El controlador maneja la lógica de la aplicación, valida datos y decide qué Vista mostrar.

### MVC: El modelo

En el proyecto `01-Playground` creamos:

- `sec02`: Nuevo paquete
  - Vamos a hacer el típico proyecto de tareas.
  - `taks`: Nuevo paquete
    - `model`: Nuevo paquete
      - `Task`
        - Representa la estructura de los datos sin lógica de manipulación.
        - Sobreescribimos equals() y hashCode(), porque en TaskRepository usamos el método contains().
      - `TaskRepository`
    - `view`: Nuevo paquete
    - `controller`: Nuevo paquete
    - `exception`: Nuevo paquete
      - `TaskException`
        - Excepción personalizada.
        - La transformamos a tipo checked exception (se crea como una RuntimeException)

### MVC: El controlador

En el proyecto `01-Playground` creamos:

- `sec02`
  - `taks`
    - `controller`
      - `TaskController`
        - Es nuestra clase controlador.
    - `exception`
      - `TaskValidationException`
        - Una nueva excepción de validación de datos que llegan al controlador.
        - La transformamos a tipo checked exception (se crea como una RuntimeException)

Las excepciones se cambian a checked porque no las vamos a atrapar con `try .. catch` ni en el modelo ni en el controlador, sino que queremos que siga subiendo para atraparlas en la vista.

Con esto conseguimos un código más límpio y atrapar las excepciones donde realmente debemos hacerlo.

### MVC: La vista

En el proyecto `01-Playground` creamos:

- `sec02`
  - `taks`
    - `view`
      - `TaskView`
        - Nuestra vista.
    - `Main`
      - Nuestra clase principal que lanza todo.

Es aquí en TaskView donde usaremos los `try .. catch`.

### Pruebas

Vamos a ejecutar nuestra aplicación.

En esta imagen vemos un ejemplo de agregar una tarea:

![alt MVC Execution](./images/02-MVCExecution.png)

En esta imagen vemos un ejemplo de actualizar una tarea:

![alt MVC Execution](./images/03-MVCExecution.png)

En esta imagen vemos un ejemplo de mostrar todas las tareas:

![alt MVC Execution](./images/04-MVCExecution.png)

En esta imagen vemos un ejemplo de eliminar una tarea:

![alt MVC Execution](./images/05-MVCExecution.png)

En esta imagen vemos un ejemplo de error porque la lista de tareas está vacía:

![alt MVC Execution](./images/06-MVCExecution.png)

### MVC con persistencia utilizando Gson

Vamos a ver la persistencia de datos usando la librería Gson de Google para almacenar las tareas en un archivo `.json`.

Documentación `gson`: https://github.com/google/gson

La idea es que cuando salgamos de nuestra aplicación no perdamos los datos.

En el proyecto `01-Playground` creamos:

- `sec02`
  - `taks`
    - `persistence`: Nuevo paquete
      - `TaskPersistence`
        - Nueva clase de persistencia.
        - Se genera el fichero `tasks.json`.
    - `model`
      - `TaskRepository`
        - La modificamos para cargar / grabar en la capa de persistencia.
- `pom`
  - Añadimos la dependencia `gson`.

Tras ejecutar el programa y crear una tarea, se crea el fichero `tasks.json` en la raiz del proyecto.

![alt Json File](./images/07-JsonFile.png)

Y la data que contiene es:

![alt Json Data](./images/08-JsonData.png)

Si salimos del programa y ejecutamos de nuevo, seleccionando la opción 4. Mostrar Tareas veremos que carga la tarea existente, es decir, la data no se pierde al terminar el programa.

### Permitir modificar solo el campo completed y obtener listas de tareas completadas y pendientes

Vamos a añadir los siguientes puntos de menú:

- Un punto de menú para poder modificar solo el campo completed de una tarea existente.
- Modificar el punto Mostrar Tareas para que pregunte si queremos listar todas o solo las completadas o no completadas.

En el proyecto `01-Playground` modificamos:

- `sec02`
  - `taks`
    - `model`
      - `TaskRepository`
        - Añadimos los métodos `findCompletedTasks()` y `findPendingTasks()`
        - Añadimos el método `updateTaskByCompleted(String id, Boolean completed)`
    - `controller`
      - `TaskControlle`
        - Añadimos los métodos `showCompletedTasks()` y `showPendingTasks()`
        - Añadimos el método `updateTaskByCompleted(String id, Boolean completed)`
    - `view`
      - `TaskView`
        - Modificamos el método `showTaskView()` para que pregunte si queremos verlas todas, solo las completadas o las no completdas.
        - Añadimos el punto de menú `5. Completar Tarea` y nos llevamos al punto 6 el salir de la aplicación.

### Lombok Esencial: Funciones Básicas

Vamos a ver esta dependencia cuya misión es ahorrarnos mucho código.

Tenemos que tener instalado el plugin de `Lombok` en IntelliJ y realizar la siguiente configuración:

![alt Enable Lombok](./images/09-Enable-Lombok.png)

En el proyecto `01-Playground` creamos:

- `sec02`
  - `lombok`
    - `Person`
      - Clase con anotaciones de Lombok. Una anotación es una metaetiqueta que añade información o funcionalidad a nuestro código pero sin modificar la lógica del programa.
    - `Main`
      - Punto de entrada al programa.
- `pom`
  - Añadimos la dependencia `lombok`, cogiendo el código de https://mvnrepository.com/artifact/org.projectlombok/lombok/1.18.46

## Programación funcional

### Introducción a la sección

La programación funcional es la gestión y manipulación de funciones.

Vamos a potenciar la programación orientada a objetos utilizando la programación funcional (expresiones lambda, también llamadas funciones anónimas), fundamentalmente en la gestión de colecciones y la simplificación del código.

### Temas puntuales de la sección

En esta sección, nos sumergimos en el paradigma de la programación funcional dentro del ecosistema Java. Comenzamos explorando el concepto y los beneficios de este enfoque, que promueve la inmutabilidad y la composición de funciones para escribir código más claro y conciso.

Un pilar fundamental que introducimos son las expresiones lambda, una característica clave que permite tratar la funcionalidad como datos. A partir de ahí, profundizamos en las interfaces funcionales, con un enfoque especial en las interfaces predefinidas como Consumer, Predicate, Function y Supplier, y cómo utilizarlas para escribir código más expresivo y reutilizable.

Aplicamos estos conceptos al manejo de colecciones, descubriendo cómo las interfaces funcionales se integran perfectamente con las nuevas APIs de Java. Exploramos a fondo la potente API de Stream, aprendiendo sobre sus operaciones intermedias y terminales para realizar transformaciones y agregaciones de datos de manera declarativa y eficiente.

Finalmente, repasamos conceptos relacionados como los operadores ternarios y exploramos las ventajas de la inmutabilidad introducida con los records. Culminamos la sección con técnicas avanzadas para el manejo de colecciones utilizando Streams, proporcionando las herramientas necesarias para trabajar con datos de forma funcional y optimizada en Java.

### Expresiones lambda

Una expresión lambda es una función anónima, es decir, una función que no tiene nombre.

En el proyecto `01-Playground` creamos:

- `sec03`: Nuevo package.
  - `Operation`:
    - Iinterface con un solo método abstracto (importante que solo tenga un método abstracto), es decir, que no tiene implementación.
  - `Lec01PrimeraLambda`
    - En el método main crearemos la implementación anónima (sin nombre) de esa interface.
    - Lo comparamos con la forma de crear una lambda, con y sin cuerpo.

### Programación funcional

Ver documento: [Programación Funcional](./Descargas/04-Programación_Funcional.pdf)

La programación funcional es un paradigma de programación que trata a las funciones como la pieza central del código.

**Principios de la PF**

- Función pura: Siempre devuelve el mismo resultado.
- Transparencia referencial: Mismos valores de entrada, mismos resultados.
- Funciones superiores: Vamos a recibir funciones como argumento o a devolver funciones en el return.
- Inmutabilidad: Una vez que asignamos un valor, no lo cambiamos.

Una función impura es aquella que modifica el mundo exterior (hay efectos colaterales).

En el proyecto `01-Playground` creamos:

- `sec03`
  - `Lec02FuncionPura`
    - Ejemplo de función pura.
  - `Lec03TransparenciaReferencial`
    - Ejemplo de transparencia referencial.
  - `Lec04HigherOrderFunctions`
    - Ejemplo de funciones superiores.

### Tarea: Calculator

En el proyecto `01-Playground` creamos:

- `sec03`
  - `Lec05Calculator`
    - Vamos a realizar diferentes tipos de operaciones, sumar, multiplicar, restar, dividir y el módulo de división entera usando programación funcional.

### Interfaces funcionales: Consumer & Predicate

Vamos a usar interfaces funcionales que ya vienen predefinidas en Java, como son `Consumer` y `Predicate`.

- Predicate: Es una interface funcional que, dado un parámetro de entrada (o dos si es un BiPredicate), su implementación devuelve un booleano.
  - El método que utiliza predicate para ejecutar la función lambda es `test()`.
- Consumer: Es una interface funcional que admite un parámetro (o dos si es un BiConsumer) y no devuelve nada.
  - El método que utiliza consumer para ejecutar la función lambda es `accept()`.

En el proyecto `01-Playground` creamos:

- `sec03`
  - `Lec06Predicate`
    - Ejemplo de uso de interfaces Predicate y BiPredicate, ya predefinidos en Java.
  - `Lec07Consumer`
    - Ejemplo de uso de interfaces Consumer y BiConsumer, ya predefinidos en Java.

### Interfaces funcionales: Function & Supplier

Vamos a usar interfaces funcionales que ya vienen predefinidas en Java, como son `Function` y `Supplier`.

- Function: Es una interface funcional que, dado un parámetro de entrada (o dos si es BiFunction), su implementación devuelve algo.
  - El método que utiliza function para ejecutar la función lambda es `apply()`.
- Supplier: Es una interface funcional que no admite parámetros de entrada y devuelve algo.
  - El método que utiliza function para ejecutar la función lambda es `get()`.
  - Nos sirve, por ejemplo, para tener una fábrica de alguna clase, desacoplando el constructor.

En el proyecto `01-Playground` creamos:

- `sec03`
  - `Lec08Function`
    - Ejemplo de uso de interfaces Function y BiFunction, ya predefinidos en Java.
  - `Lec09Supplier`
    - Ejemplo de uso de interface Supplier, ya predefinido en Java.

### Interfaces funcionales con colecciones

Vamos a ver como las interfaces funcionales cobran vida cuando los usamos sobre colecciones.

Dejamos de usar labmdas aisladas. Vamos a aplicar los conceptos aprendidos para resolver tareas comunes de forma más clara, compacta y potente.

En el proyecto `01-Playground` creamos:

- `sec03`
  - `Lec10Collections`
    - Vamos a ver como se aplican las lambdas a las colecciones.
    - Vemos la diferencia entre `Arrays.asList("José")` y `new ArrayList<>(List.of("José"))`.
    - Vemos el por qué deberíamos usar streams.
    - Vemos que es un UnaryOperator.

### Stream con colecciones

Vamos a trabajar con interfaces funcionales aplicadas a colecciones, y vamos a ver qué son los streams.

Usamos streams (el método `stream()`) para que al aplicar métodos funcionales sobre colecciones se generen colecciones nuevas (copias) en vez de modificar las existentes, ya que sabemos que esto rompe las funciones puras.

En el proyecto `01-Playground` creamos:

- `sec03`
  - `Lec11StreamsWithCollections`
    - Vemos el uso de streams como medio para mantener una función pura que devuelva una colección nueva en vez de modificar una existente.
    - Vemos el uso de `filter()` y `map()`.

### Api de Stream

Ver documento: [Streams](./Descargas/05-Streams.pdf)

Los streams son una parte clave de la programación funcional en Java.

Un Stream es una herramienta que permite procesar una colección de datos y declarativa, sin modificar la fuente original.

En el proyecto `01-Playground` creamos:

- `sec03`
  - `Lec12Stream`
    - Vemos características de los Stream.
    - Vemos como crearlos.
      - colecction.stream()
      - Stream.of(Lista_de_valores)
      - Arrays.stream(array)
      - Stream.generate(Supplier)

### Operaciones intermedias y terminales

Vamos a ver como se trabaja con operaciones de streams en Java, diferenciando entre operaciones intermedias, que transforman los datos, y terminales, que cierran en stream y dan un resultado.

**Stream**

- Son consumibles.
- No reutilizables por defecto.

**Operaciones intermedias**

- Transforman un Stream en otro Stream (no los datos, ojo, los datos no se transforman porque son inmutables).
- Son perezosas (lazy): No se ejecutan hasta que una operación terminal las obliga.

**Operaciones terminales**

- Son aquellas que consumen el Stream y lo cierran.
- Devuelven un resultado concreto (lista, número, impresión en consola, etc.).
- Un Stream solo puede tener UNA operación terminal.

**¿Cómo diferenciar una Operación Intermedia de una Operación Terminal?**

- Si devuelve un Stream, es intermedia.
- Si devuelve otro tipo de dato, es terminal (porque el Stream termina ahí).

En el proyecto `01-Playground` creamos:

- `sec03`
  - `Lec13StreamNoReutilizable`
    - Vemos que los streams, por defecto, no son reutilizables.
    - Vemos también un primer uso de stream con operaciones intermedias y terminales.
  - `Lec14StreamOperacionesIntermediasYTerminales`
    - Vemos operaciones intermedias como `filter()`, `map()`, `flatMap()`, `distinct()` y `sorted()`.
    - Vemos operaciones terminales como `toList()`, `collect(Collectors.toSet())`, `count()`, `reduce()` y `forEach()`.

### Repasando: Operadores Ternarios

Vamos a ver qué son y cómo se utilizan los operadores ternarios.

Um operador ternario es una forma abreviada de la instrucción if-else.

Tienen la siguiente estructura: `condición ? expresión_si_verdadero : expresión_si_falso`.

Es cómodo de utilizar en expresiones lambda.

En el proyecto `01-Playground` creamos:

- `sec03`
  - `Lec14OperadoresTernarios`
    - Vemos el operador ternario.

### Los records y la inmutabilidad

Un record es una forma sintética de declarar una clase innmutable. Salió oficialmente en la versión Java 16.

Resuelve que, muchas veces, para representar datos, terminamos escribiendo una clase con un montón de código repetido, es decir, constructores, getters, equals, hashCode, toString... Con un record, todo esto se hace automáticamente.

Como son clases inmutables, no tienen setters, no podemos extender de otra clase pero si podemos implementar interfaces. También podemos agregar lógica dentro del record, pero se recomienda no añadir mucha.

En el proyecto `01-Playground` creamos:

- `sec03`
  - `dto`: Nuevo paquete.
    - `Product`: Una clase inmutable (no es un record) para que veamos todo el código boilerplate que hay que hacer.
    - `ProductDto`: Este si es un record, equivalente a la clase `Product` pero sin boilerplate.
  - `Lec15Record`
    - Vemos la diferencia entre usar una clase y un record.

### Manejo avanzado de colecciones con Stream

Vamos a ver técnicas avanzadas para manipular colecciones con Stream.

En el proyecto `01-Playground` creamos:

- `sec03`
  - `Lec16ManejoAvanzadoColeccionesConStream`
    - Vemos el uso avanzado de stream, usando agrupaciones, contadores, mapeos, reducciones matemáticas y conversiones entre colecciones.

## La clase Optional

### Introducción a la sección

El objetivo de esta sección es hacer bastantes ejercicios sobre la clase Optional.

Al final de la sección vamos a hacer un proyecto con todo lo que hemos visto hasta ahora, es decir, genéricos, patrón MVC, stream y clase Optional.

### Temas puntuales de la sección

Dominando `Optional<T>` para un Código Más Seguro.

En esta sección, nos sumergimos en profundidad en la clase `Optional<T>` de Java, una herramienta esencial para escribir código más robusto y evitar los temidos `NullPointerException`.

Comenzamos con una introducción exhaustiva a `Optional<T>`, comprendiendo su propósito fundamental: representar un valor que puede estar presente o ausente. Exploramos las diferentes formas de crear instancias de Optional, ya sea con un valor presente (`Optional.of()`) o representando la ausencia de un valor (`Optional.empty()`).

Una parte crucial de la sección se dedica a entender las diferencias y los casos de uso de los métodos clave para manejar la ausencia de un valor: `orElse()`, `orElseGet()`, y `orElseThrow()`. Aprendemos cuándo utilizar cada uno para proporcionar valores por defecto o lanzar excepciones personalizadas de manera controlada.

Avanzamos explorando los poderosos métodos de transformación `map()` y `flatMap()` en el contexto de Optional, descubriendo cómo encadenar operaciones de forma segura sin tener que realizar comprobaciones de nulidad explícitas.

También nos enfocamos en el método `filter()` para aplicar condiciones a los valores presentes dentro de un Optional y realizar acciones solo si se cumplen dichas condiciones, culminando con una tarea práctica para consolidar estos conocimientos.

Finalmente, vemos cómo integrar Optional de manera efectiva con colecciones y Streams, aprendiendo a trabajar con flujos de datos que pueden contener valores ausentes de una manera elegante y funcional.

La sección concluye con la construcción de un proyecto final completo, donde aplicamos todos los conceptos aprendidos sobre Optional en las diferentes capas de una aplicación (repositorio, servicio, controlador y vista), reforzando su importancia para el manejo de valores nulos y la creación de un código más seguro y legible.

### Introducción a la clase Optional

Ver documento: [Optional](./Descargas/06-Optional.pdf)

Vamos a ver como escribir un código más seguro sin tener que estar preguntando todo el rato por `null`.

**¿Qué es un Optional?**

- Es una clase contenedora que puede o no contener un valor.
- Diseñada para evitar el uso de `null`.
- En lugar de retornar un `null` retorna un Optional vacío.

Nos ahorramos este tipo de código:

```java
if (user != null) {
  // usar user
}
```

Con Optional trabajaremos así, con expresiones lambda:

```java
userOptional.ifPresent(user -> {
  // usar user
});
```

En el proyecto `01-Playground` creamos:

- `sec04`: Nuevo package.
  - `Lec01PrimerOptional`
    - Vemos distintas formas de crear un Optional.
    - Vemos el uso de ifPresent()

### Optional orElse vs. orElseGet vs. orElseThrow

En el proyecto `01-Playground` creamos:

- `sec04`
  - `Lec02ElseOptional`
    - Vemos los métodos `orElse()`, `orElseGet()` y `orElseThrow()`.

### Optional: map vs flatMap

En el proyecto `01-Playground` creamos:

- `sec04`
  - `Lec03OptionalMapVsFlatMap`
    - Vemos la diferencia entre `map()` y `flatMap()`.

### Optional: filter

En el proyecto `01-Playground` creamos:

- `sec04`
  - `Lec04OptionalFilter`
    - Vemos el uso de `filter()`.

### Uso de Optional con colecciones y strems

Vamos a ver como manejar listas que pueden venir vacías o nulas sin que se rompa todo debido a la excepción NullPointerException.

En el proyecto `01-Playground` creamos:

- `sec04`
  - `Lec05OptionalWithCollections`
    - Vemos el uso de Optional con Colecciones y Streams.
    - Vemos el uso de `ifPresentOrElse()`.

### Proyecto Final

Gestión de Productos con Optional, Stream, Lombok y el patrón MVC.

Desarrollar una aplicación de consola en Java que permita gestionar productos utilizando colecciones en memoria, aplicando el patrón de diseño MVC, la biblioteca Lombok y conceptos de programación funcional como Optional y Stream.

Requisitos:

1. Modelo de Datos:

- Crear la clase `Product` con los siguientes atributos:

```java
private Long id;
private String name;
private double price;
private int stock;
private ProductCategory category;
```

- Utilizar la biblioteca Lombok para generar automáticamente los getters, setters, constructores y el método toString().
- Crear un enum `ProductCategory` con al menos 3 categorías (por ejemplo: ELECTRONICS, CLOTHING, FOOD).

2. Persistencia en Memoria:

- Los productos deberán almacenarse en una lista en memoria (`List<Product>`), sin uso de base de datos.

3. Programación Funcional:

- Utilizar Optional para el manejo seguro de productos buscados por ID o nombre.
- Utilizar Stream para realizar operaciones como:
  - Filtrar productos por categoría o por precio mayor a un valor determinado.
  - Ordenar productos por precio o por nombre.
  - Calcular promedios o estadísticas simples sobre los productos.

4. Arquitectura:

- Aplicar el patrón Modelo-Vista-Controlador (MVC):
  - Modelo: clase Product y la lógica de negocio relacionada.
  - Vista: interacción mediante consola para cargar y consultar productos.
  - Controlador: coordina las operaciones entre la vista y el modelo.

5. Dependencias:

- Usar Maven para la gestión de dependencias.
- Incluir al menos:
  - Lombok

6. Funcionamiento esperado:

- Al ejecutar el programa, el usuario debe poder:
  - Cargar nuevos productos por consola.
  - Buscar productos por ID o nombre (usando Optional).
  - Listar productos filtrados u ordenados (usando Stream).
  - Ver estadísticas como cantidad total de productos o promedio de precios.

En el proyecto `01-Playground` creamos:

- Hay dos versiones del programa, la que hice yo `sec05_jm`, y la del curso `sec05`.

La resolución es parecida a lo que vimos en `sec02/task`, añadiendo alguna capa más, como `service`, `utils` e `interfaces`, asi que esta vez, en vez de describir cada clase en este README.md, lo que haré será directamente ir al código y ahí explicaré lo necesario.

Lo importante de este proyecto es ver como se asignan las responsabilidades de cada cosa.

## Hilos y concurrencia

### Introducción

En esta sección vamos a ver la gestión de hilos.

Vamos a aplicar hilos a tareas que consideramos que deben ejecutarse en paralelo al hilo principal. Tendremos un pool de hilos que ejecutarán las distintas tareas, lo que va a optimizar nuestras aplicaciones.

También vamos a aprender a programar una tarea para que se ejecute cada x segundos, o en una fecha determinada.

### Temas puntuales de la sección

**Dominando la Concurrencia en Java: Hilos, Executors y Procesamiento Asíncrono**

En esta sección, nos sumergimos en uno de los pilares más complejos y potentes de la programación en Java: **la concurrencia y el manejo de múltiples hilos de ejecución**. Comprender y dominar estos conceptos permite construir aplicaciones más rápidas, eficientes y escalables, capaces de realizar múltiples tareas simultáneamente sin comprometer el rendimiento.

Comenzamos con una **introducción clara al concepto de hilo (thread)** y cómo Java permite su gestión a través de la clase **Thread** y la interfaz funcional **Runnable**. Exploramos sus diferencias fundamentales, casos de uso más comunes, y cómo implementarlos para iniciar tareas en paralelo.

Avanzamos luego hacia un enfoque más moderno y flexible: el uso del framework **ExecutorService**, que permite manejar hilos de manera más eficiente y controlada. Comparamos el uso directo de **Thread** con **ExecutorService**, destacando las ventajas de delegar el manejo del ciclo de vida de los hilos a un thread pool administrado por el sistema.

Profundizamos en los **tres tipos principales de ExecutorService**: **SingleThreadExecutor**, **FixedThreadPool** y **CachedThreadPool**, aprendiendo cuándo elegir cada uno en función de las necesidades de concurrencia de la aplicación.

Uno de los momentos clave de la sección es la diferenciación entre **concurrencia y paralelismo**, dos términos muchas veces confundidos, pero con implicancias distintas sobre cómo se ejecuta el código y cómo se utilizan los recursos del sistema.

Nos adentramos también en los **métodos críticos del ciclo de vida del executor**, como **shutdownNow()** y **awaitTermination()**, esenciales para asegurar un cierre ordenado y seguro de los servicios de ejecución.

Más adelante, incorporamos nuevas herramientas como **Callable** y **Future**, que nos permiten **ejecutar tareas que retornan resultados** y capturar el valor devuelto de forma asíncrona, manejando incluso excepciones y tiempos de espera.

Finalmente, exploramos el uso de **ScheduledExecutorService** para **programar tareas con retardo o ejecución periódica**, una funcionalidad vital en aplicaciones que requieren temporización o repetición controlada.

La sección culmina con la construcción de un **proyecto final completo**, donde aplicamos todos los conceptos de hilos y concurrencia en el análisis de archivos de logs. Desde el modelo de datos (**LogEntry**), el parser de líneas (**LogParser**), el servicio de lógica (**LogService**) y las tareas ejecutadas en paralelo (**LogProcessorTask**), hasta el método **main()** que orquesta todo el procesamiento, esta parte práctica refuerza el uso real y profesional de los hilos en una aplicación moderna.

Con este recorrido, el estudiante no solo domina las bases técnicas, sino también adquiere una visión estratégica de **cómo implementar concurrencia de forma segura, eficaz y escalable** en sus proyectos Java.

### La clase Thread

Ver documento: [Thread](./Descargas/07-Thread_and_Runnable.pdf)

Un hilo es como un camino de ejecución separado dentro del programa.

En la ejecución de un programa tendremos varias tareas. Si queremos que algunas de ellas se relicen a la vez (no sean bloqueantes) utilizaremos hilos.

Java, por defecto, trabaja con un hilo main, pero podemos crear más. ¿Cuántos más? Depende del consumo de la memoria y de la CPU.

En el proyecto `01-Playground` creamos:

- `sec06`: Nuevo package.
  - `thread`: Nuevo package.
    - `Lec01EjemploThread`
      - Vemos la primera manera de crear un hilo, que es extendiendo de la clase `Thread` y sobreescribiendo el método `run()`.

### La interfaz Runnable

Ver documento: [Runnable](./Descargas/07-Thread_and_Runnable.pdf)

En esta clase vamos a ver la implementación de hilos, pero usando la interface `Runnable`.

En el proyecto `01-Playground` creamos:

- `sec06`
  - `runnable`: Nuevo package.
    - `Lec01EjemploRunnable`
      - Vemos la segunda manera de crear un hilo, que es implementando la interface `Runnable` y sobreescribiendo el método `run()`.

### ExecutorService VS Thread

Hasta ahora, hemos creado los hilos de forma manual, utilizando la clase `Thread` o utilizando la interface `Runnable` pero, ¿qué pasa cuando tenemos que manejar muchas tareas concurrentes de forma ordenada, eficiente y flexible?

Para esto usaremos ejecutores, que es una herramienta mucho más profesional para coordinar múltiples tareas. Separa la creación de hilos (método `Executors.newFixedThreadPool(2)`) de la lógica de ejecutar (`executor.execute()`).

Delegamos la gestión de hilos a un pool de hilos, a diferencia del uso de `Thread` y `Runnable` donde nosotros creábamos los hilos y los manejábamos a más bajo nivel. Al delegar, mejora la escalabilidad y el rendimiento.

En el proyecto `01-Playground` creamos:

- `sec06`
  - `executor`: Nuevo package.
    - `Lec01EjemploExecutor`
      - Vemos como usar un `ExecutorService` para manejar múltiples tareas de manera más profesional.
    - `Lec02ThreadVsExecutor`
      - Ejemplo para ver la diferencia entre `Thread` y `ExecutorService`.

### 3 tipos de ExecutorService

Vamos a ver los 3 tipos de Executor existentes.

En el proyecto `01-Playground` creamos:

- `sec06`
  - `executor`
    - `Lec03TiposDeExecutor`
      - Ejemplo para ver los 3 tipos de `ExecutorService` existentes. Tenemos que usar el que mejor se adecue a resolver nuestro problema.

### Concurrencia VS Paralelismo

Ver documento: [Concurrencia VS Paralelismo](./Descargas/08-Concurrency_VS_Parallelism.pdf)

- Concurrencia: modelo de ejecución asíncrono que aprovecha esperas no bloqueantes para hacer otras cosas (alterna tareas, solo una activa a la vez), dando la ilusión de paralelismo, pero todo lo ejecuta un hilo.

- Paralelismo: modelo de ejecución asíncrono donde varios hilos se encargan de distintas tareas a la vez (varias tareas activas al mismo tiempo).

En el proyecto `01-Playground` creamos:

- `sec06`
  - `executor`
    - `Lec04EjemploConcurrencia`
      - Ejemplo de concurrencia.
      - Ejecutar las tres tareas tarda 4 segundos y medio (segundo y medio por tarea. Tenemos solo un hilo que ejecuta las tres tareas).
    - `Lec05EjemploParalelismo`
      - Ejemplo de paralelismo.
      - Ejecutar las tres tareas tarda 1 segundo y medio (como una tarea, porque todas se ejecutan a la vez porque tenemos un pool de 3 hilos)

### ExecutorService: shutdownNow()

Vamos a centrarnos en la parte del cierre del ciclo de vida de un Executor.

Como cualquier recurso que utilicemos, es importante cerrarlo correctamente para evitar problemas.

En el proyecto `01-Playground` creamos:

- `sec06`
  - `executor`
    - `Lec06ShutdownComparison`
      - Vemos comparaciones de shutdown.
      - Si hay una situación crítica, terminamos con `shutdownNow()`. Se finalizan inmediatamente todas las tareas en ejecución y devuelve una lista con aquellas tareas que no se iniciaron.
      - Si no es una situación crítica, terminamos con `shutdown()`. No finaliza ningún hilo que esté en ejecución, sino que deja que terminen. Las tareas no empezadas, no se inician.

### ExecutorService: awaitTermination()

El método `awaitTermination()` espera un cierto tiempo límite a que terminen todas las tareas activas. Nos sirve para saber si, durante la terminación de esas tareas, ha ocurrido un error.

Si no lo tenemos, no sabremos si ha ocurrido algo raro durante la terminación (hecha por `shudownNow()` o `shutdown()`) de la tarea.

En el proyecto `01-Playground` creamos:

- `sec06`
  - `executor`
    - `Lec07AwaitTermination`
      - Ejemplo del método `awaitTermination()`

### Callable & Future

Vamos a ver algo mejor el método `submit()` y la interface `Callable`.

¿Qué pasa si nuestra tarea necesita calcular algo y necesita devolver algo?

Si vemos la interface `Runnable`, vemos que su método `run()`, que es el que ejecuta el hilo, no devuelve nada (es de tipo `void`).

En el proyecto `01-Playground` creamos:

- `sec06`
  - `executor`
    - `Lec08EjemploCallable`
      - Clase que implementa `Callable`. Tenemos que indicar qué se devuelve.
      - Vemos que el método `call()` ya devuelve, en nuestro ejemplo, un Integer.
      - Ejecutamos la tarea usando el método `executor.submit()` que admite un Runnable o un Callable.
      - El resultado del `executor.submit()` lo obtenemos usando el tipo `Future<T>`.

### Tareas programadas: ScheduledExecutorService

En esta clase vamos a utilizar tareas programadas.

La idea es programar que se ejecute un hilo cada cierta cantidad de tiempo, etc.

En el proyecto `01-Playground` creamos:

- `sec06`
  - `executor`
    - `Lec09EjemploTareaProgramada`
      - Ejemplo de tareas programadas usando `ScheduledExecutorService`. La tarea se ejecuta cuando pasan 4 segundos.
    - `Lec10EjemploTimer`
      - Es un enfoque más antiguo que `ScheduledExecutorService`.

### Tareas programadas: ScheduledExecutorService 2

Podemos hacer que se ejecuten tareas recurrentes a lo largo del tiempo.

Esto serviría, por ejemplo, para hacer una backup de nuestra BD cada cierta cantidad de tiempo, sin que pare, o que haga este backup, por ejemplo, 4 veces al mes.

En el proyecto `01-Playground` creamos:

- `sec06`
  - `executor`
    - `Lec11EjemploTareaRecurrente`
      - Ejemplo de tareas programadas recurrentes usando `ScheduledExecutorService`.
    - `Lec12EjemploTareaDiaEspecifico`
      - Ejemplo para ejecutar una tarea programada en un día específico.
      - Eso no existe, pero se puede hacer con un cálculo matemático.

### Proyecto final: Logs

Este es un proyecto para probar el tema de hilos. También veremos uso de Optional y manejo de streams.

El proyecto va de lo siguiente: Imaginemos que trabajamos en una empresa que genera muchos archivos de logs diarios. Nuestra tarea es procesar esos archivos de manera rápida y eficiente y extraer un resumen.

En el proyecto `01-Playground` creamos:

- `sec07`: Nuevo Package.
  - `log`: Nuevo Package.
    - `model`: Nuevo Package.
      - `LogEntry`
        - Clase donde se almacenan los datos de archivos de log, como `logs1.log`.
      - `LogSummary`
        - Clase que encapsula un resumen de análisis.
        - Es para mostrar la información como yo quiera usando un `toString()`.
    - `util`: Nuevo Package.
      - `LogParser`
        - Va a convertir una línea de texto del archivo de logs, como `logs.log` a un objeto `LogEntry`.
    - `service`: Nuevo Package.
      - `LogService`
        - Leerá el archivo de logs linea por linea, la parseará a `LogEntry` usando `LogParser` y va a devolver una lista de logs válidos.
      - `LogProcessorTask`
        - Aqui estarán nuestros hilos.
        - Implementa `Callable` de tipo `LogSummary`.
  - `Main`
    - Carga ficheros de la carpeta `logs` para tratarlos.
    - Usa los hilos.

Fuera de la carpeta `src` existe la carpeta `logs` con tres archivos de logs de ejemplo, llamados `logs1.log`, `logs2.log` y `logs3.log`.

## Programación Reactiva

### Introducción a la sección

En esta sección vamos a trabajar con el paradigma de la programación reactiva.

La programación reactiva trata de como fluye la información dentro de un sistema y como se comunican los componentes dentro de un sistema.

Veremos el patrón Observer. En este patrón, tenemos un flujo de datos (un observable), y tenemos observadores que les interesa saber que sucede con ese flujo de datos.

Veremos que podemos transformar, mapear, filtrar ese flujo de datos.

También veremos como podemos tener programadores que nos van a permitir aplicar filtros, o mapeos, etc. en hilos concretos. Tenemos diferentes tipos de hilos (schedulers) para poder trabajar de forma paralela los procesos.

### Temas puntuales de la sección

**Programación Reactiva con RxJava: Flujo Asíncrono y Elegante de Datos**

En esta sección, damos un paso adelante en la evolución de las aplicaciones modernas: la **programación reactiva**, una forma poderosa de manejar flujos de datos de manera asíncrona, eficiente y no bloqueante, ideal para entornos altamente concurrentes y reactividad al cambio.

Comenzamos con una **comparación entre Stream y ParallelStream**, entendiendo cómo Java maneja flujos secuenciales y paralelos en su API tradicional, para luego introducir el verdadero protagonista de esta sección: **RxJava y su modelo de programación orientado al flujo de eventos**.

Nos adentramos en los conceptos fundamentales de RxJava: los tipos clave como **Observable**, que representa un flujo de datos en el tiempo, y **PublishSubject**, que nos permite emitir datos a múltiples observadores desde una fuente común. A través de ejemplos prácticos, como el **sensor de temperaturas**, comprendemos cómo RxJava puede modelar flujos en tiempo real de forma natural.

Exploramos diversas formas de crear observables, ya sea desde cero con **create()**, o a partir de estructuras ya existentes con **fromIterable()**. Estudiamos luego la relación entre **Observable** y **Observer**, piedra angular del **patrón reactivo**, y cómo se comunican entre sí para emitir, transformar y consumir datos.

Uno de los momentos clave de la sección llega al explorar los operadores de combinación como **merge, concat y zip**, herramientas que permiten **fusionar múltiples flujos en uno solo**, respetando el orden y la asincronía. Aprendemos también a manipular los datos que fluyen con operadores como **filter, distinct, take y takeWhile**, y nos sumergimos en el uso de **flatMap** para encadenar flujos de forma más flexible.

Un apartado especial se dedica al **manejo de hilos y concurrencia en RxJava** mediante **Scheduler**, descubriendo cómo delegar tareas a hilos específicos, ya sea para operaciones intensivas en CPU o para procesos IO-bound.

La sección culmina con un **proyecto integrador basado en el patrón MVC**, donde se simula un sistema de estudiantes utilizando **PublishSubject**, operadores transformadores como **filter, map y flatMap**, e incluyendo también el **manejo de errores** en flujos reactivos para capturar, transformar o recuperar frente a excepciones inesperadas.

Desde la definición del modelo, pasando por los servicios reactivos (**StudentService**), hasta la integración de las capas y la ejecución del flujo completo, este proyecto sella la comprensión de RxJava aplicada al mundo real.

Concluimos la sección entendiendo cómo **RxJava no solo permite una mejor gestión de la asincronía**, sino que también propone un paradigma declarativo, expresivo y elegante para manejar datos en movimiento, preparando al desarrollador para los desafíos de la programación moderna y reactiva.

### Parallel Stream Vs Stream

Antes de comenzar con la programación reactiva, vamos a ver los `Parallel Stream` y la diferencia que hay con un `Stream`.

Ambos se usan para lo mismo, es decir, gestionar un flujo de datos que puedan venir de una lista, etc.

Pero entonces, ¿cuál es la diferencia entre uno y otro?

- Los streams que usamos en el capítulo de programación funcional son secuenciales, es decir, no gestionan hilos. Se ejecutan en el mismo hilo.
- Los streams paralelos utilizan hilos de forma interna. Tienen un número limitado de hilos (igual al número de nucleos de la CPU, platform threads) que gestiona Java por nosotros.

En el proyecto `01-Playground` creamos:

- `sec08`: Nuevo Package.
  - `Lec01ParallelStreamVsStream`
    - Ejemplo para ver la diferencia entre `parallel stream` y `stream`.
  - `Lec02ParallelStreamVsStreamBenchmark`
    - Otro ejemplo donde trabajamos con una gran cantidad de datos para ver la diferencia de rendimiento entre `parallel stream` y `stream`.

### Introducción a la programación reactiva

Ver documento: [Introducción a la programación reactiva](./Descargas/09-Introducción%20a%20la%20Programación%20Reactiva%20con%20RxJava.pdf)

La programación reactiva se basa en el flujo de datos asíncronos y la reacción automática a los cambios.

Por un lado vamos a tener un flujo de datos, y por otro componentes interesados en saber como fluyen esos datos, así que se suscriben a un recurso que, cuando cambian datos, va a notificar a los componentes de ese cambio. Con eso, nosotros no tenemos que notificar ese cambio a mano.

Necesitaremos un evento que haga que se refresque toda esa información.

### RxJava: Observable & PublishSubject

Para poder trabajar con `RxJava` necesitamos instalar una dependencia en nuestro pom: `https://mvnrepository.com/artifact/io.reactivex.rxjava3/rxjava`

`Observable` es la clase principal que tiene RxJava y representa un flujo de datos.

`PublishSubject` es también un Observable, pero que emite valores a medida que se van ingresando. Tendremos algunos métodos como `onNext()` y `onComplete()` que nos van a permitir manejar ese flujo.

En el proyecto `01-Playground` creamos:

- `sec08`
  - `Lec03ReactiveIntro`
    - Primer ejemplo de uso de RxJava, que es la librería reactiva que usaremos en esta sección.
    - Vemos `Observable`.
  - `Lec04ReactiveScanner`
    - Vemos un ejemplo de `PublishSubject`.

### Sensor de temperaturas con Observable

Vamos a crear un sensor de temperaturas utilizando RxJava.

En el proyecto `01-Playground` creamos:

- `sec08`
  - `Lec05SensorTemperatura`
    - Ejemplo de sensor de temperatura donde vemos el uso de Observables, observadores, filtros, etc.

### Observable: create()

Vamos a seguir trabajando con observables.

En el proyecto `01-Playground` creamos:

- `sec08`
  - `Lec06ObservableCreate`
    - Ejemplo de uso del método `create()`.

### Observable: fromIterable()

Vamos a ponernos del lado de los observers, y vamos a trabajar con el método `fromIterable()`, ya que hasta ahora solo habíamos visto el método `just()`.

Vamos a trabajar con listas, ya que hasta ahora solo habíamos emitido strings.

En el proyecto `01-Playground` creamos:

- `sec08`
  - `Lec07ObserverFromIterable`
    - Ejemplo de uso del método `fromIterable()`, comparando con `just()`.
    - Vemos que ocurre si emitimos el valor null (no está permitido como valor emitido)

### RxJava: La relación Observer y Observable

Para el Observer, ver también el documento: [Introducción a la programación reactiva](./Descargas/09-Introducción%20a%20la%20Programación%20Reactiva%20con%20RxJava.pdf)

En este capítulo nos vamos a centrar en la interface `Observer`.

El `Observable` es la fuente de datos. Puede emitir uno o varios valores (o eventos) a lo largo del tiempo, y notifica cada valor que genera al `Observer`.

Pero entre el `Observable` **emitiendo** y la **notificación** al `Observer` también puede haber un **procesamiento** de la información, usando `map`, `filter`, etc.

La notificación se hace a través de los métodos siguientes:

- onSubscribe()
- onNext()
- onError()
- onComplete()

En el proyecto `01-Playground` creamos:

- `sec08`
  - `Lec08ObserverYObservable`
    - Vemos la relación entre la interface `Observer` y `Observable`.
    - Vemos la creación de los cuatro métodos indicados.

### Combinando flujos con: merge, concat y zip

Vamos a aprender a combinar flujos de datos (observables).

En el proyecto `01-Playground` creamos:

- `sec08`
  - `Lec09CombinarObservables`
    - Vemos diferentes formas de combinar flujos de datos, usando `merge()`, `concat()` y `zip()`.

### filter, distinct, take y takeWhile

En esta clase vamos a aprender a usar operadores condicionales sobre flujos de RxJava.

En el proyecto `01-Playground` creamos:

- `sec08`
  - `Lec10FiltrosYCondiciones`
    - Ejemplo donde vemos el uso de filtros y condicionales.

### Observables: map VS flatMap

En esta clase vamos a ver encadenamiento avanzado usando programación reactiva y Observables.

En el proyecto `01-Playground` creamos:

- `sec08`
  - `Lec11EjemploEncadenamiento`
    - Ejemplo donde vemos el uso de `map` y `flatMap`.

### RxJava: Scheduler

En esta clase vamos a ver qué son los `schedulers`.

Un scheduler es un planificador de hilos. Se encarda de decirle a cada etapa de un flujo (de un Observable) en que hilo debe de ejecutarse.

En el proyecto `01-Playground` creamos:

- `sec08`
  - `Lec12Schedulers`
    - Ejemplo donde vemos el uso de `schedulers`.
  - `Lec13SchedulersDosFuentes`
    - Ejemplo donde vemos el uso de `schedulers` cuando hay dos fuentes de datos diferentes.

### Inicio del proyecto: Subject & PublishSubject

En esta clase vamos a crear una aplicación de estudiantes con algo más de estructura, es decir, no solo la clase Main, para repasar los conceptos de programación reactiva que hemos ido viendo en esta sección.

También nos vamos a centrar en qué es un `Subject`. Un `Subject` es tanto un Observable (emite datos) como un Observer (recibe datos). Es un puente, porque recibe datos y los transmite a los Observers que estén escuchando.

`PublishSubject` puede emitir datos y recibirlos, pero no es una lista, en el sentido de que los datos no quedan almacenados. Si nos suscribimos tarde, los datos ya emitidos los perdimos.

En el proyecto `01-Playground` creamos:

- `sec09`: Nuevo Package.
  - `student`: Nuevo Package.
    - `model`: Nuevo Package.
      - `Student`
        - Record con el nombre y la edad del estudiante
    - `stream`: Nuevo Package.
      - `StudentStream`
        - Clase con variable `Subject<Student>` a la que llamaremos para poder realizar acciones sobre el Observable/Observer.
  - `App`
    - Clase principal.

### Flujo Student MVC RxJava

En este capítulo vamos a desarrollar la vista.

En el proyecto `01-Playground` creamos:

- `sec09`
  - `student`
    - `view`: Nuevo Package.
      - `StudentConsoleView`
    - `controller`: Nuevo Package.
      - `StudentController`
        - Procesamos la entradas (las emitimos al stream) y las finalizamos.

### StudentService

Este servicio es el que se suscribe al Subject `StudentStream`.

En el proyecto `01-Playground` creamos:

- `sec09`
  - `student`
    - `service`: Nuevo Package.
      - `StudentService`
        - En un primer método, le llega un `Observable<Student>`, nos suscribimos y añade los estudiantes que nos van llegando a una lista. Cuando se ejecute en `onComplete()` se mostrarán todos los estudiantes de la lista.
        - En un segundo método privado, mostraremos estadísticas de la lista de estudiantes, en concreto el promedio de edad de los estudiantes cargados.

### Integrando el servicio y probando el proyecto

Vamos a terminar de integrar todo lo que hemos estado haciendo.

En el proyecto `01-Playground` modificamos:

- `sec09`
  - `student`
    - `controller`
      - `StudentController`
        - Integramos el servicio en el controlador.
  - `App`
    - Modificamos para pasar a la creación del controller, el servicio.

Para probar la aplicación, ejecutar `App`, indicar un par de nombres con su edad y luego informar `exit`. Aparecerán todos los estudiantes informados y la media de la edad de los estudiantes.

### RxJava: Operadores filter y map

Vamos a añadir operadores `filter` y `map` a nuestra aplicación de estudiantes. Como ya sabemos, los operadores permiten transformar la información.

En el proyecto `01-Playground` modificamos:

- `sec09`
  - `student`
    - `controller`
      - `StudentController`
        - Lo modificamos para que no lleguen todos los datos que se emiten, solo los estudiantes con edad mayor a 21, y para ellos, transformar el nombre a mayúsculas.

### RxJava: Operador flatMap

Vamos a añadir el operador `flatMap` a nuestra aplicación de estudiantes.

En el proyecto `01-Playground` modificamos:

- `sec09`
  - `student`
    - `controller`
      - `StudentController`
        - Lo modificamos para que el filtro y el map no sean una problemática del controlador, ya que el filtro y el map gestiona lógica de negocio.
        - Nos llevamos ese filtro y el map al servicio y lo llamamos desde este controller, usando `flatMap`.
    - `service`
      - `StudentService`
        - Lo modificamos para añadir un método nuevo que gestiona la lógica de que solo se emiten los estudiantes con edad mayor o igual a 18 años (antes era 21 pero lo cambiamos), y para ellos, transformar el nombre a mayúsculas.

### RxJava: Flujo de errores

En nuestro servicio validamos la lógica de negocio de la aplicación de estudiantes. Vamos a validar que el nombre por lo menos tiene tres caracteres.

El error lo vamos a manejar llamando a `onError()` en vez de simplemente escribiendo el error en consola. Esto genera un problema, que es la posibilidad de que se interrumpa el flujo. Esto lo tenemos que evitar, haciendo que, aunque haya error, al final se llame al método `onComplete()`.

Una vez hecho, lo llamaremos desde el controlador.

En el proyecto `01-Playground` modificamos:

- `sec09`
  - `student`
    - `service`
      - `StudentService`
        - Añadimos un nuevo método con la validación de que el nombre tenga al menos tres caracteres.
        - Como el método nuevo `validateLengthName()`, si el nombre tiene menos de tres caracteres llama a `onError()`, y como el flujo NO puede interrumpirse, es decir, siempre hay que llamar a `onComplete()`, en el controllador tenemos que controlar que si hay un error, se llame a ese `onComplete()` que está en el servicio. Eso lo hacemos usando `onErrorResumeNext()` y devolviendo `return Observable.empty()` que no deja de ser un valor (empty) que se emite.
    - `controller`
      - `StudentController`
        - Llamamos al nuevo método `validateLengthName()` del servicio que valida que el nombre tenga al menos tres caracteres.

## Introducción a SQL

### Introducción a la sección

Vamos a ver el lenguaje SQL sobre el motor de BD relacional PostgreSQL.

### Temas puntuales de la sección

**Introducción a SQL - Fundamentos y Operaciones Esenciales**

En esta sección, nos adentramos en el mundo de SQL, el lenguaje fundamental para interactuar con bases de datos relacionales, explorando desde conceptos básicos hasta operaciones avanzadas que todo desarrollador debe dominar.

Comenzamos presentando la sección y sus objetivos, destacando los temas puntuales que cubriremos, preparando el terreno para nuestro viaje por el lenguaje SQL. Configuramos nuestro entorno de trabajo utilizando Postgres (que tengo ejecutando en un contenedor Docker en mi Raspberry Pi) y Squirrel, cosa que nos va a permitir interactuar eficientemente con mi base de datos.

Uno de los pilares de SQL, el comando SELECT, fue nuestro primer enfoque profundo, aprendiendo a recuperar y filtrar datos de manera precisa. Avanzamos hacia las funciones de agregación, potentes herramientas para realizar cálculos y resúmenes sobre conjuntos de datos.

No nos limitamos a consultas: dominamos las operaciones CRUD esenciales (Insert, Update, Delete) junto con la cláusula RETURNING, que nos permite obtener retroalimentación inmediata de nuestras modificaciones. Exploramos el Data Definition Language (DDL), aprendiendo a crear y modificar la estructura misma de nuestras bases de datos.

Profundizamos en conceptos más avanzados como procedimientos y funciones almacenadas, que nos permiten encapsular lógica compleja directamente en la base de datos. Comprendimos la importancia crítica de los índices y cómo optimizan el rendimiento de nuestras consultas.

Una parte fundamental fue el estudio de los diferentes tipos de JOINs (Inner, Left y Right), esenciales para combinar datos de múltiples tablas de manera relacional. Finalmente, culminamos con el concepto de transacciones, aprendiendo a garantizar la integridad de nuestros datos incluso en operaciones complejas.

Esta sección proporcionó una base sólida en SQL, combinando teoría con práctica, preparándonos para construir aplicaciones que interactúan eficientemente con bases de datos relacionales.

### PostgreSql en SquirrelSQL

Como tengo un contenedor de PostgreSQL en mi Raspberry PI, lo primero que voy a hacer es crear una nueva `DATABASE` para este curso. Los comandos son:

- Accedemos por `ssh` a la Raspberry Pi
  - `ssh pi`
- Accedemos al contenedor
  - `docker exec -it postgres_database psql -U postgres`
- Creamos la DATABASE para el curso
  - `CREATE DATABASE curso_java_devtalles;`
- Confirmamos que se ha creado
  - `\l` o `\list`
- Salimos del contenedor
  - `\q`

Ahora, desde el cliente de bases de datos SquirrelSql (http://www.squirrelsql.org/) configuramos el acceso a la `DATABASE` `curso_java_devtalles` de la siguiente forma:

![alt Conexión SquirrelSQL a PostgreSQL](./images/10-ConexionSquirrelAPostgreSQL.png)

Nos conectamos usando esa conexión y creamos esta tabla:

```sql
CREATE TABLE productos (
    id          SERIAL PRIMARY KEY,
    nombre      VARCHAR(255) NOT NULL,
    precio      NUMERIC(10, 2) NOT NULL
);

INSERT INTO productos (id, nombre, precio) VALUES
(5, 'I5', 2300.00),
(6, 'Notebook', 1250.00),
(7, 'Smart TV', 3200.00),
(10, 'I4', 1250.00);
```

Debe verse así:

![alt Tabla productos en SquirrelSQL](./images/11-TablaProductosEnSquirrel.png)

### SQL: Funciones de agregación

Las funciones de agregación operan sobre un conjunto de filas y devuelven un único valor de resumen. Ejemplos:

```sql
SELECT COUNT(*) AS CANT_PRODUCTS FROM PRODUCTOS;
SELECT NOMBRE, COUNT(*) AS CANT_PRODUCTS FROM PRODUCTOS GROUP BY NOMBRE;
SELECT SUM(PRECIO) FROM PRODUCTOS;
SELECT NOMBRE, SUM(PRECIO) AS TOTAL_STOCK FROM PRODUCTOS GROUP BY NOMBRE;
SELECT AVG(PRECIO) AS PROMEDIO_PRECIO FROM PRODUCTOS;
SELECT MAX(PRECIO) AS PRECIO_MAXIMO FROM PRODUCTOS;
SELECT MIN(PRECIO) AS PRECIO_MINIMO FROM PRODUCTOS;
SELECT ROUND(AVG(PRECIO), 2) AS PROMEDIO_REDONDEADO FROM PRODUCTOS;
```

### SQL: Insert, Update, Delete + Returning

Ejemplos:

```sql
INSERT INTO PRODUCTOS (NOMBRE, PRECIO) VALUES ('I2', 2000.50);
UPDATE PRODUCTOS SET PRECIO = 5000 WHERE NOMBRE = 'I5';
DELETE FROM PRODUCTOS WHERE NOMBRE = 'I5';

-- Recuperar el id que se genera o se actualiza será muy útil en nuestros programas Java.
INSERT INTO PRODUCTOS (NOMBRE, PRECIO) VALUES ('Monitor 50"', 1200) RETURNING *;
UPDATE PRODUCTOS SET PRECIO = PRECIO + 20 WHERE NOMBRE = 'I4' RETURNING ID;
```

### SQL: Data Definition Language

Hasta ahora hemos manipulado datos, lo que se conoce como DML (Data Manipulation Language).

Ahora vamos a ver la definición de esos datos y sentencias SQL para crear o modificar la estructura de esa BD, lo que se conoce como DDL (Dada Definition Language).

Ejemplos:

```sql
CREATE TABLE students (
  id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(100) UNIQUE NOT NULL,
  birth_date DATE
);

INSERT INTO students (name, email, birth_date) VALUES
('Ana García López', 'ana.garcia@example.com', '2020-10-11'),
('Carlos Martínez Ruiz', 'carlos.martinez@example.com', '2020-10-11'),
('Lucía Fernández Soto', 'lucia.fernandez@example.com', '2010-10-11'),
('David Sánchez Pérez', 'david.sanchez@example.com', '2001-10-11'),
('Marta Rodríguez Gil', 'marta.rodriguez@example.com', '1992-10-11'),
('Javier López Martín', 'javier.lopez@example.com', '1978-10-11'),
('Elena González Díaz', 'elena.gonzalez@example.com', '1981-10-11'),
('Pablo Torres Ramos', 'pablo.torres@example.com', '1996-10-11'),
('Sofía Herrera Vidal', 'sofia.herrera@example.com', '2001-10-11'),
('Miguel Navarro Castro', 'miguel.navarro@example.com', '2007-10-11');

-- Esta la creamos para borrarla.
CREATE TABLE students2 (
  id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(100) UNIQUE NOT NULL,
  birth_date DATE
);

DROP TABLE IF EXISTS students2;

ALTER TABLE students ADD COLUMN dni VARCHAR(20);
ALTER TABLE students RENAME COLUMN name TO full_name;
ALTER TABLE students ALTER COLUMN dni TYPE INTEGER USING dni::INTEGER;
ALTER TABLE students DROP COLUMN birthdate;

-- Elimina todos los datos
TRUNCATE TABLE students;
```

### SQL: Procedimientos y funciones almacenadas

Un procedimiento almacenado es un bloque de código SQL que se guarda y se ejecuta dentro del motor de la base de datos.

Los procedimientos y funciones generados se pueden usar desde Java.

Ejemplos:

```sql
-- CREACIÓN DE UN PROCEDIMIENTO
CREATE OR REPLACE PROCEDURE saludar(nombre TEXT)
LANGUAGE plpgsql
as $$
BEGIN
  RAISE NOTICE 'Hola, %!', nombre;
END
$$;

-- El problema es que SQuirreL usa ; para separar sentencias y no interpreta bien los bloques $$ ... $$ de PostgreSQL. La forma más cómoda para esta prueba es usar comillas simples en lugar de $$:
CREATE OR REPLACE PROCEDURE saludar(nombre TEXT)
LANGUAGE plpgsql
AS '
BEGIN
  RAISE NOTICE ''Hola, %!'', nombre;
END;
';

--Fíjate en las comillas duplicadas de ''Hola, %!'': son necesarias porque ahora el cuerpo del procedimiento está entre comillas simples.

-- Para llamar
CALL saludar('José Manuel');

-- CREACIÓN DE UNA FUNCIÓN
CREATE OR REPLACE FUNCTION count_students()
RETURNS INTEGER
LANGUAGE SQL
AS $$
  SELECT COUNT(*) FROM students;
$$;

-- Pero de nuevo, para SQuirreL, hacerlo así:
CREATE OR REPLACE FUNCTION count_students()
RETURNS INTEGER
LANGUAGE SQL
AS '
  SELECT COUNT(*) FROM students;
';

-- Para llamar
SELECT count_students();

-- OTRA FUNCIÓN
CREATE OR REPLACE FUNCTION find_By_Id_Students(id_student INTEGER)
RETURNS SETOF students
LANGUAGE SQL
AS $$
  SELECT * FROM students WHERE id = id_student;
$$;

-- Pero de nuevo, para SQuirreL, hacerlo así:
CREATE OR REPLACE FUNCTION find_By_Id_Students(id_student INTEGER)
RETURNS SETOF students
LANGUAGE SQL
AS '
  SELECT * FROM students WHERE id = id_student;
';

-- Para llamar
SELECT find_By_Id_Students(10);
SELECT FULL_NAME FROM find_By_Id_Students(10);
```

### SQL: Índices en base de datos

En esta clase veremos la gestión de índices.

Un índice en BD es como el índice de un libro. Nos va a permitir encontrar los datos de forma más rápida sin tener que leer página a página.

En un SELECT sin índice, PostgreSQL tiene que recorrer toda la tabla para encontrar el dato. Esto se llama escaneo secuencial.

Mientras, con un índice, PostgreSQL lo que hace es acceder directamente al conjunto de filas que coinciden. Para esto utilizan un árbol B (que no significa binario, sino B). En dicho árbol, existe un balanceo eficiente, es decir, más o menos va a haber la misma cantidad de nodos en el lado izquierdo y en el lado derecho.

![alt Árbol B](./images/12-ArbolB.png)

Ejemplos:

```sql
CREATE TABLE products (
  id SERIAL PRIMARY KEY,
  name TEXT,
  price NUMERIC,
  category_id INTEGER
);

INSERT INTO products (name, price, category_id) VALUES
('Teclado mecánico', 89.99, 2),
('Ratón inalámbrico', 34.50, 2),
('Monitor 24 pulgadas', 179.00, 1),
('Auriculares Bluetooth', 59.95, 4),
('Base para portátil', 27.80, 5),
('Webcam Full HD', 44.99, 2),
('Disco SSD 1 TB', 92.40, 3),
('Memoria USB 64 GB', 12.99, 3),
('Altavoz portátil', 39.90, 4),
('Hub USB-C', 29.75, 5),
('Producto sin categoría', 0.01, NULL)
;

-- Con este analyze obtenemos una serie de estadísticas de la ejecución de este SELECT.
EXPLAIN ANALYZE SELECT * FROM PRODUCTS WHERE PRICE > 50;

-- Ejecutando esto, me indica Seq Scan, es decir, una secuencia de escaneo, que significa que va a tardar más que si utilizáramos índices.

-- CREAMOS ÍNDICE
CREATE INDEX idx_price ON products(price);

-- Si volvemos a ejecutar el analyze
EXPLAIN ANALYZE SELECT * FROM PRODUCTS WHERE PRICE > 50;

-- Nos sigue indicando Seq Scan. Esto es porque son tan pocos datos los que tenemos que no tiene sentido un índice.

-- Forzamos el uso del índice
SET enable_seqscan = OFF;

-- Si volvemos a ejecutar el analyze
EXPLAIN ANALYZE SELECT * FROM PRODUCTS WHERE PRICE > 50;

-- Y ahora si me aparece Index Scan using idx_price on products
```

### SQL: Inner Join, Left Join & Right Join

En esta clase vamos a usar un SELECT en más de una tabla.

Ejemplos:

```sql
CREATE TABLE categories (
  id SERIAL PRIMARY KEY,
  name TEXT
);

INSERT INTO categories (name) VALUES
('Informática'),
('Periféricos'),
('Almacenamiento'),
('Audio'),
('Accesorios'),
('Oficina'),
('Hogar'),
('Deportes'),
('Libros'),
('Videojuegos');

ALTER TABLE products
ADD CONSTRAINT fk_products_category
FOREIGN KEY (category_id)
REFERENCES categories(id);

-- Se buscan las coincidencias en ambas tablas. Si una es null no sale registro.
SELECT pro."name" as producto, cat.name as categoria
FROM products pro
INNER JOIN categories cat ON pro.category_id = cat.id;

-- Saldrán registros de la parte derecha de la tabla (categories), aunque no haya registros coincidentes
-- en la parte izquierda (products)
SELECT pro."name" as producto, cat.name as categoria
FROM products pro
RIGHT JOIN categories cat ON pro.category_id = cat.id;

-- Saldrán registros de la parte izquierda de la tabla (products), aunque no haya registros coincidentes
-- en la parte derecha (categories)
SELECT pro."name" as producto, cat.name as categoria
FROM products pro
LEFT JOIN categories cat ON pro.category_id = cat.id;
```

### Transacciones desde SQL

Vamos a ver en esta clase las transacciones SQL.

Una transacción es un conjunto de operaciones SQL que se ejecutan como una unidad lógica. Todas las operaciones dentro de la transacción deben completarse correctamente.

Si alguna de las operaciones falla, todo el conjunto debe revertirse, es decir, hacer `rollback`.

Y, si todo va bien, se deberá hacer `commit`.

Ejemplos:

```sql
-- Este bloque funciona bien.
START TRANSACTION;

-- Insertamos un nuevo producto
INSERT INTO products (name, price, category_id) VALUES ('Gears of Wars', 29.99, 9);

-- Disminuimos el precio del producto con ID 11
UPDATE products SET price = price - 10 WHERE id = 11;

COMMIT;

-- Pero este no debe funcionar bien, porque he puesto una categoría que no existe
-- Nos da un error y en Squirrel tenemos que escribir la operación ROLLBACK!
START TRANSACTION;
INSERT INTO products (name, price, category_id) VALUES ('Gears of Wars', 29.99, 25);
UPDATE products SET price = price - 10 WHERE id = 11;
COMMIT;

ROLLBACK;
```

## Persistencia en base de datos con JDBC

### Introducción a la sección

El SQL que aprendimos nos lo vamos a llevar a JDBC.

JDBC (Java Database Connectivity) es una API que nos hace de puente de comunicación entre nuestra aplicación y las bases de datos **relacionales**. Con esta API podremos hacer consultas, insertar datos, ejecutar funciones almacenadas, manejar transacciones, etc.

Vamos a aprender un patrón arquitectónico nuevo, el Singleton, y lo vamos a transformar en un recurso sincronizado.

Vamos a trabajar también con un pool de conexiones, usando la librería HikariCP.

Es decir, vamos a trabajar con:

- Una conexión.
- Una conexión sincronizada.
- Un pool de conexiones.

### Temas puntuales de la sección

**Persistencia en Base de Datos con JDBC**

En esta sección, exploramos cómo interactuar con bases de datos desde Java utilizando **JDBC (Java Database Connectivity)**, aprendiendo desde las operaciones básicas hasta técnicas avanzadas como **transacciones, pools de conexiones y el patrón DAO**.

Comenzamos con una introducción a la sección y un repaso de los temas clave, estableciendo las bases para trabajar con bases de datos relacionales desde Java.

Nuestro primer paso fue entender **DriverManager y Connection**, los componentes esenciales para establecer comunicación con la base de datos. Luego, ejecutamos consultas **SELECT e INSERT desde Java**, aprendiendo a recuperar y almacenar datos de manera eficiente.

Un tema crítico que abordamos fue el **problema de SQL Injection**, entendiendo sus riesgos y cómo prevenirlo mediante el uso de **PreparedStatement**. Seguimos con operaciones de **UPDATE y DELETE**, completando así el conjunto básico de operaciones CRUD.

Para optimizar el manejo de conexiones, implementamos el **patrón Singleton** en la conexión a la base de datos, asegurando una única instancia global. Luego, dimos un salto en eficiencia configurando un **pool de conexiones con HikariCP**, una de las librerías más rápidas y confiables, y lo combinamos con **Logback** para un mejor monitoreo.

Profundizamos en el modelado de datos al trabajar con **tablas relacionadas (categories y products)**, implementando el patrón **DAO (Data Access Object)** para **ProductDAO y CategoryDAO**, lo que nos permitió manejar consultas complejas de manera estructurada.

Uno de los pilares de la sección fue el manejo de **transacciones en JDBC**, que cubrimos en dos partes: desde los conceptos básicos hasta su implementación en un **ProductService**, donde aplicamos operaciones **CRUD con control transaccional**, garantizando consistencia en los datos.

Finalmente, probamos nuestro servicio y exploramos cómo ejecutar **funciones y procedimientos almacenados** directamente desde Java, cerrando con una revisión del código fuente completo para consolidar lo aprendido.

Esta sección sentó las bases para aplicaciones Java robustas y escalables, demostrando cómo **JDBC, los pools de conexiones y las transacciones** son esenciales en el desarrollo de sistemas que interactúan con bases de datos.

### DriverManager & Connection

Ver documento: [JDBC - Java](./Descargas/10-JDBC-Java.pdf)

En el proyecto `01-Playground` creamos:

- `config`: Nuevo Package.
  - `AppConfig`
    - Clase para obtener datos de los ficheros properties de cada carpeta `resource/secxx`.
- `sec10`: Nuevo Package
  - `db`: Nuevo Package.
    - `ConnectionDB`
      - Clase para establecer una conexión con una BD PostgreSQL.
  - `Lec01EjemploConexion`
    - Clase principal.

En la carpeta `resources`creamos:

- `sec10`: Nueva Carpeta.
  - `application.properties`

En la raiz del proyecto creamos:

- `pom.xml`
  - Añadimos la dependencia postgresql: https://mvnrepository.com/artifact/org.postgresql/postgresql
- `secrets.env`
  - Se añade a `.gitignore`
  - Hay que cambiar el nombre de `secrets.env.template` a `secrets.env` e informar los datos correctos.

### SQL desde Java: Select & Insert Into

Vamos a seleccionar e insertar datos en la base de datos desde Java.

- Eliminamos todas las tablas que creamos en la sección anterior y creamos la tabla `products` con algunos registros.

```sql
DROP TABLE IF EXISTS productos;
DROP TABLE IF EXISTS products;
DROP TABLE IF EXISTS students CASCADE;
DROP TABLE IF EXISTS categories;

CREATE TABLE products (
  id SERIAL PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  price NUMERIC(10, 2) NOT NULL,
  stock INTEGER NOT NULL
);

INSERT INTO products (name, price, stock) VALUES
('Teclado mecánico', 89.99, 15),
('Ratón inalámbrico', 29.95, 32),
('Monitor 27 pulgadas', 249.90, 8),
('Base para portátil', 34.50, 20),
('Webcam Full HD', 59.99, 12),
('Auriculares Bluetooth', 79.90, 18),
('Disco SSD 1 TB', 94.75, 10),
('Memoria USB 64 GB', 12.99, 45),
('Cable HDMI 2 metros', 9.95, 60),
('Alfombrilla de ratón', 14.50, 25);
```

En el proyecto `01-Playground` creamos:

- `sec10`
  - `product`: Nuevo Package.
    - `Product`
      - Clase de producto.
    - `ProductDAO`
      - Es la clase DAO (Data Access Object) que contiene las consultas SQL.
      - Vemos la instrucción `PreparedStatement`.
      - Vemos las instrucciones `Statement` y `Resulset`.
      - Hacemos inserciones y lecturas.
  - `Lec02EjemploDAO`
    - Clase principal.

### Problemas con SQL Injection

Vamos a hablar de `PreparedStatement` y de `Statement`, viendo cuales son las diferencias entre ellos y los problemas que pueden surgir.

Para hacer un insert en `ProductDAO`, tenemos, entre otras, estas instrucciones:

```java
// La manera de pasarle parámetros a una consulta SQL es usando las interrogaciones
String sql = "INSERT INTO products (name, price, stock) " +
              "VALUES (?, ?, ?)";

Connection connection = ConnectionDB.connection();
PreparedStatement statement = connection.prepareStatement(sql);

statement.setString(1, product.getName());
statement.setDouble(2, product.getPrice());
statement.setInt(3, product.getStock());

int rows = statement.executeUpdate();
```

Para hacer un select en `ProductDAO`, tenemos, entre otras, estas instrucciones:

```java
String sql = "SELECT * FROM products";
List<Product> products = new ArrayList<>();

Connection connection = ConnectionDB.connection();
// Esto es posible en un SELECT, pero lo vamos a evitar igualmente
// Statement statement = connection.createStatement();
// ResultSet resultSet = statement.executeQuery(sql);
PreparedStatement statement = connection.prepareStatement(sql);
ResultSet resultSet = statement.executeQuery();

while (resultSet.next()) {
    Product product = new Product(
            resultSet.getString("name"),
            resultSet.getDouble("price"),
            resultSet.getInt("stock")
            );

    products.add(product);
}
```

**¿En qué consiste la inyección SQL?**

Nosotros podemos hacer un insert usando un `Statement` en vez de un `PreparedStatement`. Para ello, la consulta SQL se monta concatenando un String, es decir, no usamos las interrogaciones. Por ejemplo:

```java
String sql = "INSERT INTO products (name, price, stock) " +
             "VALUES ('" + name + "', " + price + ", " + stock + ")";

Connection connection = ConnectionDB.connection();
Statement statement = connection.createStatement();
statement.executeUpdate(sql);
```

Pero no debemos hacerlo así, porque esto tiene un grave problema de seguridad llamado SQL Injection.

Imaginemos que las variables `name`, `price` y `stock` vienen de un formulario, y el usuario envía los siguientes datos (notar el nombre del producto):

```
"Televisor Samsung'); DROP TABLE products; --"
29.99
10
```

Lo que hemos hecho es separar, usando punto y coma, el nombre del producto "Televisor Samsung')" de otra sentencia SQL que también se va a ejecutar. La consulta va a quedar así:

```sql
INSERT INTO products (name, price, stock) VALUES ('Televisor Samsung');
DROP TABLE products; --', 29.99, 10)
```

Y esa sentencia DROP que nos ha colado el usuario, va a borrar la tabla `products`.

Es por esto que la forma de construir una consulta a base de concatenaciones de variables NO podemos usarla, porque NO ES SEGURA.

La manera segura consiste en usar `PreparedStatement` en vez de `Statement`, usando las interrogaciones que serán sustituidas por variables de manera segura, ya que `PreparedStatement` está hecho para evitar dichas inyecciones SQL.

### SQL desde Java: Update & Delete

Seguimos en la clase DAO, trabajando con `PreparedStatement` para poder actualizar y eliminar registros de bases de datos en Java.

En el proyecto `01-Playground` modificamos:

- `sec10`
  - `product`
    - `ProductDAO`
      - Añadimos la actualización y eliminación de registros.

### El patrón: La conexión Singleton

En esta clase vamos a ver un patŕon de diseño llamado Singleton.

La clase `ConnectionDB` que creamos dentro del paquete `sec10.db` es una clase utilitaria.

Cada vez que llamamos a esta clase, al método `connection()`, por ejemplo en la clase `ProductDAO` del paquete `sec10.product` estamos generando una nueva conexión. Esto lo vemos aquí en este ejemplo:

En el proyecto `01-Playground` creamos:

- `sec10`
  - `Lec03MultiplesConexiones`
    - Ejemplo donde vemos como cada llamada a `ConnectionDB` genera una nueva conexión (diferentes direcciones de memoria)

Esto no es necesario ni es una buena práctica.

Utilizaremos el patrón Singleton para, cada vez que llamemos a `ConnectionDB` se devuelva la misma conexión. Solo la primera llamada generará una instancia de `Connection`.

En el proyecto `01-Playground` creamos:

- `sec10`
  - `singleton`: Nuevo Package
    - `DatabaseConnection`
      - Ejemplo de creación de Connection usando el patŕon singleton.
  - `Lec04ConexionSingleton`
    - Programa Main que llama varias veces a DatabaseConnection.
    - Vemos que la conexión siempre es la misma (misma dirección de memoria).

Todo esto tiene un problema.

¿Qué sucede en un entorno donde tenemos dos hilos y ambos llaman a `getInstance()` al mismo tiempo? Se crearán dos instancias, rompiendo el patrón singleton.

La solución para este problema es anotar el método `getInstance()` con la palabra clave `synchronized`. De esta manera, transformamos este método en un recurso compartido.

Cuando uno de los hilos ingresa a este método, bloquea el ingreso al resto de los hilos, es decir, solo podrá ingresar uno al mismo tiempo.

### Pool de conexiones: configuración HikariCP

Vamos a ver por qué vamos a usar HikariCP para hacer un pool de conexiones:

- La primera clase de `sec10.db` llamada `ConnectionDB` era para aprender porque cada llamada genera una instancia y esto es muy ineficiente. Nada más.
- La segunda clase de `sec10.singleton` llamada `DatabaseConnection` era para aprender el patŕon singleton. Esta solución es interesante porque nos protege si muchos hilos quieren entrar a la aplicación y en todo momento solo trabajamos con una instancia, lo que es eficiente.

Pero, ¿realmente está preparado `DatabaseConnection` para trabajar en un entorno de múltiples hilos? La realidad es que no, porque no es thread safe.

Si dos hilos intentan usar el mismo recurso (la conexión) al mismo tiempo, puede acabar ocurriendo una corrupción de estado, errores de concurrencia o un comportamiento inesperado.

Cuando estamos trabajando con múltiples hilos, no conviene trabajar con una única conexión compartida para toda la aplicación. Hay que tener varias conexiones.

Es por eso que, en la práctica, usamos un pool de conexiones, como por ejemplo HikariCP, que usa Spring Boot.

Un pool de conexiones es un conjunto de conexiones que se crean por adelantado y se van a reutilizar, es decir, no tenemos que crear una conexión nueva cada vez.

Vamos a hacer un ejemplo de pool de conexiones.

- Lo primero que tenemos que hacer es instalar HikariCP en `pom.xml`, que es uno de los pools más rápidos y usados en aplicaciones profesionales. Maneja múltiples conexiones y las va administrando según la demanda que tengan. Buscando en MVNRepository, la podemos encontrar aquí: https://mvnrepository.com/artifact/com.zaxxer/HikariCP

En el proyecto `01-Playground` creamos:

- `sec11`: Nuevo Package.
  - `pool`: Nuevo Package.
    - `ConnectionPool`
      - Ejemplo de creación de Connection usando un pool de conexiones de HikariCP.
      - Establecemos la configuración básica.

En la carpeta `resources` creamos:

- `sec11`: Nueva Carpeta.
  - `application.properties`
    - Están todas las propiedades explicadas.

### Pool de conexiones: HikariCP + logback

En el proyecto `01-Playground` continuamos con:

- `sec11`
  - `pool`
    - `ConnectionPool`
      - Terminamos la clase, en concreto el método `getConnection()`.
  - `product`: Nuevo paquete.
    - `Product`
      - Clase de producto.
    - `ProductDAO`
      - Es la clase DAO (Data Access Object) que contiene las consultas SQL.
      - Vemos como usar la clase `ConnectionPool` para obtener la conexión del pool.
  - `Lec01PoolConexiones`
    - Es la clase principal.

Cuando ejecutamos el proyecto, aparece este `Warning`:

```
SLF4J(W): No SLF4J providers were found.
SLF4J(W): Defaulting to no-operation (NOP) logger implementation
SLF4J(W): See https://www.slf4j.org/codes.html#noProviders for further details.
```

Esto es porque HikariCP quiere mantener una bitacora para registrar lo que hace, si hay excepciones de timeout, etc., que hemos informado en la configuración de HikariCP, pero no tenemos nada en nuestro proyecto para ello.

Para que HikariCP registre esta bitacora, vamos a trabajar la dependencia `Logback` (la más sencillita de usar es la que indica Hikari, es decir `SLF4J`).

- Tenemos que instalar `Logback` en `pom.xml`. Buscando en MVNRepository, la podemos encontrar aquí: https://mvnrepository.com/artifact/ch.qos.logback/logback-classic

Volvemos a ejecutar el programa y vemos toda la información que escribe Hikari en la consola.

En el proyecto `01-Playground` continuamos con:

- `sec11`
  - `product`
    - `ProductDAODos`
      - Hacemos un ajuste con respecto a `ProductDAO` de `sec10`.

Si comparamos los dos DAO, `ProductDAO` de `sec10` es más directo, tiene menos capas de abstracción. La desventaja es que, si necesitamos cambiar como se obtienen las conexiones, tenemos que modificar todos los métodos.

Sin embargo, `ProductDAODos` de `sec11` no tiene ese problema. Solo hay un punto donde tendríamos que modificar como se obtiene la conexión.

Este caso es pequeño, pero imaginemos un gran proyecto donde hay muchos sitios donde se obtiene una conexión. Ahí el problema puede ser más evidente.

### La tabla categories y su relación con products

Vamos a crear una nueva tabla en la base de datos, llamada `categories`. Cada producto tendrá una categoría asociada.

También vamos a eliminar la tabla `products` y la vamos a volver a crear, pero ahora con un campo nuevo que asocia el `id` de la categoría de la tabla `products` con el de `categories`.

```sql
CREATE TABLE categories (
  id SERIAL PRIMARY KEY,
  name VARCHAR(100) NOT NULL
);

DROP TABLE products;

CREATE TABLE products (
  id SERIAL PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  price NUMERIC(10, 2) NOT NULL,
  stock INTEGER NOT NULL DEFAULT 0,
  category_id INTEGER REFERENCES categories(id)
);

CREATE INDEX idx_products_category ON products(category_id);
```

### Relaciones entre tablas: ProductDAO & CategoryDAO

Vamos a agregarle una categoría a nuestro producto.

En el proyecto `01-Playground` continuamos con:

- `sec11`
  - `category`: Nuevo Package.
    - `Category`
      - Clase de categoría.
    - `CategoryDAO`
      - Es la clase DAO (Data Access Object) que contiene las consultas SQL.
      - Vamos a trabajar con un nuevo paradigma, en concreto con un atributo de tipo `Connection` que vamos a inicializar en el constructor.
  - `product`
    - `Product`
      - Añadimos un campo de tipo `Category`.
    - `ProductDAO`
      - Añadimos el campo de tipo `Category`.

### JDBC: Transacciones

Vamos a crear un servicio y trabajar con una transacción.

Una transacción es un bloque de código SQL que se ejecuta como una unidad. Si necesitamos realizar diferentes operaciones, y una de esas operaciones falla, al final no se realizará ninguna, se hará un rollback, echando atrás los cambios que ya se hubieran producido.

Si todo va bien, ejecutaremos un commit para confirmar los cambios.

En el proyecto `01-Playground` continuamos con:

- `sec11`
  - `product`
    - `ProductService`
      - Este servicio va a manejar las operaciones a la BD.
  - `Lec01PoolConexiones`
    - Añadimos `ProductService`.

### CRUD con transacciones: el Product Service

Vamos a completar el CRUD.

En el proyecto `01-Playground` continuamos con:

- `sec11`
  - `product`
    - `ProductService`
      - Completamos el CRUD.
  - `Lec01PoolConexiones`
    - Añadimos llamadas al servicio para actualizar, eliminar y mostrar todos los productos.

### JDBC: Funciones y procedimientos almacenados

Vamos a ejecutar la función almacenada `find_By_Id_Students` que creamos en PostgreSQL, pero desde JDBC.

Creamos usando SQuirreL la tabla `Student`, con datos:

```sql
CREATE TABLE students (
  id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(100) UNIQUE NOT NULL,
  birth_date DATE
);

INSERT INTO students (name, email, birth_date) VALUES
('Ana García López', 'ana.garcia@example.com', '2020-10-11'),
('Carlos Martínez Ruiz', 'carlos.martinez@example.com', '2020-10-11'),
('Lucía Fernández Soto', 'lucia.fernandez@example.com', '2010-10-11'),
('David Sánchez Pérez', 'david.sanchez@example.com', '2001-10-11'),
('Marta Rodríguez Gil', 'marta.rodriguez@example.com', '1992-10-11'),
('Javier López Martín', 'javier.lopez@example.com', '1978-10-11'),
('Elena González Díaz', 'elena.gonzalez@example.com', '1981-10-11'),
('Pablo Torres Ramos', 'pablo.torres@example.com', '1996-10-11'),
('Sofía Herrera Vidal', 'sofia.herrera@example.com', '2001-10-11'),
('Miguel Navarro Castro', 'miguel.navarro@example.com', '2007-10-11');
```

En el proyecto `01-Playground` creamos:

- `sec12`: Nuevo Package.
  - `pool`: Nuevo Package.
    - `ConnectionPool`
      - Ejemplo de creación de Connection usando un pool de conexiones de HikariCP.
      - Establecemos la configuración básica.
  - `Student`:
    - Clase con atributos.
  - `Lec01Student`
    - Clase Main.

En la carpeta `resources` creamos:

- `sec12`: Nueva Carpeta.
  - `application.properties`
    - Están todas las propiedades explicadas.

## Integración: JDBC, DAO y Transacciones en una App MVC

### Introducción a la sección

La idea es partir del proyecto `01-Playground`, paquetes `sec05` y `config`, que estaba creado usando el patrón arquitectónico MVC, y vamos a sustituir el almacenamiento en memoria por una nueva capa de persistencia en base de datos, usando transacciones.

También vamos a añadir una nueva clase `Category`, ya que estábamos usando un enumerado.

Una cosa muy importante de este proyecto es la división de responsabilidades por capa.

### Temas puntuales de la sección

**Integración: JDBC, DAO y Transacciones en una App MVC**

En esta sección, profundizamos en la integración de bases de datos en una aplicación Java utilizando **JDBC**, el patrón **DAO (Data Access Object)** y el manejo de **transacciones**, todo dentro de una arquitectura **Modelo-Vista-Controlador (MVC)**. Aplicamos estos conceptos en un **proyecto final** que consolida los conocimientos adquiridos.

Comenzamos con una introducción a la sección y un repaso de los **temas clave**, preparando el terreno para el desarrollo de un sistema robusto de persistencia. Implementamos un **pool de conexiones** para optimizar el acceso a la base de datos, mejorando el rendimiento de nuestra aplicación.

El enfoque práctico nos llevó a **persistir entidades como Category**, refactorizando el **ProductDAO** para hacerlo más eficiente y escalable. Exploramos **búsquedas avanzadas** con **ProductDAO** y diseñamos un **repositorio híbrido** que combina DAO con una **caché en memoria**, optimizando el acceso a datos frecuentes.

Avanzamos con tareas específicas en **CategoryDAO** y aprendimos a **guardar relaciones entre Category y Product** en la base de datos, asegurando la integridad referencial. Además, implementamos la **modificación de productos** en dos partes, cubriendo tanto actualizaciones simples como operaciones más complejas.

Uno de los pilares de la sección fue el manejo de **transacciones**, que abordamos en tres etapas: desde los conceptos básicos hasta su implementación en escenarios reales, garantizando **consistencia y atomicidad** en operaciones críticas.

Finalizamos la integración puliendo detalles y revisando el código fuente completo, asegurándonos de que la aplicación cumpla con los estándares de una **arquitectura limpia y mantenible**.

Esta sección no solo reforzó el uso de **JDBC y DAO**, sino que también demostró cómo las **transacciones** son esenciales en aplicaciones empresariales reales, preparándonos para desarrollar sistemas más robustos y profesionales.

### Proyecto final: El pool de conexiones

Vamos a crear un nuevo proyecto llamado `02-JDBC`.

![alt JDBC Project](./images/13-JDBCProject.png)

Copiaremos todo lo que hay en el proyecto `01-Playground`, paquetes `sec05` y `config`. Este es nuestro punto de partida.

- Modificamos `pom.xml` para añadir las siguientes dependencias:
  - `lombok`
  - `postgresql`
  - `HikariCP`
  - `logback`
    - Pero lo comentamos, porque interrumpe muchísimo la experiencia de usuario con tanto mensaje en consola.
- En la raiz creamos el archivo `secrets.env`, que se añade a `.gitignore`
  - Hay que cambiar el nombre de `secrets.env.template` a `secrets.env` e informar los datos correctos.
- En `resources` creamos el fichero `application.properties` con la configuración del pool de conexiones.

- `db`: Nuevo Package.
  - `ConnectionPool`:
    - Creación de Connection usando un pool de conexiones de HikariCP.

### Proyecto final: Persistiendo Category

En el proyecto `02-JDBC` creamos:

- `category`: Nuevo Package.
  - `model`: Nuevo Package.
    - `Category`
      - Clase categoría.
  - `persistence`: Nuevo Package.
    - `CategoryDAO`
      - Es la clase DAO (Data Access Object) que contiene las consultas SQL.

### Refactorizando ProductDAO

En el proyecto `02-JDBC` modificamos:

- `product`
  - `model`
    - `Product`
      - Sustituimos el tipo enum `ProductCategory` por un campo del tipo de la clase `Category`.
  - `persistence`: Nuevo Package.
    - `ProductDAO`
      - Es la clase DAO (Data Access Object) que contiene las consultas SQL.
      - Vemos en el método save() otra forma de obtener un id generado.

### Repositorio híbrido: DAO + caché en memoria

Vamos a integrar nuestra clase DAO a nuestro repositorio.

La idea central es trabajar con un repositorio híbrido, es decir, vamos a trabajar con listas y con bases de datos.

En el proyecto `02-JDBC` modificamos:

- `product`
  - `repository`
    - `ProductRepositoryServices`
      - Integramos la clase DAO.
      - Como llevamos en paralelo una lista, no tenemos que acceder a BD para las búsquedas, porque ya las tenemos en la lista. Con esto optimizamos nuestros recursos.
      - Ojo, es como to-do, si tenemos millones de productos, tener una lista en memoria puede ser un problema.
  - `view`
    - `ProductView`
      - Corregimos los errores que aparezcan, que tienen que ver con que ya no usamos el enumerado `ProductCategory` (hay que quitarlo) y con recoger en el `catch` la excepción `SQLException`.
  - `service`
    - `ProductService`
      - Arreglamos los errores que tienen que ver con ir relanzando la excepción `SQLException`.
  - `controller`
    - `ProductController`
      - Arreglamos los errores que tienen que ver con ir relanzando la excepción `SQLException`.
- `Main`
  - Modificamos para mandar al constructor de `ProductRepositoryServices` lo necesario, que con la modificación ha cambiado.

NOTA: Sobre el warning siguiente al ejecutar:

```
Opción: 15:32:50.315 [HikariPool-1:housekeeper] WARN com.zaxxer.hikari.pool.ProxyLeakTask -- Connection leak detection triggered for org.postgresql.jdbc.PgConnection@345965f2 on thread main, stack trace follows
java.lang.Exception: Apparent connection leak detected
	at com.zaxxer.hikari.HikariDataSource.getConnection(HikariDataSource.java:99)
	at com.jmunoz.db.ConnectionPool.getConnection(ConnectionPool.java:40)
	at com.jmunoz.Main.main(Main.java:26)
```

Respuesta

```
Lo que está pasando no es un problema de PreparedStatement ni de ResultSet, sino del ciclo de vida real de la Connection que abrimos en el main. El mensaje de Hikari es coherente con la configuración: al tener leakDetectionThreshold en 15000 ms, si una conexión permanece abierta más de ese tiempo sin volver al pool, Hikari asume que hay una fuga y emite la advertencia exactamente alrededor del segundo 16.

En tu código, la Connection se abre correctamente dentro del try-with-resources, pero el punto clave es que esa conexión vive mientras el main siga ejecutándose. En nuestro caso, el main no termina rápido porque view.showMenu() es un proceso interactivo que probablemente bloquea el hilo principal esperando input del usuario. Mientras el menú está activo, la conexión sigue abierta, marcada como “active” en el pool, y nunca vuelve a estado idle. Desde la perspectiva de Hikari, eso es indistinguible de una fuga.

Por eso el stacktrace apunta siempre a ConnectionPool.getConnection() y al main: la conexión no se perdió, simplemente está retenida demasiado tiempo. El pool no espera a que el programa termine, espera a que la conexión se libere dentro de un tiempo razonable. Mantener una única conexión abierta durante toda la vida de la aplicación es justo el patrón que un pool intenta evitar.

La solución conceptual no pasa por tocar el threshold ni por más try-with-resources internos, sino por no gestionar la conexión en el main. En un diseño correcto, el pool entrega una conexión por operación, no por aplicación. Cada DAO o repositorio debería pedir la conexión cuando la necesita y liberarla inmediatamente después. El main solo debería inicializar el pool, no retener conexiones.

Más adelante, la clase Main va a quedar así

public class Main {
    public static void main(String[] args) {
        try{
            CategoryDao categoryDao = new CategoryDao();
            ProductRepository repositoryServices = new ProductRepositoryServices(categoryDao);
            ProductService productService = new ProductService(repositoryServices);
            ProductController controller = new ProductController(productService);
            ProductView view = new ProductView(controller);
            view.showMenu();
        }catch (SQLException | InvalidProductDataException e){
            System.out.println(e.getMessage());
        }
    }
}

En otras palabras, el leak no ocurre porque “no se cierra” la conexión, sino porque se cierra demasiado tarde. Mientras showMenu() esté corriendo, la conexión sigue viva y Hikari hace exactamente lo que debe hacer: avisarte que hay una conexión retenida más tiempo del permitido. Esto también explica por qué el error es siempre reproducible y ocurre con precisión temporal.

Si movemos la obtención de la conexión dentro de cada operación de acceso a datos, o delegamos completamente la gestión de conexiones al pool dentro de los repositorios, el warning desaparece y el diseño queda alineado con el uso esperado de HikariCP.

Como solución temporal, mientras avanzamos en el curso, podemos aumentar el leakDetectionThreshold a 60000 (1 minuto) para que no moleste durante el desarrollo.

En applicacion.properties:

# De forma temporal, para desarrollo, luego dejarlo a 15000
datasource.leak-detection-threshold=60000
```

### Tareas en CategoryDAO

Hacemos algunos ajustes más a CategoryDAO

En el proyecto `02-JDBC` ajustamos:

- `category`
  - `persistence`
    - `CategoryDAO`
      - Añadimos una búsqueda por nombre de categoría `findCategoryByName()`.
      - El método `save()` va a devolver un `Optional<Category>` que ya venga con el id creado.
        - Recordar que esto se hizo en `ProductDAO`.

### Guardar category & product en la BD

Vamos a integrar la categoría cuando hacemos el alta de un producto.

En el proyecto `02-JDBC` modificamos:

- `product`
  - `view`
    - `ProductView`
      - Modificamos `addProduct()` para pedir al usuario que indique un nombre de categoría, y este nombre lo pasamos al producto que va al controlador para darlo de alta.
      - Tampoco indicamos al usuario que indique un id, ya que este se autogenera.
  - `repository`
    - `ProductRepositoryServices`
      - Añadimos un atributo `CategoryDAO` y añadimos su getter.
  - `service`
    - `ProductService`
      - Buscamos la categoría en el método `saveProduct()`, aprovechando el getter de `ProductRepositoryServices`.
- `Main`
  - Hacemos pruebas para ver si funciona el alta de un producto (y de su categoría)

### Modificando el producto

Vamos a integrar la categoría cuando hacemos la actualización de un producto.

En el proyecto `02-JDBC` modificamos:

- `view`
  - `ProductView`
    - Modificamos `updateProduct()` para pedir al usuario que indique un nombre de categoría y este nombre lo pasamos al producto que va al controlador para actualizarlo.
    - Si la categoría a modificar no existe, la crea.
    - La búsqueda del producto a actualizar la hacemos a BD, no a la lista en memoria.
  - `interfaces`
    - `ProductRepository`
      - Para la actualización es necesario traer el producto de BD (leerlo) en vez de utilizar la lista en memoria. Creamos el método `findByIdDB()`.
  - `repository`
    - `ProductRepositoryServices`
      - Implementamos `findByIdDB()`.
  - `service`
    - `ProductService`
      - Buscamos la categoría en el método `updateProduct()`, aprovechando el getter de `ProductRepositoryServices`.
      - Llamamos a `findByIdDB()`.
  - `controller`
    - `ProductController`
      - Creamos el punto de entrada a `findByIdDB()`, llamado `getProductByIdDB()`.
- `Main`
  - Hacemos pruebas para ver si funciona la modificación de un producto (y de su categoría)

### Transacciones

Vamos a incorporar transacciones a nuestro proyecto.

En el proyecto `02-JDBC` modificamos:

- `category`
  - `persistente`
    - `CategoryDAO`
      - Eliminamos el atributo `connection`.
      - A cada método tenemos que pasarle un atributo de tipo `Connection`.
      - Esto lo hacemos para garantizar una única transacción para múltiples operaciones en BD.
- `product`
  - `persistente`
    - `ProductDAO`
      - Eliminamos el atributo `connection`.
      - A cada método tenemos que pasarle un atributo de tipo `Connection`.
      - Esto lo hacemos para garantizar una única transacción para múltiples operaciones en BD.
  - `repository`
    - `ProductRepositoryService`
      - La conexión no la recibimos en el constructor.
        - Pero como hacemos una búsqueda, tenemos que crear una conexión, solo para esa búsqueda (que no es transaccional).
      - A cada método que vaya a `ProductDAO` o `CategoryDAO` tenemos que pasarle un atributo de tipo `Connection`.
      - Pasamos a cada método de `ProductDAO` la misma conexión, para asegurar que podemos hacer transacciones.
  - `interfaces`
    - `ProductRepository`
      - En cada método de la interface, tenemos que pasarle un atributo de tipo `Connection`.
  - `service`
    - `ProductService`
      - Este es el punto más crítico al añadir la transaccionalidad.
      - Aquí es donde creamos y pasamos la misma conexión en cada método, para garantizar transaccionalidad, a las operaciones que queramos hacer como atómicas.
      - Notar `setAutocommit(false)` cuando queremos iniciar una transacción y, luego, `commit()` o `rollback()` para terminar la operación.
      - Vaya bien o mal, al final volvemos a indicar `setAutocommit(true)` y cerramos la conexión.
- `Main`
  - Ya no mandamos la conexión en el Main, de eso se encarga el service.
  - Esto evita el warning `WARN com.zaxxer.hikari.pool.ProxyLeakTask` que hemos visto más arriba.

## Patrones de diseño y UML

### Introducción a la sección

En esta sección vamos a ver 7 patrones de diseño y diagramas UML.

Los patrones de diseño apuntan a clases y objetos, a diferencia de los patrones arquitectónicos como MVC, que apuntan a la app completa.

Veremos problemáticas que suelen surgir al realizar un proyecto, y como lo solucionan estos patrones de diseño.

También veremos qué son y como interpretar los diagramas UML.

### Temas puntuales de la sección

En esta sección exploramos en profundidad los **patrones de diseño más relevantes** en el desarrollo de software con Java, junto con su representación visual mediante **diagramas UML**. A través de ejemplos prácticos y clases secuenciales, comprendemos cómo aplicar estos patrones para lograr soluciones más **flexibles, mantenibles y escalables**.

Comenzamos con una introducción a los **fundamentos de los patrones de diseño**, propósito y clasificación (**creacionales, estructurales y de comportamiento**). Esto nos permite comprender el por qué detrás de cada patrón antes de implementarlo.

A lo largo de las clases, abordamos patrones específicos como:

- **Strategy**, para encapsular comportamientos y permitir su intercambio dinámico;
- **Singleton**, para garantizar una única instancia de una clase;
- **Factory Method**, que nos permite delegar la creación de objetos a subclases;
- **Observer**, ideal para sistemas de eventos y notificaciones;
- **Command**, que desacopla el emisor de una acción de su ejecutor;
- **Decorator**, para agregar funcionalidades a objetos de manera flexible;
- Y finalmente, el **Builder**, utilizado para construir objetos complejos paso a paso.

Cada patrón es presentado en **dos fases**: primero un problema de diseño y luego una solución a través de una explicación conceptual y un ejemplo práctico en Java, y luego complementado con su correspondiente **diagrama UML**, lo que refuerza la comprensión visual y arquitectónica del patrón.

### Introducción a los patrones de diseño

Ver documento: [Patrones de diseño](./Descargas/11-Patrones_de_diseño.pdf)

Creamos el proyecto `03-Patrones`.

![alt Proyecto Patrones](./images/15-PatronesProject.png)

### Patrón de diseño Strategy

El patrón Strategy es un patrón de diseño de comportamiento, que nos permite cambiar el comportamiento sin modificar las clases.

En el proyecto `03-Patrones` creamos:

- `strategy`: Nuevo Package
  - `problema`: Nuevo Package
    - `Mage`
    - `Warrior`
    - `Archer`

Estas tres clases tienen el método `attack()`. Queremos que la clase `Archer` además de atacar con flechas, pueda también lanzar un hechizo.

- `strategy`
  - `solucion`: Nuevo Package
    - `AttackStrategy`
      - Aislamos el comportamiento `attack()`.
    - `MeleeAttack`
      - Implementación de `AttackStragety`, donde implementamos el método `attack()` para un ataque cuerpo a cuerpo.
    - `MagicAttack`
      - Implementación de `AttackStragety`, donde implementamos el método `attack()` para un ataque usando magia.
    - `BowAttack`
      - Implementación de `AttackStragety`, donde implementamos el método `attack()` para un ataque usando flechas.

Lo que hacemos es aislar el comportamiento que nos está dando el problema, que es la estraegia `attack()`, en una interface.

Los tipos de ataque, como son por ejemplo, cuerpo a cuerpo, con espada, con flechas... serán implementaciones de `AttackStrategy`, donde implementamos el método `attack()`.

- `strategy`
  - `solucion`
    - `GameCharacter`
      - Clase abstracta con un atributo `name` y otro del tipo `AttackStrategy`.
      - Al personaje le podremos setear la estrategia del ataque que tenga.
      - Como sabemos que el personaje ataca, tendrá un método `attack()`

Ahora hemos creado una clase abstracta de tipo `GameCharacter`.

- `strategy`
  - `solucion`
    - `Mage`
    - `Warrior`
    - `Archer`

Estas tres clases son copias de las que hay en el package `problema`, pero ya solucionado el problema. En concreto, extienden de la clase abstracta `GameCharacter`, por lo que puedo setearle un comportamiento de ataque por defecto.

Con esto desacoplamos el personaje de los diferentes tipos de personaje y de los diferentes tipos de comportamiento que tienen.

- `strategy`
  - `Main`
    - Clase que monta todo.
    - Definimos los personajes usando el tipo de la clase abstracta.
    - Podemos usar sus ataques por defecto o indicarles nuevos ataques en tiempo de ejecución.

Este es el esquema UML del patrón Strategy:

![alt UML - Strategy](./images/14-UML_Strategy.png)

UML es un lenguaje estándar para visualizar el diseño de un sistema.

### Patrón de diseño Singleton

Singleton es un patrón de diseño creacional que proporciona un único punto de acceso global a esa instancia.

En el proyecto `03-Patrones` creamos:

- `singleton`: Nuevo Package
  - `problema`: Nuevo Package
    - `Enemy`
    - `Player`
    - `IdGenerator`
    - `Main`
      - Clase principal que asigna id a `Enemy` y a `Player` usando el generador de id `IdGenerator`.

Tenemos es un generador de Ids. Como tenemos muchas entidades en el sistema, queremos asignar a `Player` y a `Enemy` (y las demás que tuviera), un id.

Para eso generamos una clase `IdGenerator` que se inicializa en 0 y, cuando lo llaman, genera un id. Todo esto es es tiempo de ejecución.

El problema es que no queremos que la clase `Player` tenga el mismo id que la clase `Enemy`, y esto va a ocurrir por la forma en que hemos hecho nuestra clase `Main`, que es generando diferentes instancias de `IdGenerator` a través del constructor.

Esto lo podemos solucionar si solo tenemos una instancia para todo nuestro sistema que vaya generando un id.

- `singleton`
  - `solucion`: Nuevo Package
    - `Enemy`
    - `Player`
    - `IdGenerator`
      - Ahora tenemos solo una instancia.
    - `Main`
      - Clase principal que asigna id a `Enemy` y a `Player` usando el generador de id `IdGenerator`.

Este es el esquema UML del patrón Singleton:

![alt UML - Singleton](./images/16-UML_Singleton.png)

### Patrón de diseño Factory Method

Factory Method es un patrón de diseño creacional. En este patrón el código cliente no instancia objetos directamente utilizando el operador `new`. En su lugar, la creación se delega a una fábrica especializada, que decide que clase concreta instanciar. Esto permite que el cliente trabaje con abstracciones, sin acoplarse con implementaciones concretas.

Entonces, el objetivo principal es desacoplar la creación del objeto del sitio donde se usa.

En el proyecto `03-Patrones` creamos:

- `factorymethod`: Nuevo Package
  - `problema`: Nuevo Package
    - `Enemy`
      - Clase con un atributo `name` y un método `attack()`.
    - `Game`
      - Es la clase Main.
      - Instancia objetos de `Enemy` usando `new`.

Vamos a crear fábricas especializadas para crear nuestros objetos.

- `factorymethod`
  - `solucion`: Nuevo Package
    - `Enemy`
      - Es una clase abstracta que contiene un atributo protegido `name` y un método abstracto `attack()`.
    - `Goblin`
      - Clase concreta que implementa nuestra clase abstracta (extiende de `Enemy`).
    - `Dargon`
      - Clase concreta que implementa nuestra clase abstracta (extiende de `Enemy`).
    - `Troll`
      - Clase concreta que implementa nuestra clase abstracta (extiende de `Enemy`).
    - `EnemyFactory`
      - Clase abstracta que se encarga de crear instancias de enemigos.
      - Es donde aplicamos el patrón.
    - `GoblinFactory`
      - Clase concreta que implementa `EnemyFactory` y que se encarga de retornar instancias de enemigos `Goblin`.
    - `TrollFactory`
      - Clase concreta que implementa `EnemyFactory` y que se encarga de retornar instancias de enemigos `Troll`.
    - `DragonFactory`
      - Clase concreta que implementa `EnemyFactory` y que se encarga de retornar instancias de enemigos `Dragon`.
    - `Game`
      - Es la clase Main.
      - Usamos la fábrica `EnemyFactory` para crear instancias de distintos tipos de enemigos.

Este es el esquema UML del patrón Factory Method:

![alt UML - Factory Method](./images/17-UML_Factory_method.png)

### Patrón de diseño Observer

Este patrón ya lo vimos en las clases sobre la programación reactiva, pero aquí lo vamos a aislar, y vamos a crear nuestras propias clases observables.

Observer es un patŕon de diseño de comportamiento. Se utiliza cuando un objeto cambia su estado y otros objetos necesitan enterarse automáticamente de ese cambio para poder realizar sus tareas.

En el proyecto `03-Patrones` creamos:

- `observer`: Nuevo Package
  - `problema`: Nuevo Package
    - `Player`
      - En esta clase el jugador recibe una cantidad de daño y notifica a los componentes que tenemos en esa misma clase (sus métodos).

Problemas:

- Tenemos aquí es que hay un alto acoplamiento. La clase `Player` conoce y controla directamente a todos los componentes.
- Tenemos baja escalabilidad. Si queremos agregar más cosas, tenemos que seguir acoplando, lo que hace la clase más compleja, y hará que la clase haga demasiadas cosas.
- Problemas de mantenimiento y de testing. No podemos testear componentes de forma aislada.

Aplicando el patŕon Observer, queremos que la clase `Player` no sepa que existen componentes que lo observan, pero si que pueda reaccionar cuando cambia su estado, es decir, cuando reciba un daño, que pueda avisar a los componentes de eso.

- `observer`: Nuevo Package
  - `solucion`: Nuevo Package
    - `Observer`
      - Es una interface con un método `update(int health)`, que, como vemos, observa, le interesa cuando cambia el daño.
    - `Subject`
      - Es una interface con métodos para poder añadir, eliminar y notificar `Observer`.
    - `Player`
      - Es la clase concreta que implementa `Subject`.
      - Tiene el atributo a observar, que es `health` y una lista de `Observer` que van a estar observando.
      - Es la figura `Observable`, el flujo de datos, que vimos en las clases de programación reactiva.
    - `HealthBar`
      - Clase concreta de `Observer`.
    - `GameLogger`
      - Clase concreta de `Observer`.
    - `AchievementTracker`
      - Clase concreta de `Observer`.
    - `Game`
      - Es nuestra clase Main.

Este es el esquema UML del patrón Observer:

![alt UML - Observer](./images/18-UML_Observer.png)

### Patrón de diseño Command

`Command` es un patrón de diseño de comportamiento que nos permite convertir una acción en un objeto, separando quién la solicita de quién la ejecuta.

En el proyecto `03-Patrones` creamos:

- `command`: Nuevo Package
  - `problema`: Nuevo Package
    - `Player`
      - Clase con el atributo `name` y las acciones que puede realizar el jugador, que son `attack()`, `defend()`, `useItem()` y `run()`.
    - `GameProblemDemo`
      - Clase Main.
      - Vemos los problemas, que son:
        - Estamos mezclando el manejo de entradas con la lógica de la ejecución.
        - Si queremos añadir otra acción, tenemos que modificar la estructura condicional. Esto rompe con SOLID, en concreto con Open/Close.
      - Funciona, pero está todo acoplado.

Para resolver el problema, necesitamos desacoplar la variable `input` de la lógica (por ejemplo, `player.attack()`), y para esto usamos el patrón `Command`.

- `command`
  - `solucion`: Nuevo Package
    - `Player`
      - Es la misma clase que teníamos en el package `problema`.
    - `Command`
      - Interface con un método `execute()` para ejecutar un comando, y otro `undo()` para deshacer.
    - `AttackCommand`
      - Clase concreta que implementa `Command` para desacoplar la acción de atacar. Tiene un atributo `Player`, de manera que este `player` es el que ejecuta la acción de atacar.
    - `DefendCommand`
      - Clase concreta que implementa `Command` para desacoplar la acción de defenderse. Tiene un atributo `Player`, de manera que este `player` es el que ejecuta la acción de defenderse.
    - `UseItemCommand`
      - Clase concreta que implementa `Command` para desacoplar la acción de usar un item. Tiene un atributo `Player`, de manera que este `player` es el que ejecuta la acción de usar un item.
    - `RunCommand`
      - Clase concreta que implementa `Command` para desacoplar la acción de correr. Tiene un atributo `Player`, de manera que este `player` es el que ejecuta la acción de correr.
    - `InputHandler`
      - Clase que maneja la entradas (sería el controlador)
      - Tiene como argumento un `Map<String, Command>`, con la idea de asociar, por ejemplo, el input `A` al comando `AttackCommand`.
      - Tiene como segundo arugmento una pila `Stack<Command>` con el historial de los comandos, y que usaremos para poder deshacer un comando, es decir, llamar al método `undo()`.
      - Tiene como método `bind(String key, Command command)` para asociar la tecla que pulsemos con el comando.
      - Otro método es `handleInput(String input)` para manejar la entrada del usuario. Dada la entrada del usuario, busca en el mapa el comando. Si existe un comando, lo ejecuta y lo añade al historial (la pila).
      - Otro método es `undoLastCommand()`. Si tiene algo en la pila, saca el último y ejecuta el comando `undo()`.
    - `Game`
      - Clase Main.
      - Creamos una instancia de todos los comandos existentes.
      - Creamos una instancia de `InputHandler`.
        - Usando el método `bind()` asignamos teclas a comandos.

Este es el esquema UML del patrón Command:

![alt UML - Command](./images/19-UML_Command.png)

### Patrón de diseño Decorator

`Decorator` es un patrón de diseño estructural, que sirve para agregar o quitar funcionalidades adicionales de manera dinámica (en tiempo de ejecución) sin modificar la estructura original.

Este patrón respeta el principio de Open/Closed.

El enunciado del problema es el siguiente: Queremos modelar un sistema de armas. En este caso tenemos una espada que puede ir recibiendo mejoras.

Empezamos a modelar nuestro sistema:

- `decorator`: Nuevo Package
  - `problema`: Nuevo Package
    - `Sword`
      - Clase base inicial. Es la espada básica.
    - `FireSword`
      - Clase que extiende de `Sword`
    - `PoisonSword`
      - Clase que extiende de `Sword`
    - `FirePoisonSword`
      - Clase que extiende de `Sword`

En un sistema de armas, donde además de espadas tendré más armas, vamos a tener muchísima herencia y, sobre todo, código repetido. Tampoco es flexible. No se puede agregar ni quitar mejoras a una espada en tiempo de ejecución, porque la estructura ya viene definida.

Aquí es muy útil el patrón Decorator.

- `decorator`
  - `solucion`: Nuevo Package
    - `Weapon`
      - Es una interface que tiene el método `attack()` que van a implementar las distintas armas.
    - `Sword`
      - Clase que implementa `Weapon`. Es la espada básica.
    - `WeaponDecorator`
      - Clase decoradora abstracta que implementa `Weapon`.
      - Creamos un atributo protegido de tipo `Weapon` a la que llamamos `decoratedWeapon`.
      - Creamos el método `attack()`. Recordar que no estábamos obligados a implementar el método porque esta es una clase abstracta.
        - Utilizamos este método para llamar a `decoratedWeapon.attack()`.
    - `FireDecorator`
      - Clase decoradora concreta que extiende del decorador abstracto `WeaponDecorator`.
      - Creamos el constructor y el método `attack()`, que llama a `supper.attack()`.
    - `PoisonDecorator`
      - Clase decoradora concreta que extiende del decorador abstracto `WeaponDecorator`.
      - Creamos el constructor y el método `attack()`, que llama a `supper.attack()`.
    - `Game`
      - Es nuestra clase Main.
      - Vamos creando distintos tipos de espada usando la clase básica `Sword` y decoradores como `FireDecorator` que reciben como argumento una espada (la básica o una ya decorada). Es decir, vamos añadiendo/eliminando funcionalidades en tiempo de ejecución.

Todo esto lo que hace es que cumplamos el principio de Open/Closed, lo que hace más mantenible y reutilizable el código.

Este es el esquema UML del patrón Decorator:

![alt UML - Decorator](./images/20-UML_Decorator.png)

### Patrón de diseño Builder

`Builder` es un patrón de diseño creacional. Sirve para construir objetos complejos, paso a paso, sin necesidad de un constructor que tenga una estructura complicada. En lugar de este constructor usaremos un objeto auxiliar `builder` que nos permite ir configurando cada parte del objeto de manera encadenada.

El problema es el siguiente:

Queremos crear un personaje de un juego como muchas opciones de configuración, pero la construcción con un constructor tradicional se vuelve muy confusa.

Y, si quiero añadir un nuevo campo, hay que cambiar todas las instancias que existen.

Además, hay campos que podrían ser opcinales, pero no se pueden omitir al crear la instancia usando el constructor. Podríamos intentar usar null en algunos casos, pero no es flexible.

- `decorator`: Nuevo Package
  - `problema`: Nuevo Package
    - `GameCharacter`
      - Clase de jugador con muchos argumentos.
      - El constructor es confuso.
    - `Main`
      - Creamos una instancia de `GameCharacter`.
      - No sabemos que representa cada valor del constructor.

La solución a este problema es usar el patrón `Builder`.

- `decorator`
  - `solucion`: Nuevo Package
    - `Outer`
      - NO TIENE NADA QUE VER CON LA SOLUCIÓN.
      - Clase que internamente tiene una clase estática.
      - Creamos este ejemplo para ver como llamar a la clase estática interna.
      - No necesitamos una instancia de la clase externa Outer para crear una instancia de Inner.
      - Este tipo de estructura se usa para patrones como Builder, porque está ligada lógicamente al objeto que va a construir, pero no necesita una instancia activa.
    - `GameCharacter`
      - Clase de jugador con muchos argumentos.
      - Tiene una clase estática interna llamada `Builder`.
        - Se retorna siempre el objeto `Builder` con el atributo seteado.
        - Un método final `build()` devuelve un `GameCharacter`.
    - `Game`
      - Es el Main.
      - Creamos un objeto de tipo `GameCharacter`.
    - `Character`
      - Es como `GameCharacter`, pero usando Lombok.
      - No olvidar que Lombok provee un `Builder` usando la anotación `@Builder` a nivel de clase.
      - Se añade a `pom.xml` la dependencia de Lombok.

Este es el esquema UML del patrón Builder:

![alt UML - Builder](./images/21-Builder_UML.png)

## Manejo de Fechas - API java.time

### Introducción a la sección

Vamos a ver las fechas, que es un tipo de dato muy importante.

Vamos a aprovechar el manejo de fechas para aprender una dependencia nueva llamada `Jackson`, que sirve para serializar y deserializar objetos de tipo JSON.

También vamos a trabajar con Bases de Datos y fechas, realizar operaciones de suma y resta de fechas, como transformar fechas de inglés a español, vamos a trabajar con zonas horarias, vamos a realizar cálculos de tiempo en las diferentes zonas horarias.

### Temas puntuales de la sección

En esta sección abordamos de forma integral el manejo de fechas y horas en Java utilizando la **API moderna java.time**, introducida en Java 8, comparándola con las clases heredadas **Date** y **Calendar**. A través de ejemplos claros y progresivos, aprendemos a trabajar con el tiempo de forma precisa, segura y expresiva, tal como lo requieren las aplicaciones actuales.

Comenzamos comparando **java.time** con las clases legadas, analizando las limitaciones de **Date** y **Calendar**, y demostrando cómo la nueva API resuelve problemas históricos de diseño y formato.

Exploramos en detalle las clases clave como **LocalDate**, **LocalTime**, **LocalDateTime**, y **ZonedDateTime**, realizando operaciones como sumas, restas, diferencias, comparación, y verificación de días específicos. También nos detenemos en el **formateo y parsing** con **DateTimeFormatter**, esencial para la entrada y salida de datos en distintas regiones e idiomas.

En una clase dedicada, vemos cómo **integrar java.time con JSON** utilizando Jackson, garantizando que las fechas se serialicen y deserialicen correctamente. Luego, nos enfocamos en la **persistencia con JDBC**, almacenando y recuperando fechas desde la base de datos con precisión y buenas prácticas.

También abordamos el uso del objeto **Locale** para mostrar fechas en español y otras configuraciones regionales, lo cual es clave para desarrollar aplicaciones internacionales.

El módulo culmina con una clase especial sobre **zonas horarias**, aprendiendo a usar **ZoneId y ZonedDateTime**, y comprendiendo cómo manejar correctamente la hora en sistemas distribuidos o con usuarios en distintos países.

Finalmente, consolidamos los aprendizajes con una **tarea práctica: un programador de vuelos**, que combina múltiples elementos vistos en la sección —como fechas, horas, zonas horarias y formateo— en un ejercicio para cerrar la sección y poner en práctica algunos de los conocimientos adquiridos.

Esta sección no solo enseña a manipular fechas y horas con precisión, sino que también prepara al estudiante para enfrentar con confianza uno de los aspectos más delicados y frecuentes en el desarrollo profesional: **el tiempo y su correcta gestión en distintos contextos de negocio**.

### API java.time VS Date & Calendar

Antes de Java 8 se usaba `Calendar` y `Date`, pero se dejaron de usar porque tenían varios problemas:

- No son inmutables, y esto podía dar lugar a problemas de concurrencia.
- Eran difíciles de leer y mantener.
- Eran confusas porque Enero era el mes 0.

En cambio, la nueva clase `LocalDate`:

- Si realizamos operaciones de fecha, nos devuelve otro objeto, pero no modifica la fecha original.

En el proyecto `01-Playground` creamos:

- `sec13`: Nuevo Package.
  - `Lec01EjemploCalendarAndDate`
    - Vemos un ejemplo de uso de `Calendar` y `Date` y los problemas que tienen.
    - En concreto vemos el problema de la inmutabilidad, lo difícil que es crear una fecha usando Calendar.
  - `Lec02EjemploLocalDate`
    - Vemos un primer uso de la API java.time, usando `LocalDate`.
    - Vemos una primera operación de suma de días, para confirmar que se devuelve un nuevo objeto, sin modificar el objeto original, es decir, es inmutable.
  - `Lec03EjemploLocalDateTimeNow`
    - Vemos otro ejemplo de uso de `LocalDate`, `LocalTime` y `LocalDateTime`, usando en todos los casos el método `now()`.

### Formateo y parsing con java.time.format

A partir de aquí ya continuamos usando solo la API `java.time`.

En el proyecto `01-Playground` creamos:

- `sec13`
  - `Lec04EjemploFormateo`
    - Ejemplo de formateo de fechas.
    - Vemos como pasar de una fecha a un String y de un String a una fecha.
    - Vemos como disparar errores `DateTimeParseException`.
    - Vemos como tratar strings con fechas indicadas con texto, como `20 mayo 2026` o `miércoles 30 may 2026`, o `mié 30 may 2026`.
    - Vemos como extraer información concreta de la fecha, como día de la semana, día del año, era...

### Operaciones con fecha y hora

En el proyecto `01-Playground` creamos:

- `sec13`
  - `Lec05OperacionesConFechaYHora`
    - Vemos métodos para sumar y restar días a una fecha usando `plusDays()` y `minusDays()`.
    - Vemos un método para sumar horas a una hora: `plusHours()`.
    - Vemos un método para restar minutos a una hora: `plusHours()`.
    - Vemos como comparar fechas y horas, usando métodos `isBefore()`, `isAfter()`.
    - Vemos diferencias entre fechas usando la clase `Period` y el método `between()`.
      - Podemos obtener esa diferencia en meses y días usando `getMonths()` y `getDays()`.
    - Vemos diferencias entre horas usando la clase `Duration` y el método `between()`.
      - Podemos obtener esa diferencia en meses y días usando `toHours()` y `toMinutes()`.

### Gestión JSON con Jackson y java.time

Vamos a trabajar con la serialización y deserialización de fechas usando `Jackson`, que es una librería para manejar objetos de tipo JSON.

`Jackson` convierte automáticamente objetos Java a JSON y viceversa.

Pero las fechas son especiales y, si no se manejan bien, pueden perderse zonas horarias, llegar a un formato ilegible o causar errores de parsing.

Para que funcione bien `LocalDate`, `LocalTime`, `LocalDateTime` o cualquier clase asociada a `java.time`, la serialización y deserialización con `Jackson` necesita agregar las siguientes dependencias al proyecto (a `pom.xml`).

- Jackson Core: https://mvnrepository.com/artifact/com.fasterxml.jackson.core/jackson-core
- Jackson Datatype JSR310: https://mvnrepository.com/artifact/com.fasterxml.jackson.datatype/jackson-datatype-jsr310
  - Este es el soporte para Java 8 Time

En el proyecto `01-Playground` creamos:

- `sec13`
  - `Lec06EjemploJackson`
    - Ejemplo donde pasamos de un objeto `Person` a un String JSON usando Jackson.
      - Tenemos que registrar el módulo `mapper.registerModule(new JavaTimeModule())` para poder serializar/deserializar a fechas.
      - Usaremos el método `mapper.writeValueAsString(person)`.
    - Ejemplo donde pasamos de un String JSON a un objeto `Person`.
      - Tenemos que registrar el módulo `mapper.registerModule(new JavaTimeModule())` para poder serializar/deserializar a fechas.
      - Usaremos el método `mapper.readValue(json, Person.class)`.

### Persistencia de fechas con JDBC

El objetivo de esta clase es aprender a guardar y leer fechas desde una base de datos utilizando JDBC.

La API `java.time` no es directamente compatible con JDBC, que trabaja con clases más antiguas en el manejo de fechas, que son `java.sql.Date` y `java.sql.TimeStamp`.

Vamos a aprender a convertir, de forma explicita, fechas entre `java.time.LocalDate` y `java.sql.Date`.

Creamos en PostgreSQL, usando SQuirreL, la siguiente tabla:

```sql
CREATE TABLE person (
  id SERIAL PRIMARY KEY,
  name VARCHAR(256) NOT NULL,
  birth_date DATE NOT NULL
);
```

En el proyecto `01-Playground` creamos:

- `sec13`
  - `jdbc`: Nuevo Package.
    - `Person`
      - Nuestra clase entidad.
    - `PersonDAO`
      - Clase DAO para guardar `Person` en BD y recuperar `Person` de BD.
      - En esta clase es donde tenemos que transformar `LocalDate` a `sql.Date` (y al revés) de forma explícita, usando `Date.valueOf(person.getBirthDate())` o `resultSet.getDate("birth_date").toLocalDate()`,
    - `PersonService`
      - Clase servicio que llama a nuestro DAO para guardar `Person` en BD y recuperar `Peson` de BD.
      - Manejamos transacciones.
    - `ConnectionPool`
      - Nuestro pool de conexiones
  - `Main`
    - Damos de alta una persona y luego la buscamos.

En la carpeta `resources`creamos:

- `sec13`: Nueva Carpeta.
  - `application.properties`

### Fecha en español: Locale

Vamos a ver como obtener el día de la semana y el mes en español.

En el proyecto `01-Playground` creamos:

- `sec13`
  - `Lec07FechaConLocale`
    - Uso de la clase `Locale` para ontener una localización y del método `getDisplayName()` para indicar como queremos mostrar el texto de un mes o de un día de la semana dada una localización.

### LocalTime: Operaciones y formato

En esta clase seguimos profundizando con las horas y sus formados, pero usando `LocalTime`.

En el proyecto `01-Playground` creamos:

- `sec13`
  - `Lec08EjemploLocalTime`
    - Seguimos profundizando con el uso de horas y de formatos, pero usando `LocalTime`.
    - Vemos como sumar o restar tiempos usando `plus()`, `plusMinutes()`, `minusMinutes()`, etc.
    - Vemos como comparar horas usando métodos `isBefore()` y `isAfter()`.
    - Vemos como usar el formateo usando la clase `DateTimeFormatter`.
    - Vemos como obtener datos fijos de una hora, usando los enum `MAX`, `MIN`, `MIDNIGHT`.

### LocalDateTime: Operaciones y formato

En esta clase seguimos profundizando con las fechas y horas y sus formados, pero usando `LocalDateTime`.

En el proyecto `01-Playground` creamos:

- `sec13`
  - `Lec09EjemploLocalDateTime`
    - Seguimos profundizando con el uso de horas y de formatos, pero usando `LocalDateTime`.
    - Vemos como usar el formateo usando la clase `DateTimeFormatter`.
    - Vemos como transformar un string a un `LocalDateTime` usando el método `parse()`.
    - Vemos como concatenar métodos para sumar o restar tiempos.
    - Vemos como usar formateos ya configurados en la API, como `DateTimeFormatter.ISO_LOCAL_DATE_TIME`.

### Zonas Horarias: ZoneId & ZonedDateTime

En esta clase vamos ver zonas horarias.

Hay dos clases que son fundamentales en la gestión de fechas y horas con zonas horarias, que son `ZoneId` y `ZonedDateTime`, pertenecientes a la API `java.time`.

- `ZoneId` representa una zona horaria geográfica, como América Latina, Argentina, Buenos Aires, Europa, Madrid...
- `ZonedDateTime` representa una fecha y hora completas con una zona horaria específica.

En el proyecto `01-Playground` creamos:

- `sec13`
  - `Lec10ZonasHorarias`
    - Vemos el uso de las clases `ZoneId` y `ZonedDateTime` para gestionar zonas horarias y obtener el horario.
    - Vemos el uso de `withZoneSameInstant()` para, dada una hora en una zona horaria, saber la hora que es en otra zona horaria.

### Tarea: Programador de vuelos

Este es un ejercicio llamado `Programador de vuelos`.

En el proyecto `01-Playground` creamos:

- `sec13`
  - `Lec11ProgramadorDeVuelos`
    - Es una clase donde se realizan distintos ejercicios.

## Introducción a Spring Boot

### Introducción a la sección

Esta es una introducción a Spring Boot, es decir, de lo que viene en el siguiente curso.

Comenzaremos preguntándonos por qué tenemos que usar `Spring Boot`, y veremos las ventajas que nos aporta, en concreto la cantidad de configuraciones que ya vienen predefinidas.

Vamos a crear un proyecto `Curriculum Vitae`, que será una página web, vamos a conectar Java con esa página web y vamos a llevar el proyecto a producción.

### Temas puntuales de la sección

En esta sección nos sumergimos de lleno en el fascinante mundo de **Spring MVC**, el corazón del framework Spring para construir una aplicación web. A lo largo de esta unidad, no solo comprenderemos los fundamentos de Spring Boot y su ecosistema, sino que también desarrollaremos una aplicación desde cero, preparándola incluso para su despliegue en producción con Docker.

Comenzaremos con una **introducción detallada a la sección**, sentando las bases y delineando los **temas clave** que abordaremos. Nos preguntaremos **"¿Por qué usar algo como Spring Boot?"**, entendiendo sus ventajas y el valor que aporta al desarrollo moderno, para luego pasar directamente a la acción: **crearemos nuestro primer proyecto Spring Boot**.

Avanzaremos paso a paso, desde definir **nuestra primera ruta** hasta construir la arquitectura fundamental de una aplicación web, conectando el **Modelo, Servicio y la capa HTML**. Dedicaremos una clase exclusiva a profundizar en la capa de **Servicio**, clave para la lógica de negocio.

Un pilar central de esta sección será **Thymeleaf**, nuestro motor de plantillas. Aprenderemos a pasar datos **del Controller al HTML**, a mostrar datos personales, y a manejar estructuras complejas como la de **bucles (for)**. La teoría se consolidará con una **tarea práctica** donde finalizaremos la construcción de un formulario completo.

Exploraremos la **comunicación entre rutas** con un **LandingController** y daremos forma a la página principal (**index.html**), culminando con la **finalización de nuestro proyecto**. Pero no nos quedamos ahí: daremos un paso crucial hacia la **etapa de producción**, aprendiendo a crear un **Dockerfile** para empaquetar nuestra aplicación.

Finalmente, veremos cómo **desplegar nuestra aplicación en Render**, una plataforma en la nube, para que el mundo pueda acceder a ella. Como recurso adicional, tendrán acceso al **código fuente** completo del proyecto desarrollado.

Esta sección es tu puerta de entrada al desarrollo web con Spring Boot, brindándote las herramientas y el conocimiento práctico para construir y desplegar tus propias aplicaciones, un **elemento clave en cualquier currículum** de desarrollador Java.

### ¿Por qué usar algo como Spring boot?

Ver documento: [Spring Boot](./Descargas/12-Spring_boot.pdf)

### Spring boot: Creando el proyecto

Para generar proyectos de Spring Boot: https://start.spring.io/

![alt Spring Boot Project](./images/22-SpringBootProject.png)

- La carpeta del proyecto se llamará `04-Tu-CV-Spring-Boot`.
- Abrimos el proyecto en IntelliJ.
- Pulsamos click derecho del ratón sobre el proyecto, seleccionamos Maven y luego Sync Project.

### Spring boot: La primera ruta

En el proyecto `04-Tu-CV-Spring-Boot`, paquete `src/main/java` creamos:

- `tuCV`: Nuevo Package.
  - `controller`: Nuevo Package.
    - `LandingController`
      - Esta clase se va a encargar de recibir las solicitudes web, procesarlas y devolver una vista HTML.
      - Creamos nuestra primera ruta GET `/cv-form` con nombre de método `showFormCV()` que devuelve la vista `cv-form.html`.
  - `model`: Nuevo Package.
  - `service`: Nuevo Package.

En el proyecto `04-Tu-CV-Spring-Boot`, paquete `src/main/resources` creamos:

- `templates`
  - `cv-form.html`
    - Vista HTML llamada por el método GET `showFormCV()` del controlador

En el archivo `pom.xml` añadimos la dependencia `Thymeleaf`: https://mvnrepository.com/artifact/org.springframework.boot/spring-boot-starter-thymeleaf

Nos permite manejar vistas HTML.

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-thymeleaf</artifactId>
</dependency>
```

Con todo esto, ya podemos ejecutar nuestra aplicación.

Para probar, abrimos un navegador y viajamos a la ruta: http://localhost:8080/cv-form.

Deberemos ver el contenido que tenga `cv-form.html`.

### Spring boot: Model - Service - HTML

En el proyecto `04-Tu-CV-Spring-Boot`, paquete `src/main/java` creamos:

- `tuCV`
  - `model`
    - `PersonalDetails`
    - `Education`
    - `Experience`
    - `Skill`
    - `CvData`
      - Sus atributos son `PersonalDetails` y listas de `Education`, `Experience` y `Skill`.
  - `service`
    - `CvInitializationService`
      - Interface con un método `CvData initializeCvData();`
    - `CvInitializationServiceImpl`
      - Implementación de la interface.
      - Inicializa todos los datos que tiene nuestro CV.
        - Vemos un uso de `singletonList`, que crea una lista inmutable con un solo elemento.
        - También vemos el uso de `List.of()` que también genera una lista inmutable.
        - También vemos el uso de `Arrays.asList()`. No es inmutable en el sentido de que se pueden modificar los elementos, es decir, usar `set()`, pero no usar `add()`. Es decir, solo el tamaño es inmutable.

### Thymeleaf: Del controller al HTML

Un par de GitHub de Thymeleaf:

- https://github.com/JoseManuelMunozManzano/thymeleaf-course
- https://github.com/JoseManuelMunozManzano/spring-boot-data-jpa/tree/16-tercera-forma-implementar-api-rest

En el proyecto `04-Tu-CV-Spring-Boot`, paquete `src/main/java` modfificamos:

- `tuCV`
  - `controller`
    - `LandingController`
      - Vamos a pasar los datos de nuestro servicio, es decir, del backend, a nuestra vista, es decir, a nuestro frontend.
      - Usaremos, dentro del método `showFormCV(Model model)` el parámetro de tipo `Model`, que asigna valores a atributos, usando el método `addAttribute(attributeName, "value")`.

En el proyecto `04-Tu-CV-Spring-Boot`, paquete `src/main/resources` modificamos:

- `templates`
  - `cv-form.html`
    - Damos estructura a nuestro formulario, usando las variables indicadas como atributos en `Model`.

### Thymeleaf

En el proyecto `04-Tu-CV-Spring-Boot`, paquete `src/main/resources` creamos:

- `static`
  - `css`: Nuevo directorio
    - `form-style.css`
    - `style.css`
  - `img`: Nuevo directorio
    - `fotocv.jpeg`
- `templates`
  - `index.html`

### Etapa de producción: Dockerfile

Yo voy a desplegar este proyecto en Docker, en mi Raspberry Pi.

`Dockerfile` es como una receta de cocina. Tenemos que especificar todos los pasos para desplegar nuestra aplicación en un servidor. Tenemos que indicar los ingredientes que vamos a usar, como una base JDK, las dependencias, etc. Y los pasos a seguir, que son copiar el código, compilar con Maven, crear el Jar...

En el proyecto `04-Tu-CV-Spring-Boot`, en la raiz, creamos:

- `Dockerfile`
  - Se explica cada uno de los comandos.
- `.dockerignore`
  - Archivos a ignorar.
- `docker-compose.yml`
  - Pasos para crear el contenedor.

- Copio el proyecto a mi Raspberry Pi. En concreto

```bash
rsync -av --progress \
  --exclude 'target/' \
  --exclude '.git/' \
  --exclude '.idea/' \
  --exclude '.vscode/' \
  /home/jmunoz/Programacion/04-Tu-CV-Spring-Boot/ \
  pi@IP_DE_LA_RASPBERRY:/home/pi/docker/projects/MiCV/
```

- Accedemos en la Raspberry Pi al proyecto y construimos el contenedor y lo arrancamos con el siguiente comando

```bash
docker compose up -d --build
```

- Ejecutar desde un navegador: http://IP_DE_LA_RASPBERRY:8085