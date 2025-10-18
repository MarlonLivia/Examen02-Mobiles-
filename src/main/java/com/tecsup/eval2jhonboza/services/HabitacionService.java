package com.tecsup.eval2jhonboza.services;

import com.tecsup.eval2jhonboza.model.Habitacion;

import java.util.List;

public interface HabitacionService {
    Habitacion registrar(Habitacion habitacion);
    Habitacion actualizar(Habitacion habitacion);
    void eliminar(Long id);
    Habitacion obtenerPorId(Long id);
    List<Habitacion> listar();
}
