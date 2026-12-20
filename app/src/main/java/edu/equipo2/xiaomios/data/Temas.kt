package edu.equipo2.xiaomios.data

// Los temas son guardados como información de clases de la aplicación
data class Tema(
    var Nombre: String = "Sin Nombre",
    var Etapa: Int = 1,             // Etapa representa el número de la fundamental que categoriza a este tema
    var Seccion: Int = 1,           // Sección de la Investigación que cubre con base a la Etapa
    var Miniatura: Boolean = false  // Activa la miniatura para visualizar en el menu principal de Investigación
)

// Lista de temas de la investigación
val ListaTemas = listOf<Tema>(
    Tema("Linea del Tiempo", 6, 1, true),

    // Actividad Fundamental 1
    Tema("Introducción a la Arquitectura del Sistema Operativo", 1,1, true),
    Tema("Definición de Sistemas Operativo", 1, 2, true),
    Tema("Componentes del Sistema Operativo", 1, 3, true),
    Tema("Manejo de recursos y partes del Sistema Operativo", 1, 4, true),
    Tema("Terminología básica y partes de gestión", 1, 5, true),

    // Actividad Fundamental 2
    Tema("Multitarea y Concurrencia", 2, 6, true),
    Tema("Modelos de Programación Concurrente", 2, 7, true),
    Tema("Características y ventajas de la ejecución concurrente", 2, 8, true),
    Tema("Procesos concurrentes, estados y transiciones", 2, 9, true),
    Tema("Interacciones entre Procesos", 2, 10, true),

    // Actividad Fundamental 3
    Tema("Gestión de Memoria De los Entornos de Escritorio a Xiaomi HyperOS", 3, 1, true),
    Tema("Gestión de Memoria y Sistema de Archivos", 3,2,true),
    Tema("Sistemas Operativos de Red", 3, 3, true),
    Tema("Administración de Memoria", 3, 4, true),
    Tema("Problemas de memoria y archivos", 3, 5, true),

    // Actividad Fundamental 4
    Tema("Fundamentos de Seguridad y Objetivos de la Prevención", 4, 6, true),
    Tema("Tipos de Malware", 4, 7, true),
    Tema("Intrusos y autenticación", 4, 8, true),
    Tema("Niveles y medidas de seguirdad", 4, 9, true),
    Tema("Riesgos, prevención y recuperación", 4, 10, true),

    // Adicional
    Tema("Conclusion General y Conclusiones Individuales", 5, 1, false),
    Tema("Referencias", 5, 2, false)
)