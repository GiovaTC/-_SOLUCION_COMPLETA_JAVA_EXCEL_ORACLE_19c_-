package com.example.servicio;

import com.example.dao.SumaDAO;

public class SumaService {

    private SumaDAO dao = new SumaDAO();

    public void guardarResultado(double total) throws Exception {
        dao.registrarSuma(total);
    }
}   
