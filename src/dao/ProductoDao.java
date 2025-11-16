/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.DatabaseConnection;
import entities.CodigoBarras;
import entities.Producto;
import entities.TipoCodigo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductoDao implements GenericDao<Producto> {

    // --- SQL base (ajustalas si tuvieras otros nombres de columnas) ---
    private static final String SQL_INSERT =
        "INSERT INTO producto (nombre, marca, categoria, precio, peso, eliminado, codigo_barras_id) " +
        "VALUES (?,?,?,?,?,0,?)";
    private static final String SQL_SELECT_ID =
        "SELECT p.*, cb.id AS cb_id, cb.tipo, cb.valor, cb.fecha_asignacion, cb.observaciones, cb.eliminado AS cb_elim " +
        "FROM producto p LEFT JOIN codigo_barras cb ON cb.id = p.codigo_barras_id WHERE p.id = ?";
    private static final String SQL_SELECT_ALL =
        "SELECT id, nombre, marca, categoria, precio, peso, eliminado, codigo_barras_id FROM producto";
    private static final String SQL_UPDATE =
        "UPDATE producto SET nombre=?, marca=?, categoria=?, precio=?, peso=?, codigo_barras_id=? WHERE id=?";
    private static final String SQL_BAJA_LOGICA =
        "UPDATE producto SET eliminado=1 WHERE id=?";
    private static final String SQL_BY_NOMBRE =
        "SELECT id FROM producto WHERE nombre=? LIMIT 1";
    private static final String SQL_BY_CODVALOR =
        "SELECT p.id FROM producto p JOIN codigo_barras cb ON cb.id=p.codigo_barras_id WHERE cb.valor=? LIMIT 1";

    // ---------- helpers ----------
    private Producto mapRowWithCB(ResultSet rs) throws SQLException {
        Producto p = new Producto();
        p.setId(rs.getLong("id"));
        p.setEliminado(rs.getBoolean("eliminado"));
        p.setNombre(rs.getString("nombre"));
        p.setMarca(rs.getString("marca"));
        p.setCategoria(rs.getString("categoria"));
        p.setPrecio(rs.getDouble("precio"));
        Object peso = rs.getObject("peso");
        p.setPeso(peso==null? null : rs.getDouble("peso"));

        Long cbId = (Long) rs.getObject("cb_id");
        if (cbId != null) {
            CodigoBarras cb = new CodigoBarras();
            cb.setId(cbId);
            cb.setEliminado(rs.getBoolean("cb_elim"));
            String tipo = rs.getString("tipo");
            if (tipo != null) cb.setTipo(TipoCodigo.valueOf(tipo));
            cb.setValor(rs.getString("valor"));
            Date d = rs.getDate("fecha_asignacion");
            if (d != null) cb.setFechaAsignacion(d.toLocalDate());
            cb.setObservaciones(rs.getString("observaciones"));
            p.setCodigoBarras(cb);
        }
        return p;
    }

    // ---------- CRUD con conexión propia ----------
    @Override public void crear(Producto obj) {
        try (Connection con = DatabaseConnection.get()) { crear(obj, con); }
        catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override public Producto leer(long id) {
        try (Connection con = DatabaseConnection.get();
             PreparedStatement ps = con.prepareStatement(SQL_SELECT_ID)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRowWithCB(rs);
                return null;
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override public List<Producto> leerTodos() {
        try (Connection con = DatabaseConnection.get();
             PreparedStatement ps = con.prepareStatement(SQL_SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<Producto> out = new ArrayList<>();
            while (rs.next()) {
                Producto p = new Producto();
                p.setId(rs.getLong("id"));
                p.setEliminado(rs.getBoolean("eliminado"));
                p.setNombre(rs.getString("nombre"));
                p.setMarca(rs.getString("marca"));
                p.setCategoria(rs.getString("categoria"));
                p.setPrecio(rs.getDouble("precio"));
                Object peso = rs.getObject("peso");
                p.setPeso(peso==null? null : rs.getDouble("peso"));
                out.add(p);
            }
            return out;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override public void actualizar(Producto obj) {
        try (Connection con = DatabaseConnection.get()) { actualizar(obj, con); }
        catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override public void eliminar(long id) {
        try (Connection con = DatabaseConnection.get()) { eliminar(id, con); }
        catch (SQLException e) { throw new RuntimeException(e); }
    }

    // ---------- variantes transaccionales ----------
    @Override public void crear(Producto obj, Connection con) {
        try (PreparedStatement ps = con.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, obj.getNombre());
            ps.setString(2, obj.getMarca());
            ps.setString(3, obj.getCategoria());
            ps.setDouble(4, obj.getPrecio());
            if (obj.getPeso()==null) ps.setNull(5, Types.DECIMAL); else ps.setDouble(5, obj.getPeso());
            if (obj.getCodigoBarras()==null || obj.getCodigoBarras().getId()==null)
                ps.setNull(6, Types.BIGINT);
            else
                ps.setLong(6, obj.getCodigoBarras().getId());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) obj.setId(keys.getLong(1));
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override public void actualizar(Producto obj, Connection con) {
        try (PreparedStatement ps = con.prepareStatement(SQL_UPDATE)) {
            ps.setString(1, obj.getNombre());
            ps.setString(2, obj.getMarca());
            ps.setString(3, obj.getCategoria());
            ps.setDouble(4, obj.getPrecio());
            if (obj.getPeso()==null) ps.setNull(5, Types.DECIMAL); else ps.setDouble(5, obj.getPeso());
            if (obj.getCodigoBarras()==null || obj.getCodigoBarras().getId()==null)
                ps.setNull(6, Types.BIGINT);
            else
                ps.setLong(6, obj.getCodigoBarras().getId());
            ps.setLong(7, obj.getId());
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override public void eliminar(long id, Connection con) {
        try (PreparedStatement ps = con.prepareStatement(SQL_BAJA_LOGICA)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    // ---------- búsquedas específicas ----------
    public Optional<Producto> leerPorNombre(String nombre) {
        try (Connection con = DatabaseConnection.get();
             PreparedStatement ps = con.prepareStatement(SQL_BY_NOMBRE)) {
            ps.setString(1, nombre);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.ofNullable(leer(rs.getLong("id")));
                return Optional.empty();
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    public Optional<Producto> leerPorCodigoValor(String valor) {
        try (Connection con = DatabaseConnection.get();
             PreparedStatement ps = con.prepareStatement(SQL_BY_CODVALOR)) {
            ps.setString(1, valor);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.ofNullable(leer(rs.getLong(1)));
                return Optional.empty();
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }
}
