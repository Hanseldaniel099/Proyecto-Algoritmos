# Proyecto-Algoritmos
Proyecto de grado primer trimestre, Hansel Bernal - Maria Ortega - Edison Bautista




SISTEMA DE GESTIÓN DE BIBLIOTECA
Documento de análisis, requerimientos y diseño
Asignatura: Algoritmos
Lenguajes: PSeInt y Java
Equipo: Hansel Bernal, Edison Bautista y María Ortega
Fecha de entrega: 12 de diciembre de 2026


1. Introducción y descripción del proyecto
El proyecto consiste en desarrollar un Sistema de Gestión de Biblioteca que permita administrar los datos básicos de los libros mediante una aplicación de consola. El sistema contará con opciones para registrar, consultar, modificar, eliminar y listar libros, además de una opción para salir.
Se implementarán dos versiones: una en PSeInt y otra en Java. Ambas deberán ofrecer las mismas funcionalidades y seguir las mismas reglas. Se utilizarán arreglos paralelos con capacidad máxima de 100 libros. La información permanecerá en memoria mientras el programa esté en ejecución; no se utilizarán bases de datos ni archivos externos.
2. Objetivos
2.1 Objetivo general
Desarrollar un sistema de gestión de biblioteca en PSeInt y Java que permita administrar libros mediante operaciones CRUD, aplicando arreglos, ciclos, condicionales y estructuras de selección.
2.2 Objetivos específicos
Implementar un menú de consola para acceder a las operaciones del sistema.
Almacenar los datos de hasta 100 libros mediante seis arreglos paralelos.
Desarrollar las operaciones de registro, consulta, modificación y eliminación.
Aplicar estructuras FOR, WHILE, SEGÚN/SWITCH-CASE y condicionales.
Validar los códigos duplicados y la existencia de los libros antes de operar.
Comprobar que las versiones de PSeInt y Java produzcan resultados equivalentes mediante pruebas.
3. Requerimientos
3.1 Requerimientos funcionales
Código
Requerimiento
RF01
El sistema debe mostrar un menú con seis opciones: registrar, consultar, modificar, eliminar, listar y salir.
RF02
Debe permitir registrar libros con código, título, autor, editorial, año y categoría.
RF03
Debe comprobar que el código ingresado no esté registrado previamente.
RF04
Debe impedir nuevos registros cuando se alcance la capacidad de 100 libros.
RF05
Debe buscar libros por medio de su código y mostrar todos sus datos cuando exista.
RF06
Debe permitir modificar título, autor, editorial, año y categoría de un libro existente. El código no se modifica.
RF07
Debe permitir eliminar un libro existente después de solicitar confirmación.
RF08
Al eliminar, debe desplazar una posición hacia atrás los datos de los seis arreglos.
RF09
Debe listar todos los libros registrados y mostrar el total.
RF10
Debe finalizar el programa cuando el usuario seleccione la opción Salir.

3.2 Requerimientos no funcionales
RNF01. La interfaz será únicamente de consola.
RNF02. El sistema se desarrollará en PSeInt y Java, sin frameworks.
RNF03. No utilizará bases de datos ni archivos externos.
RNF04. La capacidad máxima será de 100 libros.
RNF05. El código debe estar organizado y comentado para facilitar su comprensión.
RNF06. Los nombres de los arreglos y la lógica funcional serán consistentes en ambos lenguajes.
RNF07. Los datos se conservarán solo durante la ejecución del programa.
4. Reglas de negocio
RN01. Cada libro tendrá seis datos: código, título, autor, editorial, año y categoría.
RN02. El código será un entero positivo y no podrá repetirse.
RN03. El año de publicación será un entero positivo.
RN04. El sistema permitirá almacenar como máximo 100 libros.
RN05. Solo se podrán consultar, modificar o eliminar libros que estén registrados.
RN06. El código identifica al libro y no podrá modificarse.
RN07. La eliminación requerirá confirmación del usuario.
RN08. Al eliminar, todos los arreglos deberán desplazarse de forma sincronizada.
RN09. El contador aumentará únicamente después de un registro exitoso y disminuirá después de una eliminación confirmada.
RN10. Al cerrar el programa, los datos almacenados en memoria se perderán.
5. Diseño de datos y variables
Se utilizarán seis arreglos paralelos de capacidad 100:
Arreglo
Tipo
Contenido
codigos
Entero / int
Código identificador
titulos
Cadena / String
Título del libro
autores
Cadena / String
Autor
editoriales
Cadena / String
Editorial
anios
Entero / int
Año de publicación
categorias
Cadena / String
Categoría

