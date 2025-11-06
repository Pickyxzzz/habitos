/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.info.Habitos.service;


import com.info.Habitos.model.HabitosDiarios;
import com.info.Habitos.repository.HabitosDiariosRepository;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
/**
 *
 * @author info2025
 */
public class HabitosDiariosService {

    @Autowired
    HabitosDiariosRepository habitosDiariosRepository;

    public HabitosDiarios localizar(int id) {
        Optional<HabitosDiarios> habitosBusca = habitosDiariosRepository.findById(id);
        if (habitosBusca.isPresent()) {
            return habitosBusca.get();
        } else {
            return null;
        }
    }

    public List<HabitosDiarios> pesquisar() {
        return habitosDiariosRepository.findAll();
    }

    public HabitosDiarios salvar(HabitosDiarios habitosDiarios) {
        return habitosDiariosRepository.save(habitosDiarios);
    }

    public void excluir(int id) {
        habitosDiariosRepository.deleteById(id);
    }
}


