/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package entities;

import java.time.LocalDate;

public class CodigoBarras {
    private Long id;
    private boolean eliminado;
    private TipoCodigo tipo;
    private String valor;                 
    private LocalDate fechaAsignacion;
    private String observaciones;

    public CodigoBarras() {}
    public CodigoBarras(Long id, boolean eliminado, TipoCodigo tipo, String valor,
                        LocalDate fechaAsignacion, String observaciones) {
        this.id = id; this.eliminado = eliminado; this.tipo = tipo; this.valor = valor;
        this.fechaAsignacion = fechaAsignacion; this.observaciones = observaciones;
    }

    // getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public boolean isEliminado() { return eliminado; }
    public void setEliminado(boolean eliminado) { this.eliminado = eliminado; }
    public TipoCodigo getTipo() { return tipo; }
    public void setTipo(TipoCodigo tipo) { this.tipo = tipo; }
    public String getValor() { return valor; }
    public void setValor(String valor) { this.valor = valor; }
    public LocalDate getFechaAsignacion() { return fechaAsignacion; }
    public void setFechaAsignacion(LocalDate d) { this.fechaAsignacion = d; }
    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    @Override public String toString() {
        return "CodigoBarras{id=%s, tipo=%s, valor=%s}".formatted(id, tipo, valor);
    }
}
