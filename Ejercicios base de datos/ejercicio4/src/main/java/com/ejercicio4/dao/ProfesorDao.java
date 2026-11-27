
package com.ejercicio4.dao;

import com.db4o.ObjectSet;
import com.db4o.query.Query;
import com.ejercicio4.conexion.ConexionDb4o;
import com.ejercicio4.modelo.Profesor;
import com.ejercicio4.modelo.Asignatura;
import java.util.ArrayList;
import java.util.List;

public class ProfesorDao implements IDao<Profesor> {

    @Override
    public boolean insertar(Profesor profesor) {
        if (buscarPorId(profesor.getId()) != null) {
            return false;
        }

        ConexionDb4o.getInstancia().getBaseDatos().set(profesor);
        ConexionDb4o.getInstancia().getBaseDatos().commit();
        return true;
    }

    @Override
    public boolean eliminar(int id) {
        Profesor profesor = buscarPorId(id);

        if (profesor == null) {
            return false;
        }

        Query consulta = ConexionDb4o.getInstancia()
                .getBaseDatos().query();

        consulta.constrain(Asignatura.class);
        consulta.descend("profesor").descend("id").constrain(id);

        ObjectSet resultado = consulta.execute();

        if (resultado.hasNext()) {
            return false;
        }

        ConexionDb4o.getInstancia().getBaseDatos().delete(profesor);
        ConexionDb4o.getInstancia().getBaseDatos().commit();

        return true;
    }

    @Override
    public boolean modificar(Profesor profesor) {
        Profesor guardado = buscarPorId(profesor.getId());

        if (guardado == null) {
            return false;
        }

        guardado.setNombre(profesor.getNombre());
        guardado.setApellidos(profesor.getApellidos());

        ConexionDb4o.getInstancia().getBaseDatos().set(guardado);
        ConexionDb4o.getInstancia().getBaseDatos().commit();

        return true;
    }

    @Override
    public Profesor buscarPorId(int id) {
        Query consulta = ConexionDb4o.getInstancia()
                .getBaseDatos().query();

        consulta.constrain(Profesor.class);
        consulta.descend("id").constrain(id);

        ObjectSet resultado = consulta.execute();

        if (resultado.hasNext()) {
            return (Profesor) resultado.next();
        }

        return null;
    }

    @Override
    public List<Profesor> buscarTodos() {
        ObjectSet resultado = ConexionDb4o.getInstancia()
                .getBaseDatos().query(Profesor.class);

        List<Profesor> profesores = new ArrayList<>();

        while (resultado.hasNext()) {
            profesores.add((Profesor) resultado.next());
        }

        return profesores;
    }

    public List<Profesor> buscarPorApellidoNq(String apellido) {

        ObjectSet resultado = ConexionDb4o.getInstancia()
                .getBaseDatos()
                .query(Profesor.class);

        List<Profesor> profesores = new ArrayList<>();

        while (resultado.hasNext()) {
            Profesor profesor = (Profesor) resultado.next();

            if (profesor.getApellidos() != null
                    && profesor.getApellidos().equalsIgnoreCase(apellido)) {

                profesores.add(profesor);
            }
        }

        return profesores;
    }
}
