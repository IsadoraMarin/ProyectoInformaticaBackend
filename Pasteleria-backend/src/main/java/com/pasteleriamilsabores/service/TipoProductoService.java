package com.pasteleriamilsabores.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pasteleriamilsabores.model.TipoProducto;
import com.pasteleriamilsabores.repository.TipoProductoRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class TipoProductoService {

    @Autowired
    private TipoProductoRepository tipoProductoRepository;

    public List<TipoProducto> findAll() {
        return tipoProductoRepository.findAll();
    }

    public TipoProducto findById(Long id) {
        return tipoProductoRepository.findById(id).get();
    }

    public TipoProducto save(TipoProducto tipoProducto) {
        return tipoProductoRepository.save(tipoProducto);
    }

    public void delete(Long id) {
        tipoProductoRepository.deleteById(id);
    }
}
