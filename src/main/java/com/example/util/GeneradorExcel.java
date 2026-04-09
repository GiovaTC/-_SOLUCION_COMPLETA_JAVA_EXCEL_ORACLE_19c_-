package com.example.util;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;

public class GeneradorExcel {
    public static void main(String[] args) throws Exception {

        Workbook wb = new XSSFWorkbook();
        Sheet hoja = wb.createSheet("Datos");

        double[] numeros = {10,20,30,40,50,60,70,80,90,15,25,35};

        for (int i = 0; i < numeros.length; i++) {
            Row fila = hoja.createRow(i);
            fila.createCell(0).setCellValue(numeros[i]);
        }

        FileOutputStream fos = new FileOutputStream("numeros.xlsx");
        wb.write(fos);

        fos.close();
        wb.close();

        System.out.println("Excel generado correctamente");
    }
}
