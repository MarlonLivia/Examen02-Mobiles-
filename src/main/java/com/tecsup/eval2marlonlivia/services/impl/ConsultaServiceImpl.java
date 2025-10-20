package com.tecsup.eval2marlonlivia.services.impl;

import com.tecsup.eval2marlonlivia.model.Consulta;
import com.tecsup.eval2marlonlivia.repository.ConsultaRepository;
import com.tecsup.eval2marlonlivia.services.ConsultaService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ConsultaServiceImpl implements ConsultaService {

    private final ConsultaRepository consultaRepository;

    public ConsultaServiceImpl(ConsultaRepository consultaRepository) {
        this.consultaRepository = consultaRepository;
    }


    @Override
    public Consulta registrar(Consulta consulta) {
        return consultaRepository.save(consulta);
    }

    @Override
    public Consulta actualizar(Consulta consulta) {
        return consultaRepository.save(consulta);
    }

    @Override
    public void eliminar(Long id) {
        consultaRepository.deleteById(id);
    }

    @Override
    public Consulta obtenerPorId(Long id) {
        return consultaRepository.findById(id).orElse(null);
    }

    @Override
    public List<Consulta> listar() {
        return consultaRepository.findAll();
    }
}
