package com.tecsup.eval2marlonlivia.repository;

import com.tecsup.eval2marlonlivia.model.Consulta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConsultaRepository extends JpaRepository<Consulta,Long> {
}
