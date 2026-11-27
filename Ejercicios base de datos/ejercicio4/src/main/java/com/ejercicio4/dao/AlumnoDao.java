package com.ejercicio4.dao;

import com.db4o.ObjectSet;
import com.db4o.query.Query;
import com.ejercicio4.conexion.ConexionDb4o;
import com.ejercicio4.modelo.Alumno;
import com.ejercicio4.modelo.Asignatura;
import java.util.ArrayList;
import java.util.List;

public class AlumnoDao implements IDao<Alumno> {

    @Override
    public boolean insertar(Alumno alumno) {

        if (buscarPorId(alumno.getId()) != null) {
            return false;
        }

        ConexionDb4o.getInstancia()
                .getBaseDatos().set(alumno);

        ConexionDb4o.getInstancia()
                .getBaseDatos().commit();

        return true;
    }

    @Override
    public boolean eliminar(int id) {

        Alumno alumno = buscarPorId(id);

        if (alumno == null) {
            return false;
        }

        for (Asignatura asignatura : alumno.getAsignaturas()) {
            asignatura.getAlumnos()
                    .removeIf(actual -> actual.getId() == id);

            ConexionDb4o.getInstancia()
                    .getBaseDatos().set(asignatura);
        }

        ConexionDb4o.getInstancia()
                .getBaseDatos().delete(alumno);

        ConexionDb4o.getInstancia()
                .getBaseDatos().commit();

        return true;
    }

    @Override
    public boolean modificar(Alumno alumno) {

        Alumno guardado = buscarPorId(alumno.getId());

        if (guardado == null) {
            return false;
        }

        guardado.setNombre(alumno.getNombre());
        guardado.setApellidos(alumno.getApellidos());
        guardado.setAsignaturas(alumno.getAsignaturas());

        ConexionDb4o.getInstancia()
                .getBaseDatos().set(guardado);

        ConexionDb4o.getInstancia()
                .getBaseDatos().commit();

        return true;
    }

    @Override
    public Alumno buscarPorId(int id) {

        Query consulta = ConexionDb4o.getInstancia()
                .getBaseDatos().query();

        consulta.constrain(Alumno.class);
        consulta.descend("id").constrain(id);

        ObjectSet resultado = consulta.execute();

        if (resultado.hasNext()) {
            return (Alumno) resultado.next();
        }

        return null;
    }


    @Override
    public List<Alumno> buscarTodos() {

        ObjectSet resultado = ConexionDb4o.getInstancia()
                .getBaseDatos().query(Alumno.class);

        List<Alumno> alumnos = new ArrayList<>();

        while (resultado.hasNext()) {
            alumnos.add((Alumno) resultado.next());
        }

        return alumnos;
    }


    public List<Alumno> buscarPorNombreQbe(String nombre) {

        Alumno ejemplo = new Alumno();
        ejemplo.setNombre(nombre);

        ObjectSet resultado = ConexionDb4o.getInstancia()
                .getBaseDatos().get(ejemplo);

        List<Alumno> alumnos = new ArrayList<>();

        while (resultado.hasNext()) {
            alumnos.add((Alumno) resultado.next());
        }

        return alumnos;
    }
}