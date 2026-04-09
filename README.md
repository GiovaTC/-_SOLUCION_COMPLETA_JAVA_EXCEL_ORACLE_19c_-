# -_SOLUCION_COMPLETA_JAVA_EXCEL_ORACLE_19c_- :.
📊 SOLUCIÓN COMPLETA – JAVA + EXCEL + ORACLE 19c:

<img width="1254" height="1254" alt="image" src="https://github.com/user-attachments/assets/a2ff3d8c-1238-4cfa-8f0b-1a6afcd10bc8" />    

<img width="2551" height="1079" alt="image" src="https://github.com/user-attachments/assets/832fb01e-9406-4b7f-9006-afe65671f896" />        

```

Solución estructurada y funcional en Java (IntelliJ) que cumple:

✔ Leer 12 números desde Excel (.xlsx)
✔ Mostrar datos en interfaz gráfica (Swing)
✔ Calcular suma total
✔ Registrar resultado en Oracle 19c mediante Stored Procedure
✔ Generar archivo Excel de prueba

🧩 1. MODELO DE DATOS – ORACLE 19c
CREATE TABLE SUMAS_EXCEL (
    ID NUMBER GENERATED ALWAYS AS IDENTITY,
    TOTAL NUMBER,
    FECHA DATE DEFAULT SYSDATE
);

⚙️ 2. STORED PROCEDURE (SP)
CREATE OR REPLACE PROCEDURE SP_REGISTRAR_SUMA (
    P_TOTAL IN NUMBER
)
AS
BEGIN
    INSERT INTO SUMAS_EXCEL (TOTAL)
    VALUES (P_TOTAL);

    COMMIT;
END;
/

📦 3. DEPENDENCIAS (Maven)
<dependencies>

    <!-- Apache POI (Excel) -->
    <dependency>
        <groupId>org.apache.poi</groupId>
        <artifactId>poi-ooxml</artifactId>
        <version>5.2.5</version>
    </dependency>

    <!-- JDBC Oracle -->
    <dependency>
        <groupId>com.oracle.database.jdbc</groupId>
        <artifactId>ojdbc11</artifactId>
        <version>21.9.0.0</version>
    </dependency>

</dependencies>

📊 4. ARCHIVO EXCEL DE PRUEBA

El Excel debe contener una sola columna:

NUMEROS
10
20
30
40
50
60
70
80
90
15
25
35

🧱 5. ARQUITECTURA
src
 ├── modelo
 ├── dao
 ├── servicio
 ├── vista
 ├── controlador
 └── util

🧩 6. CLASE CONEXIÓN
package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    public static Connection getConexion() throws Exception {
        String url = "jdbc:oracle:thin:@localhost:1521:XE";
        String user = "system";
        String pass = "123456";

        return DriverManager.getConnection(url, user, pass);
    }
}

📘 7. SERVICIO EXCEL
package servicio;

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

🗄️ 8. DAO (LLAMADA AL SP)
package dao;

import util.Conexion;
import java.sql.CallableStatement;
import java.sql.Connection;

public class SumaDAO {

    public void registrarSuma(double total) throws Exception {
        Connection con = Conexion.getConexion();

        String sql = "{CALL SP_REGISTRAR_SUMA(?)}";

        CallableStatement cs = con.prepareCall(sql);
        cs.setDouble(1, total);

        cs.execute();

        cs.close();
        con.close();
    }
}

⚙️ 9. SERVICIO DE NEGOCIO
package servicio;

import dao.SumaDAO;

public class SumaService {

    private SumaDAO dao = new SumaDAO();

    public void guardarResultado(double total) throws Exception {
        dao.registrarSuma(total);
    }
}

🖥️ 10. VISTA (SWING)
package vista;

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

🎮 11. CONTROLADOR
package controlador;

import vista.Vista;
import servicio.ExcelService;
import servicio.SumaService;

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

🚀 12. MAIN
import vista.Vista;
import controlador.Controlador;

public class Main {
    public static void main(String[] args) {
        Vista vista = new Vista();
        new Controlador(vista);

        vista.setVisible(true);
    }
}

📊 13. GENERAR EXCEL AUTOMÁTICO (OPCIONAL)
package util;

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

✅ RESULTADO FINAL

✔ Carga de Excel
✔ Visualización en JTable
✔ Suma automática
✔ Persistencia en Oracle mediante SP
✔ Archivo de prueba incluido

🔧 RECOMENDACIONES TECNICAS:
Validar que el Excel contenga únicamente valores numéricos
Manejar excepciones SQL de forma más granular
Externalizar configuración (.properties)
Implementar pool de conexiones (ej: HikariCP) :. . / .
