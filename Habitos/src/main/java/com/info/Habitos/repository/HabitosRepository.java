/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.info.Habitos.repository;
import com.info.Habitos.model.Habitos;
import org.springframework.data.jpa.repository.JpaRepository;
/**
 *
 * @author info2025
 */
public interface HabitosRepository extends
JpaRepository<Habitos, Integer> {
    
}
