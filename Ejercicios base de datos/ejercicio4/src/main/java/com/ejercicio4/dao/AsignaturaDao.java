
package com.ejercicio4.dao;

import com.db4o.ObjectSet;
import com.db4o.query.Query;
import com.ejercicio4.conexion.ConexionDb4o;
import com.ejercicio4.modelo.Asignatura;
import com.ejercicio4.modelo.Alumno;
import java.util.ArrayList;
import java.util.List;

public class AsignaturaDao implements IDao<Asignatura> {

    @Override
    public boolean insertar(Asignatura asignatura) {
        if (buscarPorId(asignatura.getId()) != null) {
            return false;
        }

        ConexionDb4o.getInstancia().getBaseDatos().set(asignatura);
        ConexionDb4o.getInstancia().getBaseDatos().commit();

        return true;
    }

    @Override
    public boolean eliminar(int id) {
        Asignatura asignatura = buscarPorId(id);

        if (asignatura == null) {
            return false;
        }

        if (asignatura.getAlumnos() != null) {
            for (Alumno alumno : asignatura.getAlumnos()) {

                if (alumno.getAsignaturas() != null) {
                    alumno.getAsignaturas()
                            .removeIf(actual -> actual.getId() == id);

                    ConexionDb4o.getInstancia()
                            .getBaseDatos().set(alumno);
                }
            }
        }

        ConexionDb4o.getInstancia().getBaseDatos().delete(asignatura);
        ConexionDb4o.getInstancia().getBaseDatos().commit();

        return true;
    }

    @Override
    public boolean modificar(Asignatura asignatura) {
        Asignatura guardada = buscarPorId(asignatura.getId());

        if (guardada == null) {
            return false;
        }
        guardada.setNombre(asignatura.getNombre());
        guardada.setProfesor(asignatura.getProfesor());
        guardada.setCurso(asignatura.getCurso());
        guardada.setAlumnos(asignatura.getAlumnos());

        ConexionDb4o.getInstancia().getBaseDatos().set(guardada);
        ConexionDb4o.getInstancia().getBaseDatos().commit();

        return true;
    }

    @Override
    public Asignatura buscarPorId(int id) {
        Query consulta = ConexionDb4o.getInstancia()
                .getBaseDatos().query();

        consulta.constrain(Asignatura.class);
        consulta.descend("id").constrain(id);

        ObjectSet resultado = consulta.execute();

        if (resultado.hasNext()) {
            return (Asignatura) resultado.next();
        }

        return null;
    }

    @Override
    public List<Asignatura> buscarTodos() {
        ObjectSet resultado = ConexionDb4o.getInstancia()
                .getBaseDatos().query(Asignatura.class);

        List<Asignatura> asignaturas = new ArrayList<>();

        while (resultado.hasNext()) {
            asignaturas.add((Asignatura) resultado.next());
        }

        return asignaturas;
    }

    public List<Asignatura> buscarPorCursoSoda(int idCurso) {

        Query consulta = ConexionDb4o.getInstancia().getBaseDatos().query();

        consulta.constrain(Asignatura.class);
        consulta.descend("curso").descend("id").constrain(idCurso);

        ObjectSet resultado = consulta.execute();

        List<Asignatura> asignaturas = new ArrayList<>();

        while (resultado.hasNext()) {
            asignaturas.add((Asignatura) resultado.next());
        }

        return asignaturas;
    }
}
