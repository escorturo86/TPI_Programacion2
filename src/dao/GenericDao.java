/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import java.sql.Connection;
import java.util.List;

public interface GenericDao<T> {
    // CRUD básicos con conexión propia
    void crear(T obj);
    T leer(long id);
    List<T> leerTodos();
    void actualizar(T obj);
    void eliminar(long id); // baja lógica

    // variantes para participar de UNA MISMA transacción
    void crear(T obj, Connection con);
    void actualizar(T obj, Connection con);
    void eliminar(long id, Connection con);
}
