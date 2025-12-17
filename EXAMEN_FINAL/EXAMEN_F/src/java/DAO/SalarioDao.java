package DAO;

import modelo.Salario;
import util.DB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SalarioDao {

    public List<Salario> obtenerSalariosPeriodo(int idEmpleado, int anioActual) throws SQLException {
        int anioAnterior = anioActual - 1;
        List<Salario> lista = new ArrayList<>();


        String sql =
            "SELECT mes, anio, salario_bruto " +
            "FROM salarios " +
            "WHERE id_empleado = ? AND ( " +
            "   (anio = ? AND mes = 12) " +
            "   OR (anio = ? AND mes BETWEEN 1 AND 11) " +
            ") " +
            "ORDER BY anio, mes";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idEmpleado);
            ps.setInt(2, anioAnterior);
            ps.setInt(3, anioActual);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Salario(
                            rs.getInt("mes"),
                            rs.getInt("anio"),
                            rs.getDouble("salario_bruto")
                    ));
                }
            }
        }
        return lista;
    }
}
