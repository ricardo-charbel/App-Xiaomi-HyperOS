# Modelos de Programación concurrente

##  Definición Conceptual
En la teoría de Sistemas Operativos, un **modelo de programación concurrente** es un paradigma formal que define cómo se estructuran, ejecutan y coordinan múltiples hilos o procesos que avanzan de manera simultánea o traslapada en el tiempo. Estos modelos proporcionan abstracciones para gestionar la ejecución paralela y controlar la comunicación, sincronización y acceso compartido a recursos sin generar condiciones de carrera.

## Ejemplo sencillo
En un escenario imaginario, en una cocina profesional hay varios chefs trabajando al mismo tiempo. Para que no choquen entre sí, no usen el mismo sartén a la vez o no se queden esperando eternamente a que otro termine, la cocina necesita "reglas de trabajo". Los modelos de programación concurrente son precisamente esas reglas: definen cómo se reparten las tareas entre los trabajadores (hilos) y cómo se coordinan para preparar todo sin causar desorden.

## Aplicación en Xiaomi HyperOS
Xiaomi HyperOS es un sistema operativo diseñado para lidiar con altas cargas de trabajo en dispositivos móviles. Para lograr que la interfaz se mantenga suave (a 60 o 120 FPS) mientras realiza tareas pesadas en segundo plano como descargar archivos, sincronizar datos con la nube de Xiaomi o procesar notificaciones, el núcleo del sistema operativo y su arquitectura de software implementan modelos de programación concurrente.

En Android y HyperOS, los modelos concurrentes evitan que la pantalla se congele notificando al usuario con el famoso mensaje "Application Not Responding" (ANR), delegando las tareas pesadas a hilos secundarios de procesamiento mientras el hilo principal  se dedica exclusivamente a renderizar la pantalla.

Dentro de los sistemas operativos modernos y entornos de desarrollo orientados a movilidad como Xiaomi HyperOS, destacan principalmente tres modelos de programación concurrente:

- **Modelo de Memoria Compartida (Shared Memory):** Múltiples hilos o procesos acceden a una misma región de memoria RAM. Requiere mecanismos explícitos de sincronización (como semáforos, bloqueos o *mutex*) para evitar que dos tareas modifiquen la misma variable al mismo tiempo.
- **Modelo de Paso de Mensajes (Message Passing / Actors):** Las tareas no comparten memoria directa; en su lugar, se comunican enviándose mensajes asíncronos. Es un modelo extremadamente seguro contra errores de concurrencia.
- **Modelo Basado en Subrutinas Asíncronas (Corrutinas):** Es el pilar fundamental en el desarrollo moderno para Android y HyperOS mediante Kotlin. Utiliza hilos de ejecución ligeros (*lightweight threads*) que pueden suspenderse y reanudarse sin bloquear el hilo del sistema operativo subyacente.

En Xiaomi HyperOS, la combinación de estos modelos a nivel del Kernel Linux y de las capas superiores del framework permite administrar de forma eficiente los núcleos de CPU del procesador, asignando tareas de alta prioridad visual a los núcleos de alto rendimiento y tareas de fondo a los núcleos de bajo consumo energético.

![Figura 1. Esquema de ejecución del hilo principal (Main Thread) y delegación de tareas pesadas mediante corrutinas a hilos en segundo plano](img_1.png)

