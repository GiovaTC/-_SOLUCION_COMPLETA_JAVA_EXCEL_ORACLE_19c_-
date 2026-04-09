package com.example.controlador;

import com.example.vista.Vista;
import com.example.servicio.ExcelService;
import com.example.servicio.SumaService;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class Controlador {

    private Vista vista;
    private ExcelService excelService;
    private SumaService sumaService;

    public Controlador(Vista vista) {
        this.vista = vista;
        this.excelService = new ExcelService();
        this.sumaService = new SumaService();

        vista.btnCargar.addActionListener(this::cargarExcel);
        vista.btnSumar.addActionListener(this::sumarDatos);
    }

    private void cargarExcel(ActionEvent e) {
        try {
            JFileChooser fileChooser = new JFileChooser();
            int op = fileChooser.showOpenDialog(null);

            if (op == JFileChooser.APPROVE_OPTION) {
                String ruta = fileChooser.getSelectedFile().getAbsolutePath();

                List<Double> datos = excelService.leerExcel(ruta);

                vista.modelo.setRowCount(0);

                for (Double d : datos) {
                    vista.modelo.addRow(new Object[]{d});
                }
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar Excel");
        }
    }

    private void sumarDatos(ActionEvent e) {
        try {
            double suma = 0;

            for (int i = 0; i < vista.modelo.getRowCount(); i++) {
                suma += Double.parseDouble(
                        vista.modelo.getValueAt(i, 0).toString()
                );
            }

            sumaService.guardarResultado(suma);

            JOptionPane.showMessageDialog(null,
                    "Suma total: " + suma + " (Guardado en Oracle)");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al sumar/guardar");
        }
    }   
}