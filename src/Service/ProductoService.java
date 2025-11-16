/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import config.DatabaseConnection;
import dao.CodigoBarrasDao;
import dao.ProductoDao;
import entities.CodigoBarras;
import entities.Producto;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class ProductoService implements GenericService<Producto> {
    private final ProductoDao productoDao = new ProductoDao();
    private final CodigoBarrasDao codigoDao = new CodigoBarrasDao();

    // Alta compuesta en UNA transacción
    public Producto crearProductoConCodigo(Producto p, CodigoBarras cb) {
        try (Connection con = DatabaseConnection.get()) {
            con.setAutoCommit(false);

            // Validaciones mínimas
            if (p.getNombre()==null || p.getNombre().isBlank()) throw new IllegalArgumentException("Nombre requerido");
            if (p.getPrecio()<=0) throw new IllegalArgumentException("Precio inválido");
            // unicidad del código
            Optional<?> existente = codigoDao.leerPorValor(cb.getValor());
            if (existente.isPresent()) throw new IllegalArgumentException("Código de barras duplicado");

            // 1) crear código
            codigoDao.crear(cb, con);
            // 2) vincular y crear producto
            p.setCodigoBarras(cb);
            productoDao.crear(p, con);

            con.commit();
            return p;
        } catch (SQLException e) {
            throw new RuntimeException("Fallo transacción crearProductoConCodigo", e);
        }
    }

    // ---- GenericService ----
    @Override public Producto insertar(Producto obj) { productoDao.crear(obj); return obj; }
    @Override public Producto getById(long id) { return productoDao.leer(id); }
    @Override public List<Producto> getAll() { return productoDao.leerTodos(); }
    @Override public void actualizar(Producto obj) { productoDao.actualizar(obj); }
    @Override public void eliminar(long id) { productoDao.eliminar(id); }
}
