# Introducción a la Arquitectura del Sistema Operativo

## Contextualización de la arquitectura de los sistemas operativos

Un sistema operativo es el software que administra los recursos físicos de un equipo y ofrece a las aplicaciones un entorno uniforme para ejecutarse (Silberschatz et al., 2018). Para organizar esa tarea, su diseño suele dividirse en **capas**: cada una utiliza los servicios de la capa inferior y ofrece servicios más sencillos a la superior. Esta organización reduce la complejidad, facilita el mantenimiento y permite modificar una capa sin rediseñar todo el sistema.

Xiaomi HyperOS, presentado por la compañía en octubre de 2023, es el sistema operativo con el que Xiaomi busca integrar sus teléfonos, tabletas, automóviles y dispositivos del hogar inteligente en un mismo ecosistema. Como en cualquier sistema operativo moderno, su funcionamiento puede entenderse a partir de cuatro capas.

![Figura 1. Estructura en capas de un sistema operativo aplicada a Xiaomi HyperOS (elaboración propia)](img_1.png){200}


### Capa de hardware

Es la base física del sistema: el procesador, la memoria, el almacenamiento, los sensores y las cámaras. Son los recursos que el sistema operativo debe repartir y proteger para que varias aplicaciones puedan funcionar al mismo tiempo.

### Capa del kernel

El kernel es el núcleo del sistema operativo. Se encarga de administrar la memoria, decidir qué procesos usan el procesador y controlar los dispositivos físicos. Es el intermediario directo entre el hardware y el resto del sistema.

### Capas de abstracción

Entre el kernel y las aplicaciones se ubican los servicios del sistema. Su función es ocultar los detalles del hardware y ofrecer herramientas comunes para que las aplicaciones puedan, por ejemplo, usar la cámara, conectarse a la red o mostrar notificaciones sin conocer cómo funciona cada componente por dentro.

### Capa de interfaz de usuario

Es la capa que el usuario ve y toca: la pantalla de inicio, los ajustes y las aplicaciones. Aunque es la más superficial, depende de todas las inferiores, ya que cada acción del usuario se traduce en solicitudes que bajan por las capas hasta llegar al hardware.
