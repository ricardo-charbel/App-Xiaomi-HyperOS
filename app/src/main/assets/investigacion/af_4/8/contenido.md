# Intrusos y autenticación
### ¿Qué es un intruso y el acceso no autorizado?

Un intruso es cualquier entidad que obtiene o intenta obtener acceso a un sistema informático, red o dispositivo móvil sin la debida autorización ni los privilegios necesarios. Las formas de acceso no autorizado incluyen la explotación de vulnerabilidades del sistema, ataques de fuerza bruta contra credenciales, suplantación de identidad y el aprovechamiento físico de equipos desatendidos.

### Mecanismos de autenticación

La autenticación es el proceso fundamental mediante el cual el sistema verifica la identidad de un usuario o proceso antes de conceder el acceso a los recursos. Los métodos principales son:

-   **Contraseña:** Secuencia de caracteres alfanuméricos configurada por el usuario. Es el método más tradicional, aunque susceptible a ataques si es débil o reutilizada.
    
-   **PIN (Número de Identificación Personal):** Código numérico de longitud variable empleado habitualmente para el desbloqueo rápido de dispositivos móviles.
    
-   **Biometría:** Validación basada en características físicas únicas del usuario, tales como la huella dactilar, el reconocimiento facial o el escaneo de iris. Ofrece un alto nivel de seguridad y comodidad al no requerir memorización.
    
-   **Autenticación multifactor (MFA):** Requerimiento de dos o más factores independientes de diferentes categorías (algo que sabes, algo que tienes y algo que eres) para garantizar que el acceso sea legítimo.
    

## Aplicación en HyperOS

### Mecanismos de bloqueo y protección en Xiaomi/HyperOS

En los dispositivos móviles equipados con **Xiaomi HyperOS**, la autenticación y la defensa frente a intrusos se gestionan mediante estrictas capas de seguridad integradas en el núcleo y el hardware:

-   **Biometría y encriptación local:** HyperOS gestiona los datos de huella dactilar y reconocimiento facial en un entorno de hardware seguro (TEE - Trusted Execution Environment), evitando que las aplicaciones de terceros accedan directamente a los biométricos.
    
-   **Bloqueo avanzado y contraseñas de Privacidad:** Permite establecer códigos PIN complejos, patrones o contraseñas alfanuméricas combinadas, además de bloquear aplicaciones individuales o chats sensibles.
    
-   **Segundo Espacio (Second Space):** Mecanismo de aislamiento que permite crear un perfil completamente independiente dentro del mismo dispositivo Xiaomi, protegido por credenciales separadas para impedir que intrusos o usuarios no autorizados visualicen información personal.
    
-   **Protección contra robos (Mi Cloud):** Funciones de bloqueo remoto y localización que impiden el formateo o la reutilización del dispositivo por intrusos en caso de pérdida o robo físico.


