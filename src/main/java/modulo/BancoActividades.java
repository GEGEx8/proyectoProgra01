/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modulo;

import modulo.Actividades.ActividadRespuestaCorta;
import modulo.Actividades.ActividadSeleccionUnica;
import modulo.Actividades.ActividadVerdadFalso;

/**
 *
 * @author arlen
 */
public class BancoActividades {

    public dia crearLunes() {
        dia lunes = new dia(
                "Lunes",
                "Objetivo: Dividir entregas grandes y organizar bloques de inicio desde el primer día.",
                "Arranca la semana en la U. Te asignan un proyecto de programación para entregar el viernes y tienes dos cursos más."
        );

        // Actividad 1: Selección Única
        lunes.agregarActividad(new ActividadSeleccionUnica(
                "1. Acabas de salir de clase y el proyecto se entrega el viernes. ¿Qué decides hacer hoy lunes?",
                "Dividir un proyecto en tareas pequeñas desde el día 1 reduce la ansiedad y evita bloqueos el jueves.",
                new String[]{
                    "Dejarlo para el jueves porque todavía falta mucho tiempo.",
                    "Dividir el proyecto en módulos y programar el primer bloque hoy.",
                    "Abrir la computadora pero pasar 3 horas viendo videos antes de empezar."
                },
                1
        ));

        // Actividad 2: Verdadero / Falso
        lunes.agregarActividad(new ActividadVerdadFalso(
                "2. Verdadero o Falso: Esperar a sentir 'ganas o inspiración' antes de iniciar una tarea difícil es una estrategia efectiva.",
                "La motivación suele aparecer después de empezar, no antes. Iniciar con 10 minutos rompe la inercia.",
                false
        ));

        // Actividad 3: Respuesta Corta
        lunes.agregarActividad(new ActividadRespuestaCorta(
                "3. Escribe el nombre de la técnica de estudio que divide el tiempo en 25 minutos de enfoque y 5 de descanso:",
                "La técnica Pomodoro mantiene la concentración alta y evita el agotamiento mental.",
                new String[]{"pomodoro"}
        ));

        return lunes;
    }

    public dia crearMartes() {
        dia martes = new dia(
                "Martes",
                "Objetivo: Identificar distractores digitales y proteger los bloques de estudio profundo.",
                "Es martes por la tarde. Tienes un bloque de 2 horas libres para avanzar código, pero tu teléfono no deja de sonar."
        );

        // Actividad 4: Selección Única
        martes.agregarActividad(new ActividadSeleccionUnica(
                "4. Mientras programas te llegan mensajes del grupo de amigos. ¿Cuál es la mejor decisión?",
                "Cada interrupción cuesta entre 10 y 15 minutos para recuperar el nivel profundo de concentración.",
                new String[]{
                    "Responder cada mensaje al instante mientras escribes código.",
                    "Activar el modo No Molestar durante tu bloque de 45 minutos y revisar después.",
                    "Dejar una serie reproduciéndose de fondo para acompañar."
                },
                1
        ));

        // Actividad 5: Verdadero / Falso
        martes.agregarActividad(new ActividadVerdadFalso(
                "5. Verdadero o Falso: Hacer multitarea entre estudiar y revisar redes sociales aumenta el tiempo que tardas en terminar.",
                "El cerebro no hace dos tareas cognitivas a la vez; cambia de contexto rápido y comete más errores.",
                true
        ));

        // Actividad 6: Respuesta Corta
        martes.agregarActividad(new ActividadRespuestaCorta(
                "6. ¿Qué acción debes aplicar a las notificaciones del celular antes de iniciar una sesión de estudio?",
                "Silenciar o desactivar notificaciones elimina los disparadores externos de procrastinación.",
                new String[]{"silenciar", "apagar", "desactivar", "no molestar", "quitar"}
        ));

        return martes;
    }

