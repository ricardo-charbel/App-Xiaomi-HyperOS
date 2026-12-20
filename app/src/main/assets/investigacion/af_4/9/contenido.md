# Niveles y medidas de seguridad
## Definición conceptual

Los niveles de seguridad informática son los ámbitos en los que se aplican medidas para proteger dispositivos, redes, cuentas e información. Pueden estudiarse desde el usuario individual, la infraestructura de red y las organizaciones. Una medida de seguridad es una práctica, una configuración o un mecanismo tecnológico que busca reducir la probabilidad o el impacto de accesos no autorizados, pérdida de información y otras amenazas.

La protección no depende de una sola herramienta. Para que sea efectiva, es necesario combinar controles preventivos, controles de detección y acciones de respuesta. Este enfoque se relaciona con el Marco de Ciberseguridad 2.0 del NIST, que organiza la gestión de riesgos en seis funciones: gobernar, identificar, proteger, detectar, responder y recuperar (NIST, s. f.).

## Niveles de seguridad

### Seguridad del usuario individual

Se refiere a las medidas aplicadas directamente en un teléfono o cuenta personal. Su objetivo es impedir accesos indebidos y reducir la exposición de datos como fotografías, contactos, ubicaciones y documentos. Incluye mantener el dispositivo actualizado, usar bloqueo de pantalla, proteger las cuentas con métodos de autenticación apropiados y revisar los permisos solicitados por las aplicaciones.

Un principio importante es el **mínimo privilegio**: una aplicación solo debería recibir los permisos que necesita para cumplir su función. Por ejemplo, una aplicación de notas no tendría por qué disponer permanentemente de acceso al micrófono o a la ubicación. En dispositivos compatibles, estos permisos pueden modificarse para permitir el acceso únicamente durante el uso, solicitarlo cada vez o denegarlo (Xiaomi, s. f.-a; Google, s. f.-a).

### Seguridad de las redes

Este nivel protege las comunicaciones entre el dispositivo, el router y los servicios a los que se conecta. Entre las medidas recomendadas se encuentran utilizar redes Wi-Fi legítimas y cifradas, mantener actualizado el router y evitar compartir información sensible mediante servicios que no sean confiables. Cuando los equipos lo permiten, WPA3 aporta un mecanismo de protección Wi-Fi más reciente; también pueden existir configuraciones WPA2 seguras (Xiaomi, s. f.-b).

Una red pública no necesariamente es maliciosa, pero puede presentar más riesgos que una conexión privada administrada. Antes de ingresar datos importantes, conviene comprobar que se está accediendo al servicio auténtico y que la conexión del sitio o aplicación es segura.

### Seguridad de las empresas

Las organizaciones deben proteger simultáneamente usuarios, aplicaciones y datos institucionales. Para ello pueden establecer políticas de contraseñas y acceso, administrar qué aplicaciones se instalan, mantener actualizados sus equipos, separar información laboral y personal y definir procedimientos ante incidentes.

En el ecosistema Android existen soluciones de administración empresarial que permiten aplicar políticas a dispositivos o perfiles de trabajo. Sin embargo, la disponibilidad y el alcance de estas capacidades en un teléfono con Xiaomi HyperOS se deben **verificar según modelo, versión, configuración y solución empresarial utilizada**. No corresponde afirmar que todos los equipos Xiaomi cuentan automáticamente con administración corporativa (Google for Developers, s. f.).

![Figura 1. Medidas de seguridad en los ámbitos individual, de red y empresarial. Fuente: elaboración propia.](img_1.png)

## Medidas preventivas, de detección y de respuesta

| Tipo de control | Finalidad | Ejemplos |
|---|---|---|
| Preventivo | Reducir la posibilidad de un incidente. | Instalar actualizaciones, limitar permisos, proteger cuentas y utilizar Wi-Fi cifrado. |
| Detección | Identificar situaciones que puedan indicar un problema. | Revisar alertas, consultar actividad inusual y analizar aplicaciones potencialmente dañinas. |
| Respuesta | Actuar cuando se descubre un riesgo o incidente. | Retirar permisos, eliminar una aplicación dañina, cambiar contraseñas y notificar al responsable de seguridad. |

Los tres tipos de control se complementan. Aunque se utilicen herramientas preventivas, es necesario revisar las advertencias del sistema y saber qué hacer si aparece una amenaza. Google Play Protect, cuando está disponible, analiza aplicaciones y puede avisar, bloquear o retirar aplicaciones potencialmente dañinas (Google, s. f.-b).

![Figura 2. Relación entre prevención, detección y respuesta. Fuente: elaboración propia.](img_2.png)

## Aplicación de las medidas en Xiaomi HyperOS

### Permisos de aplicaciones
En dispositivos Xiaomi compatibles, el usuario puede consultar los permisos desde **Ajustes > Seguridad y privacidad > Privacidad > Administrador de permisos**. Otra ruta documentada en determinados modelos es **Ajustes > Aplicaciones > Permisos**. Los nombres y rutas dependen del modelo y la versión instalada (Xiaomi, s. f.-a). Se recomienda revisar especialmente los accesos a ubicación, cámara, micrófono, contactos y archivos.

### Actualizaciones del sistema
Las actualizaciones pueden corregir errores y vulnerabilidades. En modelos compatibles, se buscan desde **Ajustes > Acerca del teléfono > Xiaomi HyperOS > Buscar actualizaciones**. También puede existir una opción para descargar e instalar actualizaciones automáticamente. La frecuencia y disponibilidad de los parches depende del dispositivo y de las políticas del fabricante (Xiaomi, s. f.-c; Xiaomi Security Center, s. f.).

### Protección de cuentas
Es importante emplear contraseñas diferentes para cada cuenta y activar una verificación adicional cuando el servicio la ofrezca. Por ejemplo, la Cuenta de Google permite la verificación en dos pasos; esta es una protección de la cuenta y no debe confundirse con una función exclusiva de HyperOS (Google, s. f.-c).

### Conexiones y aplicaciones confiables
Conviene comprobar el nombre de la red antes de conectarse, desconfiar de enlaces inesperados y obtener aplicaciones de fuentes confiables. En dispositivos con Google Play, es recomendable mantener activado Play Protect y revisar sus alertas. Estas medidas reducen riesgos, pero no garantizan una protección absoluta.

### Administración de equipos de trabajo
En un entorno institucional, la separación de datos personales y laborales puede realizarse mediante soluciones Android Enterprise cuando el dispositivo y el administrador las admiten. Estas políticas no se administran desde una aplicación educativa sobre HyperOS, sino desde herramientas empresariales configuradas por la organización.
