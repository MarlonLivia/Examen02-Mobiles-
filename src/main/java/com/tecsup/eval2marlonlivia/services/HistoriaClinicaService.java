package com.tecsup.eval2marlonlivia.services;

import com.tecsup.eval2marlonlivia.model.Factura;
import com.tecsup.eval2marlonlivia.model.HistoriaClinica;

import java.util.List;

public interface HistoriaClinicaService {
    HistoriaClinica registrar(HistoriaClinica historiaClinica);
    HistoriaClinica actualizar(HistoriaClinica historiaClinica);
    void eliminar(Long id);
    HistoriaClinica obtenerPorId(Long id);
    List<HistoriaClinica> listar();
}
