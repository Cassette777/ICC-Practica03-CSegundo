# ICC-Practica03-CSegundo
Repositorio sobre la tercera práctica del semestre I de Ciencias de la Computación

# Práctica 03 
#### Datos del alumno

Alumno: Cassandra Guadalupe Segundo Faustino
Número de cuenta: **324140561**
Correo: cassandra.fausg@ciencias.unam.mx

*Grupo: 7033*
*Materia: Introducción a Ciencias de la Computación* 

 Institución: Universidad Nacional Autónoma de México
   Profesor  : Salvador López Mendoza
   Ayud. T.a : Yanahí Demetrio Torres
   Ayud. Lab: Rosa Victoria Villa Padilla

   Fecha límite de entrega: 7/12/2026
   Fecha de inicio de práctica: 26/11/2026
   
#### Información sobre la práctica
###### Objetivos de la práctica:

- Que el alumno ejercite el trabajo con arreglos de objetos mediante la creación y manipulación de los mismos en el desarrollo de un problema cuya solución requiere un arreglo de objetos.
	- Arreglos
	- Switch
### Programas elaborados

###### Mensaje.java:
Una clase donde se llevan a cabo los métodos para el manejo de mensajes de la clase Contestadora

-> Ubicado en: /CSegundo/practica03/src/icc/

###### Contestadora.java:
Una clase donde establecemos la estructura de uso de una contestadora para su interacción con el usuario, en esta usamos arreglos para el manejo de datos:

-> Ubicado en: /CSegundo/practica03/src/icc/

#### Forma de compilación y ejecución

```Java
// Para compilar Mensaje.java [métodos]
javac Mensaje.java
// Para compilar Contestadora.java 
javac Contestadora.java

// Para ejecutar nuestro main
java Contestadora 
```

#### Ejemplo de ejecución
###### Excepciones:
El usuario puede seleccionar cualquier opción del 1 al 4. Puede agregar mensajes, visualizar el último mensaje recibido o el listado completo así como salir. En caso de una opción inválida el programa devolverá: *opcion no inválida.*

``` Java
//Comando de ejecución en terminal
java Contestadora

//Muestra en pantalla:
Contestadora Nokia
1. Agregar mensaje
2. Abrir último mensaje
3. Abrir mensajes
4. Salir
Seleccione la opcion --> 1 //El 1 es selección del usuario
Introduce Mensaje --> Hola, solo para avisarte que estoy en casa. //Mensaje del usuario

//Respuesta
Contestadora Nokia
1. Agregar mensaje
2. Abrir último mensaje
3. Abrir mensajes
4. Salir
Seleccione la opcion --> 2 //Nueva selección
Hola, solo para avisarte que estoy en casa. //Respuesta

Contestadora Nokia
1. Agregar mensaje
2. Abrir último mensaje
3. Abrir mensajes
4. Salir
Seleccione la opcion --> 3 //Nueva selección
No hay mensajes //Respuesta ante revisión de mensaje previo

Contestadora Nokia
1. Agregar mensaje
2. Abrir último mensaje
3. Abrir mensajes
4. Salir
Seleccione la opcion --> 4 //Selección
//Fin del programa
```


###### Notas:
- El código se documentó en Javadoc según lo visto en clase y en referencia al marco del libro de _Introducción al desarrollo de programas con Java by Amparo García & [comandos](https://ranger.uta.edu/~tiernan/CSE1325/spring14/Javadoc%20Tutorial.htm)._
    
- Los _archivos.java_ se encuentran contenidos en la secuencia de carpetas: /CSegundo/practica03/src/icc/
    
- El código fue probado en Java 24.
