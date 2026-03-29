/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.axelcortes.tiendaAxelcortes.repository;

import com.axelcortes.tiendaAxelcortes.domain.Producto;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
/**
 *
 * @author User
 */


public interface ProductoRepository extends JpaRepository<Producto, Integer> {
    
    public List<Producto> findByActivoTrue();
    
}   