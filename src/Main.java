import java.sql.*;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/almacen";
        String user = "root";
        String password = "root";

        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            String sql="select * from usuarios_cliente";
            Statement stm = connection.createStatement();
            ResultSet rs=stm.executeQuery(sql);

            System.out.println("DATOS DE LA TABLA");
            while (rs.next()){
                System.out.println(rs.getInt("id"));
                System.out.println(rs.getString("nombre"));
                System.out.println(rs.getString("correo"));
                System.out.println(rs.getString("password"));
            }


            if (connection != null) {
                System.out.println("Conexion exitosa");
            }

        } catch (SQLException e) {
            System.out.println("No se pudo conectar: " + e.getMessage());
        }
    }
}
