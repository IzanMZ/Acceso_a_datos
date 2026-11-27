package com.ejercicio2.iFace;

import java.util.List;

public interface IDao <T, V>{//tipo id
    boolean createRecord(T model);
    T readRecord (V idModel);
    boolean update(T model, V idModelo);
    boolean delete(T model, V idModel);
    List<T> readAllRecord();

}
