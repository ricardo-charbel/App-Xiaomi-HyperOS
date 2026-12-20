# Procesos concurrentes, estados y transiciones

## ¿Qué es un proceso?

Un **proceso** es un programa en ejecución. Además del código, incluye sus datos, su pila y la información que el sistema operativo necesita para administrarlo, como el contador de programa y los registros del procesador.

Se habla de **procesos concurrentes** cuando varios procesos existen y avanzan durante el mismo periodo, ya sea realmente al mismo tiempo (en varios núcleos del procesador) o alternándose rápidamente en un solo núcleo.

## Estados y transiciones

Mientras se ejecuta, cada proceso pasa por distintos **estados**, que indican qué está haciendo en un momento dado. Una **transición** es el cambio de un estado a otro y siempre la provoca un evento. En el modelo clásico de cinco estados son:

* **Nuevo:** el proceso se está creando.
* **Listo:** puede ejecutarse, pero espera su turno en el procesador.
* **En ejecución:** el procesador lo está atendiendo en ese momento.
* **Bloqueado (en espera):** no puede continuar hasta que ocurra un evento, por ejemplo, terminar de leer un archivo.
* **Terminado:** finalizó su ejecución.

![Figura 1. Modelo de cinco estados de un proceso y sus transiciones. Fuente: elaboración propia con base en Silberschatz et al. (2018) y Tanenbaum y Bos (2015).](img_1.jpg)

| Transición | Cambio de estado | ¿Qué la provoca? |
|---|---|---|
| Admitido | Nuevo → Listo | El sistema acepta el proceso y lo pone en la fila de espera del procesador. |
| Despachado | Listo → En ejecución | El planificador le asigna el procesador. |
| Tiempo agotado | En ejecución → Listo | Se acaba el tiempo asignado y cede el turno a otro proceso. |
| Espera de evento | En ejecución → Bloqueado | Necesita algo que aún no está disponible (una lectura, un dato, una respuesta). |
| Evento ocurrido | Bloqueado → Listo | Lo que esperaba ya sucedió y vuelve a la fila de espera. |
| Finalización | En ejecución → Terminado | El proceso concluye o el sistema lo termina. |

## Una explicación sencilla

Imagina a un cocinero (el procesador) que debe preparar varios platillos (los procesos) al mismo tiempo, pero solo puede hacer una cosa a la vez. Mientras la sopa hierve y no necesita atención, está **bloqueada** esperando; entonces el cocinero corta verduras para otro platillo, que está **en ejecución**. Los platillos que ya tienen todo preparado y solo esperan su turno están **listos**. Cuando suena el temporizador de la sopa, ese platillo regresa a la fila de los listos.

Parece que todo se cocina a la vez, pero en realidad el cocinero alterna entre tareas tan rápido que no lo notamos. Eso es lo que hace el sistema operativo con los procesos de tu teléfono.

## En Xiaomi HyperOS

En los teléfonos Xiaomi, HyperOS se apoya en Android, que trata cada aplicación como un proceso propio. Por eso puedes tener muchas apps abiertas aunque el procesador solo atienda unas pocas tareas en cada instante: el sistema las alterna y decide cuáles mantener activas.

Cuando abres una app, el sistema crea su proceso y la pone en primer plano (**en ejecución**). Si cambias a otra app, la anterior pasa a segundo plano y deja de interactuar contigo. Si el teléfono necesita memoria, puede cerrar primero los procesos en segundo plano menos importantes. Por eso, al volver a abrir una app, a veces continúa donde la dejaste y otras veces empieza de nuevo.

En la app Xiaomi HyperOS del equipo, esto se nota así: al tocar el ícono, el sistema crea el proceso y muestra la pantalla de Integrantes; al presionar el botón de inicio, la app pasa a segundo plano; y al volver a abrirla, regresa a primer plano o, si el sistema la cerró para liberar memoria, se inicia de nuevo desde cero.