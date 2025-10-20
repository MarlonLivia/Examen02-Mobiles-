package com.tecsup.eval2marlonlivia.services;

import com.tecsup.eval2marlonlivia.model.Cita;
import com.tecsup.eval2marlonlivia.model.Consulta;

import java.util.List;

public interface ConsultaService {
    Consulta registrar(Consulta consulta);
    Consulta actualizar(Consulta consulta);
    void eliminar(Long id);
    Consulta obtenerPorId(Long id);
    List<Consulta> listar();
}
