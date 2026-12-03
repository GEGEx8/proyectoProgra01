**Yo vs Yo**

  Es un libro intercativo de preguntas relacionadas al manejo de tiempo de un estudiante conforme avanza una semana llena de responsabilidades, necesidades, quereres y distracciones.
 
  Este libro lo vamos a hacer debido a que la procrastinación y no saber cómo acomodar el tiempo cuanto se trata de estudios es una problemática que les sucede a muchos estudiantes por eso este libro va dirigido a los estudiantes mejorar a lo largo de la actividad buscamos colores que representan el estudio como lo es el verde en la pizarra y tratamos de usar colores cálidos para una sensación de comodidad y confianza a lo largo del recorrido para al final mostrar el desempeño y una autoevaluación.

El proyecto Yo vs Yo (proyectoProgra, versión 1.0-SNAPSHOT) fue desarrollado en lenguaje Java utilizando el gestor de construcción Apache Maven y el entorno de desarrollo Apache NetBeans IDE. 

* Versión de Java: JDK 25 (configurado en pom.xml mediante la propiedad <maven.compiler.release>25</maven.compiler.release> y codificación de fuentes UTF-8). 
* Interfaz gráfica: Biblioteca estándar Java Swing / AWT (javax.swing, java.awt), complementada con la librería AbsoluteLayout-SNAPSHOT.jar ubicada en el repositorio local lib/unknown/binary/AbsoluteLayout/SNAPSHOT/. 
* Requisitos de hardware y sistema: Sistema operativo Windows, Linux o macOS con Java Runtime Environment (JRE/JDK 25) instalado, mínimo 4 GB de RAM y resolución de pantalla recomendada de 1280720 píxeles o superior para visualizar correctamente las ventanas (970 x 470 px en GUI_Libro) 

El código fuente sigue una arquitectura modular organizada en paquetes dentro de src/main/java y recursos estáticos en src/main/resources: 
* main: Contiene el punto de entrada de la aplicación (Principal.java) y una clase prototipo inicial de menú (menu.java). 
* modulo: Contiene la lógica de negocio, entidades del dominio y gestión de datos (Libro.java, BancoActividades.java, dia.java, Actividad.java, Evaluacion.java, Jugador.java). 
modulo.Actividades: Subpaquete que agrupa las implementaciones concretas de actividades educativas (ActividadSeleccionUnica.java, ActividadVerdadFalso.java, ActividadRespuestaCorta.java). 
* controlador: Contiene los controladores encargados de escuchar eventos de la interfaz y coordinar el modelo con las vistas (Controlador.java, ControladorLibro.java, ControladorPersonaje.java, ControladorResultados.java). 
* vista: Contiene los formularios gráficos JFrame diseñados en Swing junto con sus archivos de diseño .form (GUI_MenuPrincipal.java, GUI_Registro.java, GUI_Personaje.java, GUI_MenuNiveles.java, GUI_Libro.java, GUI_resultados.java). 
resources/images: Almacena las imágenes integradas en el proyecto (estu.jpg y contedxtoLunes.png). 

El sistema emplea estructuras de datos estáticas y dinámicas acordes con la naturaleza de cada información: 
* Arreglo unidimensional de objetos (dia[] dias en Libro.java): Arreglo de longitud fija (new dia[5]) donde cada índice (0 a 4) corresponde a un día hábil de la semana (Lunes a Viernes), permitiendo acceso directo en tiempo constante $O(1)$ mediante getDia(int indice) e iniciarEnDia(int indiceDia). 
* Arreglo bidimensional (String[][] agenda en Libro.java y Jugador.java): Matriz de new String[5][2] en Libro.java que modela los 5 días de la semana por 2 bloques diarios ([i][0] para Mañana y [i][1] para Tarde), inicializada con "Libre" en limpiarAgenda() y gestionada por asignarAgenda(int indiceDia, int bloque, String actividadTexto).
* Arreglos unidimensionales de cadenas (String[] opciones y String[] palabrasClave): Utilizados en ActividadSeleccionUnica.java para almacenar las alternativas de respuesta y en ActividadRespuestaCorta.java para almacenar las palabras clave válidas. 
* Lista dinámica de objetos (ArrayList<Actividad> actividades en dia.java): Colección dinámica que almacena polimórficamente instancias de las distintas subclases de Actividad pertenecientes a cada capítulo diario. 
* Lista dinámica de registro (ArrayList<String> historialDecisiones en Libro.java): Bitácora cronológica que crece dinámicamente cada vez que el estudiante evalúa una actividad en evaluarRespuesta(String), almacenando el día, número de actividad y resultado ("Acierto" o "Error"). 
* main.Principal: Clase de arranque que contiene el método main(String[] args), instancia Controlador e invoca con.iniciar() para desplegar el menú principal. 
* modulo.Evaluacion (Interfaz): Define el contrato común de evaluación (boolean evaluar(String respuestaUsuario) y String obtenerRetroalimentacion()). 
* modulo.Actividad (Clase abstracta): Implementa Evaluacion y encapsula los atributos comunes de toda actividad (enunciado, explicacionEducativa, respondida, acierto), además de la lógica base de obtenerRetroalimentacion(). 
* modulo.Actividades.ActividadSeleccionUnica / ActividadVerdadFalso / ActividadRespuestaCorta: Subclases concretas que heredan de Actividad y sobrescriben @Override evaluar(String respuestaUsuario) según la mecánica de cada pregunta. 
* modulo.dia: Representa cada capítulo diario de la semana (Lunes a Viernes) con su nombreDia, objetivoAprendizaje, narracion y su lista de actividades (agregarActividad(Actividad)). 
* modulo.BancoActividades: Clase constructora de contenido que fabrica y retorna los 5 objetos dia (crearLunes(), crearMartes(), crearMiercoles(), crearJueves(), crearViernes()) con 3 actividades cada uno (15 actividades en total). 
* modulo.Libro: Núcleo del modelo; administra la navegación entre días y actividades (siguienteActividad(), anteriorActividad(), iniciarEnDia(int)), la evaluación polimórfica (evaluarRespuesta(String)), el cálculo de rendimiento (calcularPorcentaje()), la agenda semanal (asignarAgenda(...)) y el historial. 
* modulo.Jugador: Modela al usuario/estudiante con su nombre, métricas de avance (avanceProyecto, preparacionExposicion, acuerdoCumplido) y estructura de horario. 
* controlador.Controlador: Controlador principal que gestiona la navegación entre GUI_MenuPrincipal, GUI_Registro, GUI_Personaje y GUI_MenuNiveles, además de actualizar la barra de progreso y consultar historial/estadísticas. 
* controlador.ControladorLibro y controlador.ControladorResultados: Gestionan respectivamente la resolución de actividades en GUI_Libro (evaluarActividad(), avanzarActividad()) y el reporte final de desempeño en GUI_resultados (cargarDatosFinales(), reiniciarTodo()).

    Documentacion: https://docs.google.com/document/d/1ahEBIDd-t5DHdKy9CXTaQuCErz1R9gmmgSPWhgnumOU/edit?usp=sharing
