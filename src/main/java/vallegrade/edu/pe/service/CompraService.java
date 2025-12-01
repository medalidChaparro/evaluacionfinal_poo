package vallegrade.edu.pe.service;

import vallegrade.edu.pe.model.Compra;
import vallegrade.edu.pe.model.CompraDAO;
import java.util.List;

public class CompraService {

    private CompraDAO compraDAO;

    public CompraService() {
        this.compraDAO = new CompraDAO();
    }

    public List<Compra> cargarListaCompras() {
        return compraDAO.listarTodas();
    }

    /**
     * Valida y registra una nueva compra.
     */
    public boolean registrarNuevaCompra(Compra compra) {
        // Validación de reglas de negocio
        if (compra.getMontoTotal() <= 0) {
            System.err.println("Error de Servicio: El monto total debe ser mayor que cero.");
            return false;
        }
        if (compra.getSerie() == null || compra.getSerie().trim().isEmpty()) {
            System.err.println("Error de Servicio: La serie es obligatoria.");
            return false;
        }

        // Asignar estado por defecto si está vacío
        if (compra.getEstado() == null || compra.getEstado().trim().isEmpty()) {
            compra.setEstado("PENDIENTE");
        }

        return compraDAO.insertar(compra);
    }

    /**
     * Valida y llama al DAO para actualizar una compra.
     */
    public boolean actualizarCompra(Compra compra) {
        if (compra.getIdCompra() <= 0) {
            System.err.println("Error de Servicio: El ID de Compra es inválido para actualizar.");
            return false;
        }
        if (compra.getMontoTotal() <= 0) {
            System.err.println("Error de Servicio: El monto total debe ser mayor que cero.");
            return false;
        }
        return compraDAO.actualizar(compra);
    }

    /**
     * Llama al DAO para realizar el eliminado lógico de una compra.
     */
    public boolean eliminarCompra(int idCompra) {
        if (idCompra <= 0) {
            System.err.println("Error de Servicio: ID de Compra inválido para anular.");
            return false;
        }
        return compraDAO.eliminarLogico(idCompra);
    }
}