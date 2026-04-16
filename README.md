# Examen Parcial — Lista Doblemente Enlazada Circular

## Información del Estudiante

| Campo | Detalle |
|---|---|
| **Nombre** | Henry Alonzo |
| **Carné** | 202503003 |
| **Asignatura** | Estructuras de Datos |
| **Catedrático** | Ing. Brandon Chitay |
| **Universidad** | Da Vinci de Guatemala — Facultad de Ingeniería, Industria y Tecnología |
| **Evaluación** | Segunda Evaluación Parcial |

---

## Descripción del Proyecto

Este proyecto es una implementación de una **Lista Doblemente Enlazada Circular** en Java.

Básicamente es una cadena de nodos donde cada uno conoce tanto al que tiene adelante como al que tiene atrás. Lo que la hace especial es que no tiene un punto de inicio o fin real: el último nodo apunta de vuelta al primero, formando un ciclo cerrado. Esto permite recorrerla en cualquier dirección sin llegar a un punto muerto.

El programa permite al usuario interactuar con la lista a través de un menú con las siguientes operaciones:

- Insertar un elemento al inicio de la lista
- Insertar un elemento al final de la lista
- Eliminar el elemento del inicio
- Eliminar el elemento del final
- Buscar si un elemento existe en la lista
- Imprimir el estado actual de la lista

---

## Video Explicativo

> 🎥 **Enlace al video:** *[Haz Clic Aquí Para Ver el Video!](https://universidaddavincid-my.sharepoint.com/:v:/g/personal/202503003_estudiante_udv_edu_gt/IQDxoK5h48F7SLhUFn9KUn-GAVo3x76GTm04UySdo1vyimU?e=FX12Ma&nav=eyJyZWZlcnJhbEluZm8iOnsicmVmZXJyYWxBcHAiOiJTdHJlYW1XZWJBcHAiLCJyZWZlcnJhbFZpZXciOiJTaGFyZURpYWxvZy1MaW5rIiwicmVmZXJyYWxBcHBQbGF0Zm9ybSI6IldlYiIsInJlZmVycmFsTW9kZSI6InZpZXcifX0%3D)*
---

## Instrucciones de Compilación y Ejecución

Asegúrate de tener **Java JDK** instalado. Luego, desde la carpeta del proyecto:

**Compilar:**
```bash
javac Nodo.java ListaDobleCircular.java Main.java
```

**Ejecutar:**
```bash
java Main
```

---

## Resultados

A continuación se muestra el programa funcionando con cada operación disponible.

<table>
  <tr>
    <td align="center">
      <img src="assets/Insertar.png" width="380" alt="Insertar elementos"/><br/>
      <sub><b>Insertar al inicio y al final</b></sub>
    </td>
    <td align="center">
      <img src="assets/Eliminar.png" width="380" alt="Eliminar elementos"/><br/>
      <sub><b>Eliminar al inicio y al final</b></sub>
    </td>
  </tr>
  <tr>
    <td align="center">
      <img src="assets/Buscar.png" width="380" alt="Buscar elemento"/><br/>
      <sub><b>Buscar elemento (encontrado y no encontrado)</b></sub>
    </td>
    <td align="center">
      <img src="assets/Imprimir.png" width="380" alt="Menú principal"/><br/>
      <sub><b>Menú principal del programa</b></sub>
    </td>
  </tr>
</table>

---

## Estructura del Proyecto

```
📁 ED_Parcial2_ListaDobleCircular_HA/
└── 📁 src/
    ├── Nodo.java                → Define la estructura de cada nodo (dato, anterior, siguiente)
    ├── ListaDobleCircular.java  → Contiene todas las operaciones de la lista
    ├── Main.java                → Menú interactivo para usar el programa
├── README.md                → Este archivo
└── 📁 img/
    ├── captura1.png         → Insertar elementos
    ├── captura2.png         → Eliminar elementos
    ├── captura3.png         → Búsqueda de elemento
    └── captura4.png         → Menú principal
```