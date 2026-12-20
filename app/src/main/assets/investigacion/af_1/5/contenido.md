# Terminología básica de Xiaomi HyperOS

## ¿Qué es HyperOS?

HyperOS es el sistema operativo de Xiaomi. Está basado en Android y reúne en una sola arquitectura a MIUI, Vela OS y Mina OS, e incluye soporte para dispositivos IoT y automóviles. Se anunció el 17 de octubre de 2023, debutó junto con la serie Xiaomi 14 el 26 de octubre de 2023 y tomó el lugar de MIUI como sistema móvil de la marca.

### Versiones

Las versiones principales hasta ahora son HyperOS 1, HyperOS 2 y HyperOS 3.

## Conceptos clave

### Kernel (núcleo)

Es la parte central del sistema operativo y administra directamente la CPU, la memoria y los dispositivos. En teléfonos y tablets, el kernel de HyperOS es monolítico y está basado en Linux.

### Xiaomi Vela

Es la plataforma de software IoT de Xiaomi. Está basada en NuttX, un sistema embebido de código abierto, y ya corría en varios productos de casa inteligente.

### NuttX y RTOS

NuttX es un RTOS (sistema operativo de tiempo real) y Vela se apoya en él. Un RTOS garantiza tiempos de respuesta predecibles, algo útil en dispositivos pequeños como relojes o bocinas.

### Servicios y framework

Es la capa que está entre el kernel y las aplicaciones. Xiaomi integró aquí el framework de servicios de Android con el de Vela.

### HyperConnect

Es la capa superior. Le da a todos los dispositivos un protocolo de conexión unificado para comunicarse en tiempo real, con la idea de formar un ecosistema persona-vehículo-hogar.

### ART (Android Runtime) y Zygote

ART es el entorno que ejecuta las aplicaciones de Android, y usa paginación y mapeo de memoria para administrarla. Zygote es el proceso base a partir del cual se crean los procesos de las apps.

## Arquitectura general

La arquitectura de HyperOS tiene cinco capas. De abajo hacia arriba:

### Capa de hardware

Es el equipo físico: procesador, memoria, almacenamiento y sensores.

### Capa del kernel

Combina Linux con Xiaomi Vela. Los smartphones y tablets usan Linux con Android, mientras que los dispositivos IoT se apoyan en Vela; ambos se presentan públicamente como HyperOS. Esta capa incluye ocho nuevos subsistemas.

### Capa de servicios y framework

Reúne servicios de Android y de Vela, según el tipo de dispositivo.

### Capa de conexión (HyperConnect)

Unifica la comunicación entre los dispositivos del ecosistema.

# Gestión de procesos en HyperOS

## Concepto de proceso en un sistema basado en Android

Un proceso es un programa en ejecución. Como HyperOS en teléfonos usa kernel Linux, ese kernel se encarga de crear, planificar y terminar los procesos. Normalmente cada aplicación corre en su propio proceso, aislado de los demás.

### Creación de procesos

Cuando se abre una app, el sistema crea su proceso a partir de Zygote, que ya tiene precargadas las bibliotecas comunes. Por eso las apps abren más rápido.

### Planificación de la CPU

El planificador del kernel Linux reparte el tiempo del procesador entre procesos e hilos. Xiaomi aplica sus propias optimizaciones, pero no documenta el detalle públicamente.

### Procesos en segundo plano y terminación

Los procesos que no están visibles se mantienen en caché y se cierran cuando el sistema necesita recursos, lo cual se relaciona con la gestión de memoria.

# Gestión de memoria en HyperOS

## Principios de memoria en Android

Android parte de la idea de que la memoria libre es memoria desperdiciada, por eso los dispositivos suelen trabajar con muy poca memoria libre.

### Tipos de memoria

Hay tres tipos: RAM, zRAM y almacenamiento. A diferencia de otras implementaciones de Linux, el almacenamiento no se usa como espacio de intercambio (swap), porque las escrituras frecuentes desgastan la memoria flash.

### Paginación

Cada página de memoria normalmente es de 4 KB, y Android intenta compartir páginas de RAM entre procesos.

### Recolección de basura (garbage collection)

ART lleva el registro de cada asignación de memoria, y el mecanismo que recupera la memoria que ya no se usa se llama recolección de basura.

## Manejo de memoria baja

Android tiene dos mecanismos principales: el kernel swap daemon (kswapd) y el low-memory killer.

### kswapd

Forma parte del kernel Linux y convierte memoria usada en memoria libre.

### Low-Memory Killer (LMK)

Cuando liberar páginas no es suficiente, el LMK termina procesos. Para decidir cuáles, usa una puntuación llamada oom_adj_score. Antes de eso, el sistema puede avisar a las apps con onTrimMemory() para que reduzcan lo que tienen asignado.

## Extensión de memoria (característica propia de HyperOS)

HyperOS incluye "Extensión de memoria", que usa una parte del almacenamiento como si fuera RAM; es un tipo de memoria virtual. Sirve para mover aplicaciones inactivas de la RAM física a un almacenamiento más lento, así que funciona como un respaldo para multitarea y no como un aumento real de velocidad. Con HyperOS 2.0 se reportó que el tope de RAM virtual subió hasta 6 GB.

# Gestión de archivos y almacenamiento en HyperOS

## Sistemas de archivos

Android soporta los sistemas de archivos Ext4 y F2FS, y ambos admiten cifrado por archivo. F2FS está diseñado para memoria flash. Cuál se usa depende del modelo del dispositivo.

## Cifrado por archivo (FBE)

El cifrado por archivo permite cifrar distintos archivos con distintas claves que se desbloquean de forma independiente. Es obligatorio en dispositivos que salen con Android 10 o superior.

### Direct Boot

El cifrado por archivo habilita Direct Boot, que deja a las apps funcionar en un contexto limitado antes de que el usuario desbloquee el equipo.

# Gestión de seguridad en HyperOS

## Seguridad integral

Xiaomi indicó que creó un sistema de seguridad que atraviesa el kernel, el framework de servicios y HyperConnect, para garantizar la seguridad desde el nivel más bajo.

### Aislamiento entre aplicaciones

Al ser un sistema Android, cada app corre en su propio proceso con permisos controlados. Es un mecanismo heredado de Android y Linux.

# Gestión de dispositivos y comunicación en HyperOS

### Interconexión de dispositivos

HyperConnect busca eliminar las barreras entre el hardware para que todos los dispositivos se comuniquen en tiempo real. En teoría de sistemas operativos esto equivale a la gestión de dispositivos de entrada/salida, extendida a todo el ecosistema.
