/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.info.Habitos.controller;
import com.info.Habitos.model.Habitos;
import com.info.Habitos.model.HabitosDiarios;
import com.info.Habitos.service.HabitosDiariosService;
import com.info.Habitos.service.HabitosService;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
/**
 *
 * @author info2025
 */@Controller
@RequestMapping("/habitosdiarios")
public class HabitosDiariosController {
    
    @Autowired
    HabitosDiariosService habitosDiariosService;

    @GetMapping("/{id}")
    public ResponseEntity<HabitosDiarios> localizar(@PathVariable int id) {
        return ResponseEntity.ok(habitosDiariosService.localizar(id));
    }

    @GetMapping()
    public ResponseEntity<List<HabitosDiarios>> pesquisar() {
        return ResponseEntity.ok(habitosDiariosService.pesquisar());
    }

    @PostMapping()
    public ResponseEntity<HabitosDiarios> salvar(@RequestBody HabitosDiarios habitosDiarios) {
        return ResponseEntity.ok(habitosDiariosService.salvar(habitosDiarios));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> excluir(@PathVariable int id) {
        try {
            habitosDiariosService.excluir(id);
            return ResponseEntity.ok("Habitos " + id + " excluído!");
        } catch (Exception e) {
            return ResponseEntity.ok("Erro ao excluir o Habitos " + id
                    + ": " + e.getMessage());
        }
    }
}

