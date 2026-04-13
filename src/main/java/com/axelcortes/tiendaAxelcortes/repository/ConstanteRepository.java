package com.axelcortes.tiendaAxelcortes.repository;

import com.axelcortes.tiendaAxelcortes.domain.Constante;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConstanteRepository extends JpaRepository<Constante,Integer> {
    
    public Optional<Constante> findByAtributo(String atributo);
    
}