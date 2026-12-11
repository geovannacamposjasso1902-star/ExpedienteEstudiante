FLUJO DEL PROGAMA:
Crear objetos de tipo Estudiante.
Guardarlos en un arreglo.
Recorrer el arreglo.
Mostrar los datos de cada estudiante.
Validar la información.
Mostrar si el registro es válido o inválido 

DESCRIPCION DE PASOS QUE SIGUE EL PROGRAMA:
Este programa permite registrar estudiantes utilizando una clase denominada Estudiante. Se emplean tipos de datos primitivos y objetos para almacenar información académica.
Datos registrados: Matrícula, nombre, promedio, estado activo, grupo.
El sistema verifica que el nombre no este vacío y el promedio se encuentre entre 0 y 10.

COMO EJECUTAR:
Abrir el proyecto en IntelliJ IDEA.
Ejecutar la clase Main.
Observar los resultados en la consola 

RESULTADO ESPERADO:
El programa mostrará la información de los estudiantes y si cada registro cumple con las validaciones establecidas.

TABLA COMPARATIVA DE MEMORIA/ RANGO ENTRE LOS TIPOS ELEGIDOS
|Tipo | Tamaño en memoria | Rango / Valores posibles | Dato |
| :--- | :--- | :--- | :--- |
| int | 4 bytes | -2,147,483,648 a 2,147,483,647 | Matrícula |
| double | 8 bytes | Aprox. ±1.7 × 10^308 | Promedio | 
| boolean | 1 bit lógico (dependiente de JVM) | true o false | Estado activo |
| char | 2 bytes | 0 a 65,535 | Grupo | 

CASOS DE PRUEBA QUE EVIDENCIEN ENTRADAS VALIDAS E INVALIDAS.
| Entrada | Resultado |
| :--- | :--- |
| Arturo (promedio 8.5, activo true, grupo A) | Válido | 
| Campos (promedio 13.0, activo true, grupo B) | Inválido |
| Geovanna (promedio 8.7, activo false, grupo C) | Válido | 


