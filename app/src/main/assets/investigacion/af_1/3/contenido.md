# Componentes del Sistema Operativo Android (HyperOS)

En base a la arquitectura del sistema operativo Android, sobre el cual opera HyperOS, a continuación se detallan los componentes principales y las funciones de cada uno de ellos.

![Figura 1. Componentes de HyperOS](img_1.jpg)

## Kernel de Linux (Núcleo)

Es la base de todo el sistema operativo y se ejecuta con privilegios máximos de acceso al hardware. No interactúa directamente con el usuario, sino que gestiona los recursos físicos del teléfono.

### Tareas Principales
* Administración de Procesos y Memoria: Decide qué aplicación usa el procesador (CPU) en cada milisegundo y administra los bloques de memoria RAM para evitar que una app colapse a otra.
* Controladores (Drivers): Contiene los controladores que permiten que el software se comunique con la pantalla táctil, el módem de red móvil, el Wi-Fi, la batería y los sensores de movimiento.
* Seguridad y Permisos: Aplica las políticas de control de acceso a nivel de usuario de Linux, aislando los procesos de cada aplicación para que ninguna app pueda espiar o alterar los datos de otra sin autorización.

## Capa de Abstracción de Hardware (HAL)

Funciona como una interfaz estandarizada que se encuentra entre el kernel de Linux y las capas de software superior.

### Importancia
Los fabricantes de teléfonos (como Xiaomi) usan procesadores y sensores de diferentes marcas (MediaTek, Qualcomm, Sony, Samsung para cámaras, etc.). La HAL toma las órdenes generales del sistema operativo y las traduce a las instrucciones específicas que entiende el hardware exacto que tiene montado ese modelo de teléfono, evitando que los desarrolladores tengan que programar código distinto para cada chip existente.

## Bibliotecas Nativas y Android Runtime (ART)

### Bibliotecas Nativas (C/C++)
Son librerías programadas en lenguajes de alto rendimiento (C y C++) que procesan tareas pesadas. Incluyen motores gráficos como OpenGL ES y Vulkan para renderizar animaciones y videojuegos fluidos, bases de datos SQLite para guardar información localmente, y bibliotecas de compresión de audio y video (Media Framework).

### Android Runtime (ART)
Es el entorno de ejecución encargado de correr las aplicaciones. Utiliza un sistema de compilación mixto que traduce el código de las apps a instrucciones nativas que el procesador ejecuta de forma inmediata. También incluye la recolección de basura (Garbage Collection), un proceso que libera automáticamente la memoria RAM que las aplicaciones ya no están utilizando.

## Framework de Aplicaciones

Es el conjunto de herramientas de desarrollo (APIs) escritas en Java/Kotlin que los creadores de aplicaciones y el propio sistema utilizan para construir la interfaz y los servicios.

### Componentes Clave
* Activity Manager: Controla el ciclo de vida de las aplicaciones (cuándo se abren, pasan a segundo plano, se minimizan o se cierran).
* Content Providers: Permiten que una aplicación comparta datos con otras de forma segura (por ejemplo, cuando una app de mensajería necesita acceder a tus contactos).
* Notification Manager: Gestiona cómo y cuándo aparecen las alertas en la barra superior o en la pantalla de bloqueo.
* Location Manager: Administra el acceso al GPS y torres de telefonía para los servicios de geolocalización.

## Capa de Aplicaciones (Interfaz de Usuario / Sistema)

Es la capa superior y la única con la que interactúas directamente de forma visual.

### Clasificación
* Aplicaciones del Sistema (Nativas): El launcher o pantalla de inicio, la aplicación de ajustes, la cámara, el marcador telefónico, la galería y los servicios propios de personalización de HyperOS.
* Aplicaciones de Terceros: Cualquier software adicional que descargues e instales desde la tienda de aplicaciones o mediante un archivo APK.
