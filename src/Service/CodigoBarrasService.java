/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dao.CodigoBarrasDao;
import entities.CodigoBarras;

import java.util.List;

public class CodigoBarrasService implements GenericService<CodigoBarras> {
    private final CodigoBarrasDao dao = new CodigoBarrasDao();

    @Override public CodigoBarras insertar(CodigoBarras obj) { dao.crear(obj); return obj; }
    @Override public CodigoBarras getById(long id) { return dao.leer(id); }
    @Override public List<CodigoBarras> getAll() { return dao.leerTodos(); }
    @Override public void actualizar(CodigoBarras obj) { dao.actualizar(obj); }
    @Override public void eliminar(long id) { dao.eliminar(id); }

    public CodigoBarras buscarPorValor(String valor) { return dao.leerPorValor(valor).orElse(null); }
}
