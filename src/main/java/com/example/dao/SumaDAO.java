package com.example.dao;

import com.example.util.Conexion;
import java.sql.CallableStatement;
import java.sql.Connection;

public class SumaDAO {

    public void registrarSuma(double total) throws Exception {
        Connection con = Conexion.getConexion();
        String sql = "{ CALL SP_REGISTRAR_SUMA(?) }";

        CallableStatement cs = con.prepareCall(sql);
        cs.setDouble(1, total);

        cs.execute();

        cs.close();
        con.close();
    }
}   
