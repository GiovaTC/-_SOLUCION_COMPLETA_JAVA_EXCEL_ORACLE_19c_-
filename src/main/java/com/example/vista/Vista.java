package com.example.vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Vista extends JFrame {

    public JTable tabla;
    public JButton btnCargar, btnSumar;
    public DefaultTableModel modelo;

    public Vista() {
        setTitle("Sumar Excel");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        modelo = new DefaultTableModel(new Object[]{"Números"}, 0);
        tabla = new JTable(modelo);

        btnCargar = new JButton("Cargar Excel");
        btnSumar = new JButton("Sumar y Guardar");

        JPanel panel = new JPanel();
        panel.add(btnCargar);
        panel.add(btnSumar);

        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);
    }
}   
