package com.ejercicio2.menu;

import com.ejercicio2.utils.Entrada;

public class MenuAcademia {
    private final String gestor;
    private final MenuAlumno menuAlumno;
    private final MenuProfesor menuProfesor;
    private final MenuCurso menuCurso;
    private final MenuAula menuAula;
    private final MenuAsignatura menuAsignatura;
    private final MenuMatricula menuMatricula;
    private final MenuHorario menuHorario;

    public MenuAcademia(String gestor) {
        this.gestor = gestor;
        menuAlumno = new MenuAlumno(gestor);
        menuProfesor = new MenuProfesor(gestor);
        menuCurso = new MenuCurso(gestor);
        menuAula = new MenuAula(gestor);
        menuAsignatura = new MenuAsignatura(gestor);
        menuMatricula = new MenuMatricula(gestor);
        menuHorario = new MenuHorario(gestor);
    }

    public void mostrar() {
        int opcion;
        do {
            System.out.println("\n Academia");
            System.out.println("Gestor actual: " + gestor);
            System.out.println("1. Alumnos\n2. Profesores\n3. Cursos\n4. Aulas\n5. Asignaturas\n6. Matrículas\n7. Horarios\n0. Volver");
            opcion = Entrada.leerEntero("Opción: ");
            switch (opcion) {
                case 1 -> menuAlumno.mostrar();
                case 2 -> menuProfesor.mostrar();
                case 3 -> menuCurso.mostrar();
                case 4 -> menuAula.mostrar();
                case 5 -> menuAsignatura.mostrar();
                case 6 -> menuMatricula.mostrar();
                case 7 -> menuHorario.mostrar();
                case 0 -> System.out.println("Volviendo al menú anterior...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }
}
