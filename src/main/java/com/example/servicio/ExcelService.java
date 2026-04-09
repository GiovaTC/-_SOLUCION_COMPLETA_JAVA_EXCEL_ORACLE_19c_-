package com.example.servicio;

import org.apache.poi.ss.usermodel.*;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ExcelService {

    public List<Double> leerExcel(String ruta) throws Exception {
        List<Double> lista = new ArrayList<>();

        Workbook wb = WorkbookFactory.create(new File(ruta));
        Sheet hoja = wb.getSheetAt(0);

        for (Row fila : hoja) {
            Cell celda = fila.getCell(0);

            if (celda != null && celda.getCellType() == CellType.NUMERIC) {
                lista.add(celda.getNumericCellValue());
            }
        }

        wb.close();
        return lista;
    }
}   