    public dia crearMiercoles() {
        dia miercoles = new dia(
                "Miércoles",
                "Objetivo: Priorizar tareas urgentes e importantes a mitad de semana.",
                "Mitad de semana. Tienes un quiz mañana jueves y el avance del proyecto para el viernes."
        );

        // Actividad 7: Selección Única
        miercoles.agregarActividad(new ActividadSeleccionUnica(
                "7. Te invitan a salir toda la tarde del miércoles, pero mañana tienes quiz. ¿Qué haces?",
                "Cumplir primero las responsabilidades urgentes te permite descansar sin culpa después.",
                new String[]{
                    "Ir toda la tarde y estudiar a las 2:00 a.m.",
                    "No estudiar para el quiz y confiar en la suerte.",
                    "Completar primero tu repaso del quiz y luego salir un tiempo definido."
                },
                2
        ));

        // Actividad 8: Verdadero / Falso
        miercoles.agregarActividad(new ActividadVerdadFalso(
                "8. Verdadero o Falso: Hacer primero las tareas triviales y dejar lo más importante para el final reduce el estrés.",
                "Postergar la tarea clave genera estrés acumulativo durante todo el día.",
                false
        ));

        // Actividad 9: Respuesta Corta
        miercoles.agregarActividad(new ActividadRespuestaCorta(
                "9. Si una entrega vence mañana temprano, ¿cómo se clasifica: 'urgente' o 'postergable'?",
                "Identificar lo urgente e importante evita que las entregas se te vengan encima.",
                new String[]{"urgente"}
        ));

        return miercoles;
    }

    public dia crearJueves() {
        dia jueves = new dia(
                "Jueves",
                "Objetivo: Gestionar la energía y evitar trasnochadas innecesarias antes de la entrega.",
                "Jueves por la noche. Llevas el 85% del proyecto funcionando, pero sientes cansancio."
        );

        // Actividad 10: Selección Única
        jueves.agregarActividad(new ActividadSeleccionUnica(
                "10. Son las 11:30 p.m. del jueves y el código ya compila. ¿Qué te conviene más?",
                "El sueño consolida la memoria y te permite detectar fallos rápido a la mañana siguiente.",
                new String[]{
                    "Trasnochar hasta las 4:00 a.m. cambiando colores innecesarios.",
                    "Guardar respaldo, dormir bien y hacer una revisión final mañana temprano.",
                    "Cerrar todo sin guardar cambios."
                },
                1
        ));

        // Actividad 11: Verdadero / Falso
        jueves.agregarActividad(new ActividadVerdadFalso(
                "11. Verdadero o Falso: Dormir menos de 4 horas antes de una entrega mejora tu capacidad para resolver errores de código.",
                "La falta de sueño reduce la atención y provoca errores simples que cuestan muchos puntos.",
                false
        ));

        // Actividad 12: Respuesta Corta
        jueves.agregarActividad(new ActividadRespuestaCorta(
                "12. ¿Cuántas horas de sueño mínimas se recomiendan para rendir bien al día siguiente (7 u 8)?",
                "Dormir entre 7 y 8 horas mantiene tu capacidad de análisis y concentración.",
                new String[]{"7", "8", "siete", "ocho"}
        ));

        return jueves;
    }

    public dia crearViernes() {
        dia viernes = new dia(
                "Viernes",
                "Objetivo: Verificar entregables con margen de tiempo y evaluar hábitos semanales.",
                "Viernes, día de entrega final. Faltan pocas horas para cerrar la plataforma."
        );

        // Actividad 13: Selección Única
        viernes.agregarActividad(new ActividadSeleccionUnica(
                "13. Vas a subir el proyecto a Mediación Virtual. ¿Cuál es el procedimiento correcto?",
                "Probar el paquete final evita subir archivos incompletos o proyectos que no compilan.",
                new String[]{
                    "Subir cualquier carpeta sin probar si abre en NetBeans.",
                    "Verificar que compile, probar los casos principales y subir con tiempo de sobra.",
                    "Esperar a las 11:59 p.m. para subirlo al límite."
                },
                1
        ));

        // Actividad 14: Verdadero / Falso
        viernes.agregarActividad(new ActividadVerdadFalso(
                "14. Verdadero o Falso: Analizar en qué días procrastinaste te ayuda a planificar mejor la próxima semana.",
                "La autoevaluación convierte los errores de tiempo en mejoras reales de organización.",
                true
        ));

        // Actividad 15: Respuesta Corta
        viernes.agregarActividad(new ActividadRespuestaCorta(
                "15. Escribe una palabra que represente el hábito contrario a procrastinar (ej. disciplina, constancia, planificar):",
                "La constancia y la planificación diaria vencen la procrastinación académica.",
                new String[]{"disciplina", "constancia", "planificar", "organizar", "puntualidad", "iniciar"}
        ));

        return viernes;
    }
}
