/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

public class Producto {
    private Long id;
    private boolean eliminado;
    private String nombre;        
    private String marca;
    private String categoria;
    private double precio;        
    private Double peso;
    private CodigoBarras codigoBarras; 

    public Producto() {}
    public Producto(Long id, boolean eliminado, String nombre, String marca, String categoria,
                    double precio, Double peso, CodigoBarras codigoBarras) {
        this.id=id; this.eliminado=eliminado; this.nombre=nombre; this.marca=marca;
        this.categoria=categoria; this.precio=precio; this.peso=peso; this.codigoBarras=codigoBarras;
    }

    // getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public boolean isEliminado() { return eliminado; }
    public void setEliminado(boolean eliminado) { this.eliminado = eliminado; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public Double getPeso() { return peso; }
    public void setPeso(Double peso) { this.peso = peso; }
    public CodigoBarras getCodigoBarras() { return codigoBarras; }
    public void setCodigoBarras(CodigoBarras codigoBarras) { this.codigoBarras = codigoBarras; }

    @Override public String toString() {
        return "Producto{id=%s, nombre=%s, precio=%.2f}".formatted(id, nombre, precio);
    }
}
