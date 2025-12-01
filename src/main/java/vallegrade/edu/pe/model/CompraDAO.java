package vallegrade.edu.pe.model;

import vallegrade.edu.pe.database.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CompraDAO {

    /**
     * Obtiene una lista de todas las compras (excepto las ANULADAS).
     */
    public List<Compra> listarTodas() {
        List<Compra> lista = new ArrayList<>();
        // Mostramos solo las compras que NO estén ANULADAS
        String sql = "SELECT idCompra, serie, numero, idProveedor, fechaCompra, montoTotal, estado FROM COMPRAS WHERE estado <> 'ANULADO'";

        Connection conexion = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conexion = ConexionBD.getConexion();
            ps = conexion.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Compra c = new Compra();
                c.setIdCompra(rs.getInt("idCompra"));
                c.setSerie(rs.getString("serie"));
                c.setNumero(rs.getString("numero"));
                c.setIdProveedor(rs.getInt("idProveedor"));
                c.setFechaCompra(rs.getString("fechaCompra"));
                c.setMontoTotal(rs.getDouble("montoTotal"));
                c.setEstado(rs.getString("estado"));

                lista.add(c);
            }
        } catch (SQLException e) {
            System.err.println("Error SQL al listar compras: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error general en listar compras: " + e.getMessage());
        }
        finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conexion != null) conexion.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar recursos de listar: " + e.getMessage());
            }
        }
        return lista;
    }

    /**
     * Inserta una nueva compra.
     */
    public boolean insertar(Compra compra) {
        String sql = "INSERT INTO COMPRAS (serie, numero, idProveedor, fechaCompra, montoTotal, estado) VALUES (?, ?, ?, ?, ?, ?)";

        Connection conexion = null;
        PreparedStatement ps = null;
        boolean exito = false;

        try {
            conexion = ConexionBD.getConexion();
            ps = conexion.prepareStatement(sql);

            ps.setString(1, compra.getSerie());
            ps.setString(2, compra.getNumero());
            ps.setInt(3, compra.getIdProveedor());
            ps.setString(4, compra.getFechaCompra());
            ps.setDouble(5, compra.getMontoTotal());
            ps.setString(6, compra.getEstado());

            if (ps.executeUpdate() > 0) {
                exito = true;
            }

        } catch (SQLException e) {
            System.err.println("Error SQL al insertar compra: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error general en insertar compra: " + e.getMessage());
        }
        finally {
            try {
                if (ps != null) ps.close();
                if (conexion != null) conexion.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar recursos de insertar: " + e.getMessage());
            }
        }
        return exito;
    }

    /**
     * Actualiza un registro de compra existente.
     */
    public boolean actualizar(Compra compra) {
        String sql = "UPDATE COMPRAS SET serie=?, numero=?, idProveedor=?, fechaCompra=?, montoTotal=?, estado=? WHERE idCompra=?";

        Connection conexion = null;
        PreparedStatement ps = null;
        boolean exito = false;

        try {
            conexion = ConexionBD.getConexion();
            ps = conexion.prepareStatement(sql);

            ps.setString(1, compra.getSerie());
            ps.setString(2, compra.getNumero());
            ps.setInt(3, compra.getIdProveedor());
            ps.setString(4, compra.getFechaCompra());
            ps.setDouble(5, compra.getMontoTotal());
            ps.setString(6, compra.getEstado());
            ps.setInt(7, compra.getIdCompra()); // ID usado en el WHERE

            if (ps.executeUpdate() > 0) {
                exito = true;
            }

        } catch (SQLException e) {
            System.err.println("Error SQL al actualizar compra: " + e.getMessage());
        } finally {
            try {
                if (ps != null) ps.close();
                if (conexion != null) conexion.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar recursos de actualizar: " + e.getMessage());
            }
        }
        return exito;
    }

    /**
     * Realiza un eliminado lógico (cambia el estado a 'ANULADO').
     */
    public boolean eliminarLogico(int idCompra) {
        String sql = "UPDATE COMPRAS SET estado='ANULADO' WHERE idCompra=?";

        Connection conexion = null;
        PreparedStatement ps = null;
        boolean exito = false;

        try {
            conexion = ConexionBD.getConexion();
            ps = conexion.prepareStatement(sql);

            ps.setInt(1, idCompra);

            if (ps.executeUpdate() > 0) {
                exito = true;
            }

        } catch (SQLException e) {
            System.err.println("Error SQL al anular compra: " + e.getMessage());
        } finally {
            try {
                if (ps != null) ps.close();
                if (conexion != null) conexion.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar recursos de anular: " + e.getMessage());
            }
        }
        return exito;
    }
}