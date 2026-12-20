# Sistemas operativos de red

## Definición

Un sistema operativo de red (NOS) está diseñado principalmente para dar soporte a estaciones de trabajo y computadoras conectadas en una red de área local (LAN). Su papel es ofrecer servicios básicos de red y atender varias solicitudes a la vez en un entorno multiusuario.

![Figura 1. Ilustración de red global interconectada mediante personas y dispositivos.](img_1.png)

En términos sencillos, es el software que coordina cómo varios equipos comparten recursos: archivos, impresoras y cuentas de usuario.

Un sistema operativo común administra un solo equipo; uno de red agrega la coordinación entre varios. Sus funciones principales son:

* **Controlar el acceso a los recursos:** decide quién entra a qué archivo o servicio mediante cuentas y permisos.
* **Compartir recursos:** archivos, impresoras y aplicaciones.
* **Administrar usuarios y seguridad:** altas y bajas de usuarios, autenticación y protección de datos.
* **Monitorear la red:** detectar y resolver fallas.

![Figura 2. Funciones principales de un sistema operativo de red. Fuente: elaboración propia con base en TechTarget (s. f.).](img_2.png)

**Se clasifican en dos tipos:**

| Tipo | Cómo funciona | Uso típico |
|---|---|---|
| Punto a punto (P2P) | Todos los equipos tienen el mismo nivel; cada uno comparte y consume recursos | Red doméstica o de oficina pequeña |
| Cliente/servidor | Un servidor central administra usuarios, archivos y permisos; los clientes solicitan servicios | Empresas y universidades |

![Figura 3. Modelos de sistemas operativos de red: punto a punto y cliente/servidor. Fuente: elaboración propia con base en TechTarget (s. f.).](img_3.png)

**Ejemplos:** Windows Server, distribuciones Linux para servidor (Ubuntu Server, Red Hat Enterprise Linux), UNIX y Novell NetWare (histórico).

![Figura 4. Logotipo oficial de Xiaomi HyperOS.](img_4.png)

## Aplicación en Xiaomi HyperOS

HyperOS no es un sistema operativo de red tradicional: comparte con ellos ideas como el control de acceso y el intercambio de archivos, pero a escala de dispositivos personales.

### Qué aplica

* **Conectividad:** HyperOS, basado en Android, soporta Wi-Fi, Bluetooth y Wi-Fi Direct, que permite conectar dispositivos cercanos sin pasar por un punto de acceso.
* **Intercambio de archivos entre dispositivos:** HyperConnect es el marco de interconexión de Xiaomi para compartir archivos, controlar dispositivos y sincronizar datos.
* **Ecosistema:** HyperOS busca integrar teléfonos, tabletas, relojes, televisores y otros dispositivos de Xiaomi.
* **Control de acceso:** los permisos y el aislamiento entre apps reflejan la idea de restringir quién accede a qué recurso.

![Figura 5. HyperConnect como enlace entre dispositivos del ecosistema. Fuente: elaboración propia.](img_5.png)

### Qué no aplica o requiere aclaración

* HyperOS no es un sistema de servidor ni administra usuarios y recursos de una LAN como Windows Server.
* HyperConnect no convierte al teléfono en un servidor de red; sirve para comunicación y colaboración entre dispositivos compatibles.
* Las funciones varían según el modelo y la versión de HyperOS, por ejemplo la compatibilidad con equipos Apple.
* La app del proyecto no implementa comunicación entre dispositivos ni funciones de red: es contenido informativo y se ejecuta de forma local.

![Figura 6. Logotipo oficial de HYPERCONNECT®.](img_6.png)

![Figura 7. Comparación entre un sistema operativo de red y Xiaomi HyperOS. Fuente: elaboración propia.](img_7.png)

## Evolución

Los sistemas operativos de red surgieron porque los primeros sistemas operativos de computadora estaban pensados para un solo usuario y no para compartir recursos. Novell NetWare fue de los primeros y dominó las redes locales en los años 80 y 90 en Europa por su manejo de archivos. Hoy sus funciones están integradas en sistemas de servidor como Windows Server o Linux.

![Figura 8. Ícono de gráfico de barras con flecha en crecimiento ascendente.](img_8.png)

![Figura 9. Evolución de los sistemas operativos de red. Fuente: elaboración propia.](img_9.png)

Un NOS combina varias capas de servicio: compartición de archivos e impresoras, autenticación de usuarios, protocolos de comunicación (principalmente TCP/IP) y herramientas de administración remota. En el modelo cliente/servidor, el equipo cliente corre un sistema operativo normal y solicita servicios al servidor, que corre el NOS.

HyperOS opera en otro nivel: está pensado para que cada dispositivo funcione bien por sí mismo y se enlace con otros de la misma marca. Es más preciso decir que HyperOS utiliza servicios de red y ofrece conectividad entre dispositivos (HyperConnect), pero no que sea un sistema operativo de red. Para el proyecto, este tema aporta el contexto de cómo los dispositivos Xiaomi comparten archivos, sin afirmar que la app implemente esa función.