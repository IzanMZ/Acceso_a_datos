
package com.ejercicio4.dao;

import com.db4o.ObjectSet;
import com.db4o.query.Query;
import com.ejercicio4.conexion.ConexionDb4o;
import com.ejercicio4.modelo.Curso;
import com.ejercicio4.modelo.Asignatura;
import java.util.ArrayList;
import java.util.List;

public class CursoDao implements IDao<Curso> {

    @Override
    public boolean insertar(Curso curso) {
        if (buscarPorId(curso.getId()) != null) {
            return false;
        }

        ConexionDb4o.getInstancia().getBaseDatos().set(curso);
        ConexionDb4o.getInstancia().getBaseDatos().commit();

        return true;
    }

    @Override
    public boolean eliminar(int id) {
        Curso curso = buscarPorId(id);

        if (curso == null) {
            return false;
        }


        Query consulta = ConexionDb4o.getInstancia
                ().getBaseDatos().query();

        consulta.constrain(Asignatura.class);
        consulta.descend("curso").descend("id").constrain(id);

        ObjectSet resultado = consulta.execute();

        if (resultado.hasNext()) {
            return false;
        }

        ConexionDb4o.getInstancia().getBaseDatos().delete(curso);
        ConexionDb4o.getInstancia().getBaseDatos().commit();

        return true;
    }

    @Override
    public boolean modificar(Curso curso) {
        Curso guardado = buscarPorId(curso.getId());

        if (guardado == null) {
            return false;
        }

        guardado.setNombre(curso.getNombre());

        ConexionDb4o.getInstancia().getBaseDatos().set(guardado);
        ConexionDb4o.getInstancia().getBaseDatos().commit();

        return true;
    }

    @Override
    public Curso buscarPorId(int id) {
        Query consulta = ConexionDb4o.getInstancia
                ().getBaseDatos().query();

        consulta.constrain(Curso.class);
        consulta.descend("id").constrain(id);

        ObjectSet resultado = consulta.execute();

        if (resultado.hasNext()) {
            return (Curso) resultado.next();
        }

        return null;
    }

    @Override
    public List<Curso> buscarTodos() {
        ObjectSet resultado = ConexionDb4o.getInstancia
                ().getBaseDatos().query(Curso.class);

        List<Curso> cursos = new ArrayList<>();

        while (resultado.hasNext()) {
            cursos.add((Curso) resultado.next());
        }

        return cursos;
    }
}
