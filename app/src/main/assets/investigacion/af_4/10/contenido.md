# Riesgos, prevención y recuperación

## Descripción técnica

Un riesgo informático es la posibilidad de que una amenaza aproveche una vulnerabilidad y cause daño a la información, al software o al equipo. En un teléfono móvil los riesgos más frecuentes son la pérdida o el robo del dispositivo, las fallas de hardware (batería, pantalla o almacenamiento), el borrado accidental o la corrupción de archivos, el malware, las actualizaciones fallidas y los daños físicos por caídas, líquidos o calor. La prevención de desastres busca reducir la probabilidad de que estos eventos ocurran y limitar su impacto; la recuperación busca devolver el servicio y los datos a un estado utilizable.

![Figura 1. Ciclo de prevención y recuperación: prevenir, respaldar, recuperar y continuar. Fuente: elaboración propia con base en Swanson et al. (2010) y Elliott (2025)](img_1.png)

La referencia formal es la planificación de contingencias: las medidas provisionales para recuperar los servicios de TI tras una emergencia o interrupción del sistema, como usar equipo alterno o procedimientos manuales. Su versión actualizada la relaciona con otros planes de seguridad y de emergencia, con la resiliencia de la organización y con el ciclo de vida del sistema, y ayuda a determinar qué sistemas requieren plan y con qué prioridad.

Una copia de seguridad es un duplicado de los datos guardado en otro medio o lugar para poder restaurarlo tras una pérdida. La práctica de referencia es la regla 3-2-1: tres copias de los datos (el original más dos respaldos), en dos tipos de medios distintos y una copia fuera del sitio principal. Su versión ampliada, 3-2-1-1-0, añade una copia inmutable o desconectada y exige comprobar que las restauraciones no tengan errores.

Dos indicadores guían el diseño: el punto objetivo de recuperación (RPO), que es la cantidad de datos, medida en tiempo, que se tolera perder, y el tiempo objetivo de recuperación (RTO), que es lo que tarda en restablecerse el servicio. Un respaldo que nunca se prueba no es una garantía, por lo que la verificación periódica de la restauración forma parte del proceso.

La continuidad es la capacidad de seguir operando mientras se recupera el sistema; en un entorno personal significa, por ejemplo, retomar el trabajo desde otro dispositivo con la misma cuenta y las copias disponibles. La protección se organiza por capas:

- **Hardware:** fundas y micas protectoras, cargador adecuado y evitar calor, humedad y golpes.
- **Software:** mantener el sistema actualizado e instalar aplicaciones solo de fuentes confiables.
- **Archivos:** copias periódicas, versiones anteriores recuperables y más de una ubicación.
- **Información:** bloqueo de pantalla, cuentas protegidas y posibilidad de bloquear o borrar el equipo de forma remota si se pierde.

![Figura 2. Protección por capas: hardware, software, archivos e información. Fuente: elaboración propia](img_2.png)

## Aplicación en Xiaomi HyperOS

En un teléfono Xiaomi, las herramientas de respaldo, recuperación y localización las proporcionan HyperOS, Xiaomi Cloud y Android. Se identifican cuatro puntos:

### Respaldo del dispositivo

HyperOS permite guardar copias de forma local, en el propio teléfono, en una computadora o en una unidad USB, y también sincronizar con Xiaomi Cloud. La ruta habitual es Ajustes > Acerca del teléfono > Copia de seguridad y restauración, donde se elige Dispositivo móvil, Computadora o Xiaomi Cloud; en Xiaomi Cloud se pueden activar las copias automáticas y fijar su calendario.

![Figura 3. Ruta habitual para respaldar un teléfono con Xiaomi HyperOS. Fuente: elaboración propia con base en Xiaomi (s. f.-a; s. f.-b)](img_3.png)

### Regla 3-2-1 en un teléfono Xiaomi

Con el original en el teléfono, una copia en computadora o USB y otra en Xiaomi Cloud se cumple la regla 3-2-1.

![Figura 4. Regla 3-2-1 aplicada a un teléfono Xiaomi. Fuente: elaboración propia con base en Elliott (2025) y Xiaomi (s. f.-a)](img_4.png)

### Respaldo de los datos de las aplicaciones

Android incluye Auto Backup, que sube a Google Drive los datos de las aplicaciones que apuntan a Android 6.0 (API 23) o superior, con un máximo de 25 MB por aplicación y por usuario. Las aplicaciones compatibles pueden respaldar sus datos cuando el usuario tiene activado el respaldo en el dispositivo, y participan de forma predeterminada salvo que su desarrollador lo desactive.

### Pérdida o robo del dispositivo

Xiaomi Cloud incluye Find device, que permite ubicar el teléfono, hacerlo sonar, activar el modo perdido (bloqueo remoto) y borrar los datos.

![Figura 5. Funciones y requisitos de Find device en Xiaomi Cloud. Fuente: elaboración propia con base en Xiaomi (s. f.-c)](img_5.png)

## Resumen de riesgos

La Tabla 1 resume los riesgos analizados, la medida preventiva, la forma de recuperación y quién la ejecuta.

**Riesgos, prevención y recuperación en un teléfono con Xiaomi HyperOS**

| Riesgo | Prevención | Recuperación | Responsable |
|---|---|---|---|
| Pérdida o robo del teléfono | Bloqueo de pantalla; activar Find device y los servicios de ubicación | Ubicar, hacer sonar, activar el modo perdido o borrar de forma remota; restaurar en otro teléfono desde el respaldo | Usuario y sistema |
| Restablecimiento de fábrica o falla del almacenamiento | Respaldo local copiado a computadora o USB, y respaldo en Xiaomi Cloud | Restaurar desde Dispositivo móvil, Computadora o Xiaomi Cloud | Usuario |
| Borrado accidental o archivos dañados | Copias periódicas, versiones anteriores recuperables y más de una ubicación | Restaurar los archivos desde la copia más reciente | Usuario |
| Malware o aplicaciones de fuentes no confiables | Mantener el sistema actualizado e instalar aplicaciones solo de fuentes confiables | Restaurar el equipo y los datos desde un respaldo vigente | Usuario |
| Daños físicos (caídas, líquidos o calor) | Fundas y micas protectoras, cargador adecuado y evitar calor, humedad y golpes | Retomar el trabajo en otro dispositivo con la misma cuenta y las copias disponibles | Usuario |
| Pérdida de datos de las aplicaciones | Mantener activado el respaldo en el dispositivo (Auto Backup de Android) | Restaurar los datos de las aplicaciones compatibles desde Google Drive | Usuario y sistema |

## Consideraciones y limitaciones

- Las rutas de los menús y las opciones disponibles cambian según el modelo, el idioma y la versión de HyperOS.
- Una copia local se borra de forma permanente con un restablecimiento de fábrica, por lo que debe copiarse antes a otro medio.
- Find device solo funciona con una cuenta Xiaomi, la ubicación activa y conexión a internet. Si el teléfono no está en línea o se cambia la tarjeta SIM, sus acciones no pueden ejecutarse. El borrado remoto es irreversible, por lo que conviene tener un respaldo vigente antes de usarlo.
- Tener un respaldo no garantiza recuperar los datos: hay que comprobar que la restauración funciona.
- La regla 3-2-1 es una referencia general. Su variante 3-2-1-1-0 se plantea para entornos de empresa y puede resultar excesiva en un teléfono personal.