Variables principales: cantidadLibros (contador), opcion (opción del menú), posicion (posición encontrada), codigoBuscar (código buscado), i (índice de recorrido) y confirmacion (respuesta para eliminar).
Índices: PSeInt utiliza posiciones de 1 a 100; Java utiliza posiciones de 0 a 99. En PSeInt se recorre de 1 a cantidadLibros; en Java, de 0 a cantidadLibros - 1.
6. Diagramas de flujo
Los siguientes diagramas representan el flujo de cada módulo. Se presentan en formato de bloques conectados para que puedan recrearse posteriormente en draw.io con la simbología formal: óvalo (inicio/fin), paralelogramo (entrada/salida), rectángulo (proceso) y rombo (decisión).
6.1 Diagrama general del sistema
INICIO

↓
Inicializar los seis arreglos y cantidadLibros = 0

↓
Mostrar menú y leer opcion

↓
Evaluar opcion con SEGÚN / SWITCH-CASE

↓
Ejecutar el módulo seleccionado: registrar, consultar, modificar, eliminar o listar

↓
Si opcion = 6, mostrar despedida y finalizar; de lo contrario, volver al menú

↓
FIN

↓
Opciones 1 a 5
Ejecutar operación y regresar al menú
Opción 6
Terminar el ciclo principal

6.2 Diagrama de registro de libro
INICIO

↓
¿cantidadLibros es menor que 100?

↓
Solicitar código y buscar si ya existe

↓
¿El código está duplicado?

↓
Solicitar título, autor, editorial, año y categoría

↓
Guardar los seis datos en la siguiente posición libre

↓
Incrementar cantidadLibros y mostrar confirmación

↓
FIN

↓
No hay espacio / código duplicado
Informar y cancelar el registro
Hay espacio / código disponible
Continuar con la captura y guardar

6.3 Diagrama de consulta de libro
INICIO

↓
Solicitar codigoBuscar

↓
Asignar posicion = -1

↓
Recorrer los códigos desde el primer registro hasta cantidadLibros

↓
Comparar cada código con codigoBuscar

↓
¿Se encontró el código?

↓
Mostrar los seis datos o informar que el libro no existe

↓
FIN

↓
Sí
Guardar posición y mostrar información
No
Continuar búsqueda; si termina, informar inexistencia

6.4 Diagrama de modificación de libro
INICIO

↓
Solicitar codigoBuscar

↓
Buscar el libro y obtener posicion

↓
¿El libro existe?

↓
Mostrar los datos actuales

↓
Solicitar nuevos título, autor, editorial, año y categoría

↓
Validar y actualizar los cinco arreglos modificables

↓
Mostrar confirmación

↓
FIN

↓
No
Informar que el libro no existe y terminar
Sí
Actualizar los datos; conservar el código

6.5 Diagrama de eliminación de libro
INICIO

↓
Solicitar codigoBuscar y buscar el registro

↓
¿El libro existe?

↓
Mostrar información y solicitar confirmación

↓
¿El usuario confirma?

↓
Desplazar hacia atrás los datos de los seis arreglos

↓
Disminuir cantidadLibros y mostrar confirmación

↓
FIN

