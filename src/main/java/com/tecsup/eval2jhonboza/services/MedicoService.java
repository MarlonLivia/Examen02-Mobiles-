package com.tecsup.eval2jhonboza.services;

import com.tecsup.eval2jhonboza.model.Factura;
import com.tecsup.eval2jhonboza.model.Medico;

import java.util.List;

public interface MedicoService {
    Medico registrar(Medico medico);
    Medico actualizar(Medico medico);
    void eliminar(Long id);
    Medico obtenerPorId(Long id);
    List<Medico> listar();
}
