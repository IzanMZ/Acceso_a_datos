package factory;

import dao.IDao;
import dao.VideojuegosDaolmpl;
import dao.ClienteDaolmpl;
import dao.VentaDaolmpl;


import model.Videojuego;
import model.Cliente;
import model.Venta;

public class DaoFactory {

    public static IDao<Videojuego, Integer> crearVideojuegoDao() {
        return new VideojuegosDaolmpl();
    }

    public static IDao<Cliente, Integer> crearClienteDao() {
        return new ClienteDaolmpl();
    }

    public static IDao<Venta, Integer> crearVentaDao() {
        return new VentaDaolmpl();
    }
}

