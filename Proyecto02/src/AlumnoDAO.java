import java.sql.Connection;
import java.sql.PreparedStatement;

public class AlumnoDAO {

    public void insertarAlumno(Alumno alumno) {

        try {

            Connection conexion = Conexion.conectar();

            String sql =
                    "INSERT INTO alumnos VALUES(?,?,?,?,?)";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setString(1, alumno.getCarnet());
            ps.setString(2, alumno.getNombres());
            ps.setString(3, alumno.getApellidos());
            ps.setString(4, alumno.getSeccion());
            ps.setDouble(5, alumno.getNota());

            ps.executeUpdate();

            System.out.println("Alumno agregado");

            conexion.close();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }
    }
}