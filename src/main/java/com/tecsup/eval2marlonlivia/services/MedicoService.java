package com.tecsup.eval2marlonlivia.services;

import com.tecsup.eval2marlonlivia.model.Factura;
import com.tecsup.eval2marlonlivia.model.Medico;

import java.util.List;

public interface MedicoService {
    Medico registrar(Medico medico);
    Medico actualizar(Medico medico);
    void eliminar(Long id);
    Medico obtenerPorId(Long id);
    List<Medico> listar();
}
