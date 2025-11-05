/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.info.Habitos.service;

import com.info.Habitos.model.Habitos;
import com.info.Habitos.repository.HabitosRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
/**
 *
 * @author info2025
 */
public class HabitosService {

    @Autowired
    HabitosRepository habitosRepository;

    public Habitos localizar(int id) {
        Optional<Habitos> HabitosBusca = habitosRepository.findById(id);
        if (HabitosBusca.isPresent()) {
            return HabitosBusca.get();
        } else {
            return null;
        }
    }

    public List<Habitos> pesquisar() {
        return habitosRepository.findAll();
    }

    public Habitos salvar(Habitos habitos) {
        return habitosRepository.save(habitos);
    }

    public void excluir(int id) {
        habitosRepository.deleteById(id);
    }
}

