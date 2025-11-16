/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.DatabaseConnection;
import entities.CodigoBarras;
import entities.TipoCodigo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CodigoBarrasDao implements GenericDao<CodigoBarras> {

    private static final String SQL_INSERT =
        "INSERT INTO codigo_barras (tipo, valor, fecha_asignacion, observaciones, eliminado) VALUES (?,?,?,?,0)";
    private static final String SQL_SELECT_ID =
        "SELECT * FROM codigo_barras WHERE id=?";
    private static final String SQL_SELECT_ALL =
        "SELECT * FROM codigo_barras";
    private static final String SQL_UPDATE =
        "UPDATE codigo_barras SET tipo=?, valor=?, fecha_asignacion=?, observaciones=? WHERE id=?";
    private static final String SQL_BAJA_LOGICA =
        "UPDATE codigo_barras SET eliminado=1 WHERE id=?";
    private static final String SQL_BY_VALOR =
        "SELECT * FROM codigo_barras WHERE valor=? LIMIT 1";

    private CodigoBarras mapRow(ResultSet rs) throws SQLException {
        CodigoBarras cb = new CodigoBarras();
        cb.setId(rs.getLong("id"));
        cb.setEliminado(rs.getBoolean("eliminado"));
        String t = rs.getString("tipo");
        if (t!=null) cb.setTipo(TipoCodigo.valueOf(t));
        cb.setValor(rs.getString("valor"));
        Date d = rs.getDate("fecha_asignacion");
        if (d!=null) cb.setFechaAsignacion(d.toLocalDate());
        cb.setObservaciones(rs.getString("observaciones"));
        return cb;
    }

    // conexión propia
    @Override public void crear(CodigoBarras obj) { try(Connection con=DatabaseConnection.get()){crear(obj,con);} catch(SQLException e){throw new RuntimeException(e);} }
    @Override public CodigoBarras leer(long id) {
        try (Connection con = DatabaseConnection.get();
             PreparedStatement ps = con.prepareStatement(SQL_SELECT_ID)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) { return rs.next()? mapRow(rs) : null; }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }
    @Override public List<CodigoBarras> leerTodos() {
        try (Connection con = DatabaseConnection.get();
             PreparedStatement ps = con.prepareStatement(SQL_SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<CodigoBarras> out = new ArrayList<>();
            while (rs.next()) out.add(mapRow(rs));
            return out;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }
    @Override public void actualizar(CodigoBarras obj) { try(Connection con=DatabaseConnection.get()){actualizar(obj,con);} catch(SQLException e){throw new RuntimeException(e);} }
    @Override public void eliminar(long id) { try(Connection con=DatabaseConnection.get()){eliminar(id,con);} catch(SQLException e){throw new RuntimeException(e);} }

    // variantes transaccionales
    @Override public void crear(CodigoBarras obj, Connection con) {
        try (PreparedStatement ps = con.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, obj.getTipo().name());
            ps.setString(2, obj.getValor());
            if (obj.getFechaAsignacion()==null) ps.setNull(3, Types.DATE);
            else ps.setDate(3, Date.valueOf(obj.getFechaAsignacion()));
            ps.setString(4, obj.getObservaciones());
            ps.executeUpdate();
            try(ResultSet keys=ps.getGeneratedKeys()){ if(keys.next()) obj.setId(keys.getLong(1)); }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override public void actualizar(CodigoBarras obj, Connection con) {
        try (PreparedStatement ps = con.prepareStatement(SQL_UPDATE)) {
            ps.setString(1, obj.getTipo().name());
            ps.setString(2, obj.getValor());
            if (obj.getFechaAsignacion()==null) ps.setNull(3, Types.DATE);
            else ps.setDate(3, Date.valueOf(obj.getFechaAsignacion()));
            ps.setString(4, obj.getObservaciones());
            ps.setLong(5, obj.getId());
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override public void eliminar(long id, Connection con) {
        try (PreparedStatement ps = con.prepareStatement(SQL_BAJA_LOGICA)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    public Optional<CodigoBarras> leerPorValor(String valor) {
        try (Connection con = DatabaseConnection.get();
             PreparedStatement ps = con.prepareStatement(SQL_BY_VALOR)) {
            ps.setString(1, valor);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
                return Optional.empty();
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }
}
