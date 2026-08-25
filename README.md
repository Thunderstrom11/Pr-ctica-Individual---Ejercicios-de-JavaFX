# Sesión 3 — Estructuras de datos con JavaFX

Aplicaciones hechas en **IntelliJ IDEA** con **JavaFX** y **Maven**. Cada ejercicio es un proyecto aparte.

---

## Requisitos de la interfaz (JavaFX)

- `Label`
- `TextField`
- `Button`
- Eventos
- Validaciones


---

## Estructuras de datos permitidas

- Arreglos
- `ArrayList`
- Pilas (`Stack`)
- Colas (`Queue`)

---

## Buenas prácticas

- Crear métodos para las operaciones.
- Utilizar nombres descriptivos.
- Validar los datos de entrada.
- Controlar excepciones (`try-catch`).
- Evitar código repetido.
- Separar la lógica de la interfaz del controlador.

---

## Cómo abrir un ejercicio

1. Extrae el `.zip` del ejercicio.
2. En IntelliJ: **File → Open** y elige la carpeta del proyecto.
3. Espera a que Maven cargue las dependencias.
4. Ejecuta `Launcher` o `HelloApplication`.

---

## Ejercicios

### Ejercicio 1 - Analizador de números

Ingresar 10 números y almacenarlos en un arreglo.

- Mayor
- Menor
- Promedio
- Suma
- Pares
- Impares

**Estructura:** arreglos.

---

### Ejercicio 2 — Búsqueda en arreglo

Crear un arreglo de números y permitir al usuario buscar un número.

- Indicar si existe.
- Mostrar su posición.
- Contar cuántas veces aparece.

**Estructura:** arreglos.

---

### Ejercicio 3 — Ordenamiento de números

Ingresar números y ordenarlos de menor a mayor.

- Utilizar un algoritmo de ordenamiento.
- Mostrar los números originales.
- Mostrar los números ordenados.

**Estructura:** arreglos / algoritmos.

---

### Ejercicio 4 — Estadísticas de notas

Registrar las notas de un grupo de estudiantes.

- Promedio general.
- Nota mayor.
- Nota menor.
- Cantidad de aprobados.
- Cantidad de reprobados.

**Estructura:** arreglos.

---

### Ejercicio 5 — Lista de estudiantes

Utilizar un `ArrayList` para administrar estudiantes.

- Agregar estudiante.
- Buscar estudiante.
- Eliminar estudiante.
- Mostrar cantidad.

**Estructura:** `ArrayList` (sin límite de tamaño).

---

### Ejercicio 6 — Agenda de contactos

Crear una agenda utilizando una lista.

- Nombre.
- Teléfono.
- Correo.
- Buscar contacto.
- Eliminar contacto.

**Estructura:** `ArrayList`.

---

### Ejercicio 7 — Inventario

Crear un inventario utilizando una lista de productos.

- Agregar producto.
- Buscar producto.
- Modificar cantidad.
- Eliminar producto.
- Calcular valor total.

**Estructura:** `ArrayList`.

---

### Ejercicio 8 — Historial de operaciones

Crear una calculadora que almacene el historial de operaciones.

- Suma.
- Resta.
- Multiplicación.
- División.
- Mostrar historial.

**Estructura:** `ArrayList`.  
Un solo campo de texto (ejemplo: `8+2`) y un botón **Calcular**. Sin paréntesis. Una operación a la vez.

---

### Ejercicio 9 — Pila de números

Implementar una pila de números.

- Push.
- Pop.
- Peek.
- Mostrar pila.
- Verificar si está vacía.

**Estructura:** pila.

---

### Ejercicio 10 — Sistema Deshacer

Crear un sistema que permita deshacer operaciones realizadas.

- Guardar operaciones en una pila.
- Deshacer última operación.
- Mostrar operación actual.

**Estructura:** pila.

---

### Ejercicio 11 — Verificador de paréntesis

Determinar si una expresión matemática tiene correctamente balanceados sus paréntesis.

**Ejemplo:** `((10+5)*2)`

**Estructura:** pila.

---

### Ejercicio 12 — Invertir texto

Utilizar una pila para invertir una palabra o frase.

**Ejemplo:** `JAVA` → `AVAJ`

**Estructura:** pila.

---

### Ejercicio 13 — Cola de clientes

Simular la atención de clientes.

- Agregar cliente.
- Atender cliente.
- Mostrar siguiente.
- Mostrar cantidad.

**Estructura:** cola.

---

### Ejercicio 14 — Cola de banco

Crear un sistema de turnos para un banco.

- Generar turno.
- Llamar turno.
- Mostrar siguiente.
- Clientes pendientes.

**Estructura:** cola.

---

### Ejercicio 15 — Cola de impresión

Simular una impresora que procesa documentos en orden de llegada.

- Agregar documento.
- Imprimir documento.
- Mostrar siguiente.
- Documentos pendientes.

**Estructura:** cola.

---

### Ejercicio 16 — Sistema de ventas

Crear un sistema de ventas utilizando listas.

- Registrar productos.
- Registrar cantidades.
- Calcular subtotal.
- Aplicar descuento.
- Calcular IVA.
- Calcular total.

**Estructura:** listas / `ArrayList`.

---

### Ejercicio 17 — Sistema de biblioteca

Administrar libros utilizando una lista.

- Registrar libro.
- Buscar libro.
- Prestar libro.
- Devolver libro.
- Contar libros disponibles.

**Estructura:** `ArrayList`.

---

### Ejercicio 18 — Sistema de turnos

Crear un sistema que combine una cola con una lista para administrar clientes.

- Registrar cliente.
- Asignar turno.
- Atender cliente.
- Guardar historial.
- Mostrar clientes pendientes.

**Estructuras:** cola + lista.

---

### Ejercicio 19 — Editor con Deshacer y Rehacer

Crear un pequeño editor de texto utilizando pilas.

- Guardar cambios.
- Deshacer.
- Rehacer.
- Mostrar estado actual.

**Estructura:** pilas.

---

### Ejercicio 20 — Proyecto final · Sistema de gestión

Desarrollar una aplicación completa utilizando JavaFX y estructuras de datos.

- Interfaz gráfica.
- Arreglos.
- `ArrayList`.
- Pila.
- Cola.
- Validaciones.
- Métodos.
- Excepciones.

**Aplicación:** agenda de actividades.

- Selector de fecha y hora para cada actividad.
- Resumen del día ordenado por hora.
- `CheckBox` para marcar como completada.
- Al completar, la actividad pasa al historial con la fecha en la que se marcó.
