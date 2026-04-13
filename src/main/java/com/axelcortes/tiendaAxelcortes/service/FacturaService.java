package com.axelcortes.tiendaAxelcortes.service;

import com.axelcortes.tiendaAxelcortes.domain.Factura;
import com.axelcortes.tiendaAxelcortes.repository.FacturaRepository;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FacturaService {

    private final FacturaRepository facturaRepository;

    public FacturaService(FacturaRepository facturaRepository) {
        this.facturaRepository = facturaRepository;
    }

    @Transactional(readOnly = true) // Solo lectura, mejor rendimiento
    public Factura getFacturaConVentas(Integer idFactura) {
        
        // 1. Llamar al método del repositorio que usa FETCH JOIN para cargar todo de una vez
        // El .orElseThrow lanza una excepción si la factura no existe en la BD
        return facturaRepository.findByIdFacturaConDetalle(idFactura)
                .orElseThrow(() -> new NoSuchElementException("Factura con ID " + idFactura + " no encontrada."));
        
        /* El resultado es una Factura con todas las relaciones (usuario, ventas y productos) 
           ya cargadas en memoria, evitando errores de LazyInitializationException en la vista.
        */
    }
}