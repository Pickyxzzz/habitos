/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.info.Habitos.repository;
import com.info.Habitos.model.HabitosDiarios;

import org.springframework.data.jpa.repository.JpaRepository;
/**
 *
 * @author info2025
 */
public interface HabitosDiariosRepository extends JpaRepository< HabitosDiarios, Integer> {
}
