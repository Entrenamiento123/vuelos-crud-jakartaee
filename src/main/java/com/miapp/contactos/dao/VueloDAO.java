package com.miapp.contactos.dao;

import com.miapp.contactos.model.Vuelo;
import java.util.List;

public interface VueloDAO {
    List<Vuelo> findAll();
}