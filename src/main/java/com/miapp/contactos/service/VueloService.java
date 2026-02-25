package com.miapp.contactos.service;

import com.miapp.contactos.dao.VueloDAO;
import com.miapp.contactos.model.Vuelo;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import java.util.List;

@RequestScoped
public class VueloService {

    @Inject
    private VueloDAO vueloDAO;

    public List<Vuelo> listarTodos() {
        return vueloDAO.findAll();
    }
}