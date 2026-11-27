package com.ejercicio2.factory;

import com.ejercicio2.dao.AlumnoDao;
import com.ejercicio2.dao.AsignaturaDao;
import com.ejercicio2.dao.AulaDao;
import com.ejercicio2.dao.CursoDao;
import com.ejercicio2.dao.HorarioDao;
import com.ejercicio2.dao.MatriculaDao;
import com.ejercicio2.dao.ProfesorDao;
import com.ejercicio2.iFace.IDao;

public class DaoFactory {

    public enum DaoType {
        ALUMNO,
        ASIGNATURA,
        AULA,
        CURSO,
        PROFESOR,
        MATRICULA,
        HORARIO
    }

    // gestor: "DERBY", "HSQLDB" o "H2"
    @SuppressWarnings("unchecked")
    public static <T, V> IDao<T, V> getDao(DaoType daoType, String gestor) {
        return (IDao<T, V>) switch (daoType) {
            case ALUMNO -> new AlumnoDao(gestor);
            case ASIGNATURA -> new AsignaturaDao(gestor);
            case AULA -> new AulaDao(gestor);
            case CURSO -> new CursoDao(gestor);
            case PROFESOR -> new ProfesorDao(gestor);
            case MATRICULA -> new MatriculaDao(gestor);
            case HORARIO -> new HorarioDao(gestor);
        };
    }
}