↓
No existe / no confirma
Informar o cancelar sin modificar datos
Confirma
Desplazar registros y actualizar contador

6.6 Diagrama de listado general
INICIO

↓
¿cantidadLibros es mayor que cero?

↓
Inicializar recorrido de los registros

↓
Mostrar código, título, autor, editorial, año y categoría de cada libro

↓
Mostrar total de libros registrados

↓
FIN

↓
No
Mostrar que no hay libros registrados
Sí
Recorrer y mostrar todos los registros

6.7 Diagrama de salida
INICIO

↓
El usuario selecciona la opción 6

↓
Mostrar mensaje de despedida

↓
Finalizar el ciclo principal

↓
FIN

↓
7. Integración del documento final
El Integrante 1 será responsable de reunir los aportes de los tres integrantes y consolidarlos en un único documento. La integración debe realizarse cuando los programas y diagramas estén terminados, verificando que la documentación describa el funcionamiento real.
Recopilar la introducción, objetivos, requerimientos y reglas de negocio.
Incorporar los siete diagramas definitivos y comprobar que coincidan con los algoritmos.
Agregar la descripción de los arreglos, variables y estructuras utilizadas.
Incluir capturas o evidencias de ejecución de PSeInt y Java.
Incorporar los casos de prueba y las pruebas de escritorio realizadas.
Verificar que los resultados documentados coincidan con los programas.
Revisar ortografía, numeración, títulos, portada y formato uniforme.
Guardar una versión final en PDF y conservar el archivo editable.
8. Organización de la presentación PowerPoint
Diapositiva
Contenido
1. Portada
Nombre del proyecto, asignatura e integrantes.
2. Introducción
Qué es el sistema y qué necesidad atiende.
3. Objetivos
Objetivo general y objetivos específicos.
4. Requerimientos
Funciones principales y condiciones del sistema.
5. Arquitectura
Menú, módulos y almacenamiento en arreglos paralelos.
6. Arreglos y variables
Los seis arreglos, contador y diferencia de índices.
7. Diagramas de flujo
Diagrama general y explicación breve de los módulos.
8. PSeInt
Estructura del algoritmo y demostración de operaciones.
9. Java
Clase principal, métodos, WHILE y SWITCH-CASE.
10. Pruebas
Casos probados y resultados obtenidos en ambos lenguajes.
11. Conclusiones
Qué se logró y qué conceptos de algoritmos se aplicaron.
12. Demostración y cierre
Ejecutar operaciones principales y responder preguntas.

Recomendación para la exposición: usar poco texto, letra legible y capturas reales de los programas. Los tres integrantes deben conocer el funcionamiento completo y participar en la explicación y demostración.
9. Distribución de responsabilidades
Integrante 1 – Análisis y documentación: Introducción, objetivos, requerimientos, reglas de negocio, diagramas, integración del documento, pruebas documentales y organización de la presentación.
Integrante 2 – PSeInt: Programa principal, arreglos, menú, registro, consulta, modificación, eliminación, listado y pruebas en PSeInt.
Integrante 3 – Java: Clase principal, arreglos, menú WHILE/SWITCH, métodos CRUD, listado, compilación, ejecutable JAR y pruebas en Java.
Trabajo conjunto: revisar que ambas versiones tengan las mismas funcionalidades, ejecutar pruebas equivalentes y preparar la sustentación.
10. Criterios de aceptación
Se pueden registrar hasta 100 libros y no se aceptan códigos duplicados.
La consulta encuentra libros por código y reporta los inexistentes.
La modificación actualiza los datos permitidos sin cambiar el código.
La eliminación solicita confirmación y desplaza correctamente los seis arreglos.
El listado muestra todos los registros y el total.
El menú se repite hasta seleccionar Salir.
PSeInt y Java producen resultados equivalentes para las mismas entradas.
Se entrega el código fuente de ambos lenguajes, el ejecutable Java, los diagramas, las pruebas, el documento y la presentación.
