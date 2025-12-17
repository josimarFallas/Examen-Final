package DAO;

import util.DB;
import java.sql.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class EmpleadoDao {

    public Map<Integer, String> listarEmpleados() throws SQLException {
        Map<Integer, String> empleados = new LinkedHashMap<>();

        String sql = "SELECT id_empleado, nombre FROM empleados ORDER BY nombre";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                empleados.put(rs.getInt("id_empleado"), rs.getString("nombre"));
            }
        }
        return empleados;
    }
}
