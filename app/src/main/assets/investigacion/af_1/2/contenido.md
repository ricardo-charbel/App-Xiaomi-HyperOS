# Definición de Sistema Operativo

## Definición conceptual

Un **sistema operativo (SO)** es el software de sistema que administra el hardware de una computadora o dispositivo y que actúa como intermediario entre el usuario, las aplicaciones y los recursos físicos (procesador, memoria, almacenamiento y dispositivos de entrada/salida). Además, proporciona los servicios básicos que las aplicaciones necesitan para ejecutarse.

## Explicación sencilla

Se puede entender el sistema operativo como el "administrador" del dispositivo. Sin él, cada aplicación tendría que comunicarse directamente con la pantalla, la memoria o la batería, lo cual sería muy complejo. El sistema operativo se encarga de:

- **Servir de intermediario** entre el usuario, las aplicaciones y el hardware.
- **Administrar los recursos**: decidir qué aplicación usa el procesador, cuánta memoria recibe y cuándo accede al almacenamiento.
- **Ofrecer una interfaz** para que el usuario interactúe con el dispositivo.
- **Proteger y organizar** la información y los procesos que se ejecutan.

## Aplicación en Xiaomi HyperOS

**Xiaomi HyperOS** es el sistema operativo desarrollado por Xiaomi que sustituyó a MIUI y que se ejecuta en sus teléfonos, tabletas, relojes y otros dispositivos del ecosistema. Está basado en el kernel de Linux y en el Proyecto de Código Abierto de Android (AOSP), y se complementa con **Xiaomi Vela**, un sistema orientado a dispositivos conectados (IoT).

Desde la perspectiva de la definición de sistema operativo, HyperOS cumple las funciones esenciales:

| Función del SO | Cómo se refleja en Xiaomi HyperOS |
|---|---|
| Intermediario entre usuario y hardware | La interfaz de HyperOS permite usar la pantalla táctil, la cámara y los sensores sin manejar el hardware directamente. |
| Administración de recursos | Gestiona el procesador, la memoria RAM, el almacenamiento y la batería mientras se ejecutan las aplicaciones. |
| Ejecución de aplicaciones | Proporciona el entorno y los servicios para que las apps (incluida la de este proyecto) funcionen. |
| Interfaz de usuario | Ofrece el escritorio, los ajustes, las notificaciones y la navegación del dispositivo. |

Un sistema operativo es el programa fundamental de cualquier dispositivo computacional. Su propósito principal es administrar los recursos de hardware y crear un entorno en el que el usuario y las aplicaciones puedan trabajar de forma eficiente y segura. Gracias a él, los programas no necesitan conocer los detalles de cada componente físico, ya que solicitan los servicios al sistema operativo y este se encarga de coordinarlos.

En el caso de **Xiaomi HyperOS**, el sistema operativo es la capa que conecta el hardware de los dispositivos Xiaomi con las aplicaciones y con el usuario. HyperOS se apoya en el kernel de Linux, que realiza las tareas de bajo nivel como la gestión de procesos y de memoria, y en componentes de Android que ofrecen compatibilidad con las aplicaciones existentes. Además, busca integrar distintos dispositivos del ecosistema Xiaomi para que funcionen de manera coordinada.

Comprender la definición de sistema operativo es el punto de partida para estudiar su arquitectura, sus componentes y el manejo de multitarea y concurrencia, temas que se desarrollan en las siguientes secciones de la aplicación.

![Figura 1. El sistema operativo como intermediario entre el usuario, las aplicaciones y el hardware](img_1.jpeg){200}