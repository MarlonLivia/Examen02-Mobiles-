package com.tecsup.eval2marlonlivia.services;

import com.tecsup.eval2marlonlivia.model.Factura;
import com.tecsup.eval2marlonlivia.model.Usuario;

import java.util.List;

public interface UsuarioService {
    Usuario registrar(Usuario usuario);
    Usuario actualizar(Usuario usuario);
    void eliminar(Long id);
    Usuario obtenerPorId(Long id);
    List<Usuario> listar();
}
