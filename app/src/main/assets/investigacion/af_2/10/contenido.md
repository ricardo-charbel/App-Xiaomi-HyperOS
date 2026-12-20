# Interacción de procesos en Xiaomi HyperOS

## ¿Qué es HyperOS en relación con los procesos?

Xiaomi HyperOS no reemplaza completamente el modelo de procesos de Android en los teléfonos Xiaomi. En los dispositivos móviles, HyperOS mantiene las bases del sistema Android y del kernel Linux, pero Xiaomi modifica y amplía varias capas relacionadas con la gestión de CPU, memoria, almacenamiento, tareas e interconexión entre dispositivos.

Xiaomi describe HyperOS como una arquitectura que combina su trabajo sobre Xiaomi Vela, una plataforma basada en una personalización profunda de Linux, con el entorno Android y otros componentes del ecosistema Xiaomi. Entre las áreas que Xiaomi afirma haber reconstruido se encuentran la programación de rendimiento, la gestión de tareas, memoria y archivos.

Por lo tanto, los procesos de HyperOS para aplicaciones Android siguen el modelo fundamental de Android, aunque Xiaomi interviene considerablemente en la forma en que esos procesos reciben recursos.

## Creación de procesos

En Android, cuando una aplicación necesita ejecutarse, el sistema crea un proceso Linux para ella cuando es necesario. Normalmente, los componentes de una misma aplicación se ejecutan dentro del mismo proceso, aunque una aplicación puede solicitar procesos separados para determinados componentes.

El proceso de creación utiliza principalmente **Zygote**. Este actúa como una plantilla o proceso progenitor que ya tiene precargadas las bibliotecas del sistema, el framework de Java y otros recursos compartidos necesarios para ejecutar aplicaciones. Cuando un usuario inicia una app, Android no carga todo desde cero; en su lugar, realiza un fork del proceso Zygote, generando un proceso hijo que hereda el entorno ya preparado. Esto permite que las aplicaciones se abran rápidamente, reduce el consumo de memoria y mejora la fluidez del sistema.

**¿Qué cambia en HyperOS?**

No existe evidencia pública que indique que Xiaomi haya sustituido completamente este mecanismo fundamental de Android en sus teléfonos HyperOS. Por ello, lo correcto es considerar que HyperOS conserva el mecanismo Android de creación y administración de procesos, mientras que Xiaomi modifica principalmente la administración de recursos y la programación del hardware.

## ¿Cómo se comunican dos procesos?

La principal tecnología de comunicación entre procesos de Android es **Binder IPC**.

Binder permite que un proceso invoque funciones que realmente se ejecutan en otro proceso. Para el programador, la llamada puede parecer una llamada normal, aunque debajo de ella exista una comunicación entre dos espacios de memoria diferentes.

Por ejemplo:
![Figura 1. Diagrama de llamada Binder entre procesos](img_1.png)

AOSP (Android Open Source Project) documenta precisamente este tipo de comunicación: una aplicación puede comunicarse mediante Binder con un servicio del sistema, y dicho servicio puede comunicarse posteriormente con una HAL.

Binder también se utiliza entre aplicaciones, entre componentes del sistema y entre diferentes procesos del framework.

**En HyperOS**

En este punto HyperOS no rompe con Android. Las aplicaciones Android continúan utilizando los mecanismos de IPC proporcionados por Android, principalmente Binder/AIDL.

La diferencia de HyperOS aparece más claramente en lo que ocurre antes, durante y después de esas comunicaciones, especialmente en la asignación de CPU, memoria y recursos de I/O.

## **Binder y los procesos congelados**

Esta parte es particularmente importante para entender el comportamiento de los teléfonos modernos.

Android puede mantener una aplicación en memoria, aunque ya no esté visible. Esto permite abrirla nuevamente con mayor rapidez.

Cuando un proceso pasa al estado de caché, Android puede llegar a **congelarlo**. En ese estado sus hilos quedan suspendidos y no pueden utilizar la CPU hasta ser descongelados.

Esto tiene una consecuencia importante para la interacción entre procesos:

**Un proceso no puede asumir que otro proceso remoto estará siempre ejecutándose activamente.**

AOSP incluso mantiene documentación específica para el tratamiento de comunicaciones Binder con aplicaciones almacenadas en caché o congeladas.

## ¿Qué hace diferente HyperOS?

Xiaomi no ha anunciado un modelo completamente independiente de proceso de Android para los teléfonos HyperOS. En cambio, ha desarrollado modificaciones a nivel de **kernel y gestión de recursos**.

Xiaomi afirma que HyperOS reorganizó módulos fundamentales relacionados con:

-   Programación de rendimiento;
-   Gestión de tareas;
-   Gestión de memoria;
-   Gestión de archivos;
-   I/O;
-   comunicación entre dispositivos.

## Scheduler de HyperOS

El scheduler determina qué tareas e hilos reciben tiempo de CPU.

En un Android convencional podemos simplificarlo así:
![Figura 3. Diagrama de Scheduler del kernel en android](img_3.png)

HyperOS introduce modificaciones en esta capa.

En la presentación original de HyperOS, Xiaomi describe un sistema de programación que analiza las relaciones entre hilos, la carga de trabajo y el escenario de uso para determinar estrategias de asignación de recursos.

Esto significa que dos procesos pueden estar técnicamente en igualdad dentro del modelo de Android, pero el sistema de Xiaomi puede modificar cuánto y cuándo reciben recursos de CPU.
![Figura 4. Diagrama Scheduler de HyperOS](img_4.png)

## Interacción entre procesos y dispositivos
Una característica que diferencia a HyperOS de un Android convencional es **HyperConnect**.

Aquí la interacción ya no se limita al mismo dispositivo sino que puede extenderse a mas dispositivos.

Xiaomi describe HyperConnect como su infraestructura para permitir comunicación y colaboración entre dispositivos del ecosistema.

Esto no significa que un proceso Android del teléfono se convierta simplemente en un proceso remoto de otro teléfono. La comunicación entre dispositivos utiliza mecanismos de red y servicios de HyperConnect para proporcionar funciones distribuidas.

Por tanto:

**Binder =** comunicación entre procesos dentro del dispositivo.

**HyperConnect =** comunicación y colaboración entre dispositivos.

Son mecanismos diferentes y complementarios.
![Figura 5. Dispositivos que se enlazan con HyperConnect](img_5.jpg)