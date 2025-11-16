/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;
import java.util.List;

public interface GenericService<T> {
    T insertar(T obj);
    T getById(long id);
    List<T> getAll();
    void actualizar(T obj);
    void eliminar(long id); // baja lógica
}
