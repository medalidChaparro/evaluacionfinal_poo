package vallegrade.edu.pe.controller;

import vallegrade.edu.pe.model.Compra;
import vallegrade.edu.pe.service.CompraService;
import java.util.List;

public class CompraController {

    private CompraService compraService;

    public CompraController() {
        this.compraService = new CompraService();
    }

    public List<Compra> cargarListaCompras() {
        return compraService.cargarListaCompras();
    }

    public boolean registrarNuevaCompra(Compra compra) {
        return compraService.registrarNuevaCompra(compra);
    }

    public boolean actualizarCompra(Compra compra) {
        return compraService.actualizarCompra(compra);
    }

    public boolean eliminarCompra(int idCompra) {
        return compraService.eliminarCompra(idCompra);
    }
}