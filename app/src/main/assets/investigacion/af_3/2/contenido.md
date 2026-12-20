# Gestión de Memoria y Sistemas de Archivos

## Android
La arquitectura de almacenamiento y la gestión de la memoria  varían significativamente según el enfoque del sistema operativo. En Android y  sus capas, el estándar actual para las particiones de datos de usuario es F2FS (Flash-Friendly File System). Este sistema fue diseñado específicamente para maximizar el rendimiento y la vida útil de las memorias flash NAND, superando al antiguo estándar EXT4 en operaciones de escritura aleatoria y acceso a bases de datos. A nivel de memoria RAM, Android utiliza un recolector de basura y un asesino de procesos por falta de memoria  que suspende o cierra aplicaciones en segundo plano basándose en su prioridad y el uso del sistema.

![Figura 1. Estructura del sistema de archivos F2FS](img_1.png)

## HyperOS, Android y el Almacenamiento

HyperOS es la evolución de la antigua capa de personalización MIUI de Xiaomi, solo que con un nuevo diseño estructural. No se trata de un sistema operativo creado completamente desde cero, sino de una arquitectura que fusiona el núcleo de Linux y los componentes de código abierto de Android con el sistema propietario de Xiaomi. Esta base de Android garantiza que HyperOS mantenga una compatibilidad total con todas las aplicaciones móviles desarrolladas para el ecosistema de Google, permitiendo que la compilación de aplicaciones en Android Studio funcione sin requerir modificaciones especiales por parte de los desarrolladores.

En cuanto a su relación con el almacenamiento del dispositivo, HyperOS tiene un nuevo orden orientado a la eficiencia del espacio y la velocidad.  A nivel interno, combina el uso de F2FS para la partición de datos del usuario, asegurando lecturas y escrituras rápidas con sistemas de solo lectura y compresión para las particiones del sistema. Este diseño logra que el firmware original de HyperOS ocupe significativamente menos espacio en el disco que las versiones anteriores de Android estándar. Además de esto el sistema implementa algoritmos de desfragmentación profunda en segundo plano, esto evita que el almacenamiento se degrade y el dispositivo se vuelva lento tras meses o años.
