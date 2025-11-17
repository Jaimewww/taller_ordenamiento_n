# Taller 5: Algoritmos de Ordenamiento

## Descripción
Implementación de algoritmos de ordenamiento (Burbuja, Selección, Inserción) en Java.

## Cómo ejecutar
1. Compilar el proyecto.
2. Ejecutar la clase `ed.u2.sorting.SortingDemo`.
3. Los resultados se mostrarán en consola con las trazas solicitadas.

## Decisiones de Implementación
- **InsertionSort:** Se imprimieron los desplazamientos internos para visualizar cómo se "abre espacio" para el elemento clave.
- **SelectionSort:** Se añadió un contador de `swaps` para demostrar su eficiencia en escrituras de memoria (máximo N swaps).
- **BubbleSort:** Se implementó la bandera `hasSwaps` para detener el algoritmo si el arreglo ya está ordenado (complejidad O(n) en el mejor caso).

## Casos Borde Probados
Se verificaron los datasets A-E del taller, incluyendo:
- Arreglos inversos.
- Arreglos ya ordenados (para probar la optimización de Bubble).
- Arreglos con duplicados (verificando estabilidad).