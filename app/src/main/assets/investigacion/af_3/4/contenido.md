# Administración de memoria

## Definición conceptual

La administración de memoria es una función del sistema operativo que organiza y controla el uso de la memoria de un dispositivo. Su objetivo es asignar los recursos necesarios a los procesos y aplicaciones, recuperar memoria cuando deja de ser necesaria y evitar que un programa interfiera indebidamente con otro. En un teléfono con Xiaomi HyperOS, esta función ayuda a que el sistema, las aplicaciones abiertas y los servicios que trabajan en segundo plano compartan los recursos disponibles de forma ordenada.

Para comprenderla, es importante distinguir tres conceptos. La memoria RAM es una memoria rápida y temporal que utilizan el sistema y las aplicaciones mientras están funcionando. El almacenamiento interno conserva de forma persistente fotografías, videos, archivos, aplicaciones y sus datos, incluso cuando el teléfono se apaga. Por su parte, Android también puede usar mecanismos como zRAM, que comprime determinados datos en memoria para aliviar la presión sobre la RAM; no equivale a tener la misma cantidad de RAM física adicional.

## Importancia de la administración de memoria

La administración de memoria es importante porque los teléfonos ejecutan varias tareas a la vez: muestran la interfaz, reciben notificaciones, reproducen audio, mantienen conexiones y permiten cambiar entre aplicaciones. Si la memoria no se distribuyera adecuadamente, el dispositivo podría responder lentamente, recargar aplicaciones con frecuencia o cerrar procesos que ya no resulten prioritarios. Android procura aprovechar la RAM disponible para mantener aplicaciones en caché y facilitar que el usuario vuelva a ellas; por eso, ver poca RAM libre no significa necesariamente que exista un problema.

## Control de espacios disponibles y ocupados

El sistema operativo registra qué partes de la memoria están en uso y cuáles pueden reutilizarse. La memoria ocupada puede corresponder al sistema operativo, a una aplicación activa, a servicios en segundo plano o a datos almacenados temporalmente en caché. Cuando hace falta memoria para una tarea importante, Android puede recuperar recursos de caché, pedir a ciertos procesos que reduzcan su consumo o, si la presión es alta, finalizar procesos menos prioritarios. Esto permite mantener recursos suficientes para las tareas esenciales.

El espacio disponible del almacenamiento interno se administra de otra manera. En él se guardan archivos y aplicaciones de forma permanente. Cuando se llena, puede ser más difícil instalar aplicaciones, descargar actualizaciones o guardar fotografías y videos. Xiaomi recomienda revisar las categorías que ocupan espacio y eliminar selectivamente archivos o aplicaciones que ya no se necesitan, comprobando antes que los archivos importantes estén respaldados.

## Diferencia entre memoria RAM y almacenamiento

| Característica | Memoria RAM | Almacenamiento interno |
|---|---|---|
| Función principal | Mantiene datos que el sistema y las apps necesitan durante la ejecución. | Conserva archivos, aplicaciones y datos a largo plazo. |
| Persistencia | Es temporal; su contenido de trabajo cambia mientras se usa el teléfono. | Los datos se conservan aunque el dispositivo se apague. |
| Ejemplo | Mantener una app abierta y cambiar a otra. | Guardar fotos, videos, documentos y aplicaciones instaladas. |
| Cuando escasea | Puede haber recargas de apps o cierre de procesos en segundo plano. | Puede faltar espacio para descargas, actualizaciones o nuevas aplicaciones. |

## Aplicación en Xiaomi HyperOS

Xiaomi HyperOS es el sistema operativo de Xiaomi para sus dispositivos compatibles. Como sistema basado en Android en los teléfonos, utiliza los mecanismos de administración de memoria de esa plataforma junto con ajustes y funciones que pueden variar según el modelo, la versión del sistema y la región. Por ello, no todas las opciones de memoria están disponibles de la misma manera en todos los equipos.

Una función relacionada es la Extensión de memoria. Según la documentación de soporte de Xiaomi, esta opción utiliza parte del almacenamiento disponible y se apoya en zRAM para ayudar cuando la memoria es limitada. Su disponibilidad y la cantidad que puede asignarse dependen de las especificaciones del dispositivo. Esta función no convierte físicamente el almacenamiento en RAM de la misma velocidad: usa recursos de almacenamiento y compresión, por lo que el comportamiento no es idéntico al de la RAM física.

Otra parte de la administración consiste en gestionar aplicaciones en segundo plano. Android prioriza los procesos según su importancia para el usuario y el sistema. Si la memoria disponible es insuficiente, el mecanismo de bajo nivel de memoria puede terminar primero procesos menos esenciales para liberar recursos y mantener el dispositivo operativo. Como resultado, una aplicación que se dejó en segundo plano podría volver a cargarse al abrirla de nuevo.

En el almacenamiento, el usuario puede revisar qué ocupa espacio desde los ajustes del teléfono y, según el modelo, usar las herramientas de limpieza de Xiaomi. Es recomendable revisar los archivos sugeridos antes de borrarlos y evitar eliminar datos de aplicaciones sin saber qué contienen. Mantener espacio libre facilita guardar contenido y realizar actualizaciones, aunque no sustituye la función de la RAM.

## Diagrama de la administración de memoria

![Figura 1. Esquema general de la administración de memoria en Xiaomi HyperOS. Fuente: elaboración propia con base en documentación de Android y Xiaomi.](img_1.png)


