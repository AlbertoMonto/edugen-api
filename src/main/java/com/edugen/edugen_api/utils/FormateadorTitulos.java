package com.edugen.edugen_api.utils;

import org.springframework.stereotype.Component;

@Component
public class FormateadorTitulos {

    
    public String formatear(String texto) {
        if (texto == null || texto.isBlank()) {
            return texto;
        } else {
            texto = texto.trim();
            return texto.substring(0,1).toUpperCase() + texto.substring(1);
        }

    }
}
