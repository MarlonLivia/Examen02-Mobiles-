package com.tecsup.eval2marlonlivia.services;

import com.tecsup.eval2marlonlivia.model.Paciente;

import java.util.List;

public interface PacienteService {
    Paciente registrar(Paciente paciente);
    Paciente actualizar(Paciente paciente);
    void eliminar(Long id);
    Paciente obtenerPorId(Long id);
    List<Paciente> listar();
}
