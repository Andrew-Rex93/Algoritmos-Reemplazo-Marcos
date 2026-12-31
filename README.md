# Algoritmos de Reemplazo de Marcos

Aplicación de escritorio desarrollada en **Java** para simular el funcionamiento de los principales algoritmos de reemplazo de páginas en la administración de memoria y detectar la **anomalía de Belady**.

## Características principales
- **Algoritmos contemplados:** FIFO, LRU y OPT.
- **Modo estándar (sin anomalía de Belady):** muestra paso a paso la tabla de marcos junto con el total de fallos y aciertos.
- **Modo con detección de Belady:** compara tres cantidades distintas de marcos sobre la misma cadena de referencias y notifica si se presenta la anomalía.
- **Interfaz gráfica interactiva:** selección de algoritmo, entrada de referencias, campos de resultados de solo lectura y botón de reinicio (`Parar`).

## Estructura del proyecto
El proyecto sigue una organización basada en **MVC**:
- `Modelo`: lógica de las estructuras de administración de memoria (`EstructuraDeAdministracion`, `EstructuraFIFO`, `EstructuraLRU`, `EstructuraOPT`).
- `Vista.nuevo`: diálogos de selección y ventanas de ejecución.
- `Controlador`: coordinación entre las vistas y los algoritmos.

## Autores
- **Andres Gonzalez**
- **David Fajardo**
