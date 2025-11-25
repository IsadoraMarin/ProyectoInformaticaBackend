package com.pasteleriamilsabores.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pasteleriamilsabores.model.Detalle;
import com.pasteleriamilsabores.repository.DetalleRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class DetalleService {

    @Autowired
    private DetalleRepository DetalleRepository;

    public List<Detalle> findAll() {
        return DetalleRepository.findAll();
    }

    public Detalle findById(Long id) {
        return DetalleRepository.findById(id).get();
    }

    public Detalle save(Detalle detalle) {
        return DetalleRepository.save(detalle);
    }

    public void delete(Long id) {
        DetalleRepository.deleteById(id);
    }
}

