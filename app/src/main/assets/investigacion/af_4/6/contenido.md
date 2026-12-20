# Fundamentos de Seguridad y Objetivos de Prevención

En la arquitectura de sistemas operativos modernos, la seguridad define los mecanismos que controlan el acceso de los procesos y usuarios a los recursos del sistema.

El diseño de un entorno operativo seguro se fundamenta en la garantía de tres objetivos primarios de protección:

-   **Confidencialidad:** Garantiza que los objetos informáticos (datos, archivos, espacios de dirección de memoria) sean accesibles únicamente por los sujetos (usuarios, procesos) expresamente autorizados mediante dominios de protección y políticas de acceso.
    
-   **Integridad:** Mantiene la exactitud y totalidad de los datos y componentes del sistema. Asegura que los archivos, estructuras del núcleo (*kernel*) y configuraciones no sufran modificaciones no autorizadas, alteración maliciosa o corrupción.
    
-   **Disponibilidad:** Asegura que los servicios del sistema, las interfaces de red y los recursos de procesamiento permanezcan operativos y accesibles para las solicitudes legítimas, evitando la saturación, interrupción o denegación del servicio.
    

## Taxonomía de Amenazas y Software Malicioso

Las amenazas informáticas representan cualquier condición o evento capaz de vulnerar los objetivos de protección mediante el aprovechamiento de un fallo de diseño, error de implementación o configuración en el sistema operativo.

### Malware 

Término genérico que engloba a todo programa, código o conjunto de instrucciones ejecutables desarrollado intencionadamente para alterar el comportamiento normal de un equipo, realizar acciones no autorizadas, extraer información sensible o deteriorar el rendimiento sin el consentimiento explícito del administrador del sistema.

### Virus Informático

Código malicioso que requiere la presencia de un **programa o archivo anfitrión** (_host_) para existir e infectar.

-   **Mecanismo:** Insertan su propio código en archivos ejecutables o sectores de arranque del sistema.
    
-   **Propagación:** Depende de la **intervención del usuario** o la ejecución explícita del programa infectado para activarse y alojarse en la memoria, desde donde busca otros ejecutables locales para continuar la cadena de infección.
    

### Gusano

Programa malicioso autónomo diseñado para propagarse a través de redes de computadoras sin necesidad de alterar archivos anfitriones.

-   **Mecanismo:** Explota vulnerabilidades en servicios de red, puertos abiertos o protocolos de comunicación.
    
-   **Propagación:**  **No requiere intervención humana**. Inicia procesos independientes que escanean la red en busca de otros nodos vulnerables para replicarse y enviarse automáticamente a través de la infraestructura.
    

### Matriz Comparativa de Vectores de Amenaza
| Criterio | Virus | Gusano | Malware |
|---|---|---|---|
| **Dependencia de un archivo** | Requisito obligatorio (archivo huésped). | Autoconfina su propio código (autónomo). | Depende del tipo específico. |
| **Vector de activación** | Ejecución explícita por parte del usuario. | Automatizada a través de puertos/redes. | Automatizada a través de puertos/redes. |
| **Impacto Primario** | Corrupción de archivos y sectores locales. | Consumo intensivo de ancho de banda y memoria. | Compromiso general de confidencialidad, integridad y disponibilidad. |


## Vector de Impacto en el ecosistema HyperOS

HyperOS se compone de un núcleo basado en Linux acoplado a la capa de abstracción de hardware y microcontroladores mediante la arquitectura de interconexión Xiaomi Vela. Aunque implementa mecanismos de aislamiento de procesos e identificadores de usuario heredados del entorno Linux/Android, existen vectores específicos donde el malware puede comprometer el sistema.

### Abuso de Permisos e Inyección por Sideloading

El malware distribuido mediante archivos paquetes (.APK) fuera de la tienda oficial puede solicitar privilegios elevados, especialmente el **Servicio de Accesibilidad** y la **Superposición de Pantalla**. Al obtenerlos, un troyano o virus puede capturar pulsaciones de teclado, interceptar tokens de autenticación de dos factores o inyectar interfaces falsas sobre aplicaciones bancarias para sustraer credenciales.

### Propagación Lateral en Dispositivos IoT

Dado que HyperOS actúa como sistema unificado para dispositivos del hogar inteligente (cámaras, sensores, pasarelas de enlace), un **gusano** que logre infectar la red Wi-Fi o vulnerar el protocolo de comunicación de Xiaomi Vela puede desplazarse de manera lateral. Esto permite tomar el control de nodos secundarios IoT, alterando reglas de domótica o convirtiendo los dispositivos en redes de bots para ataques distribuidos.

### Agotamiento de Recursos y Degradación

El malware orientado a la minería de criptomonedas o a la generación de tráfico publicitario engañoso (*adware*) ejecuta hilos en segundo plano sobre el núcleo de HyperOS. Esto genera la saturación de los hilos de ejecución de la CPU, un sobrecalentamiento del módulo térmico, degradación prematura de la batería y fallos de respuesta en el planificador de procesos del sistema.