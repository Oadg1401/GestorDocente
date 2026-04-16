package Libreria;

import java.sql.*;
import java.util.ArrayList;

public class ADO_Docente {
    ArrayList<Docente> ListaDocentes = new ArrayList<>();
    Docente od = new Docente();
    Connection conexion = null;

    public Connection GetConnection() {
        try {
            String nombreServidor = "localhost";
            String puerto = "3306";
            String nombreBD = "INSCRIPCIONES";
            String nombreUsuario = "root";
            String llave = ""; 

            String CadenaConexion = String.format(
                "jdbc:mysql://%s:%s/%s?user=%s&password=%s&useSSL=false&allowPublicKeyRetrieval=true",
                nombreServidor, puerto, nombreBD, nombreUsuario, llave
            );

            conexion = DriverManager.getConnection(CadenaConexion);
            return conexion;
        } catch (Exception e) {
            System.out.println("Error de conexión: " + e.getMessage());
            return null;
        }
    }

    public int existeDocente(int numInterno) {
        try {
            int estado;
            conexion = GetConnection();
            PreparedStatement pstm = conexion.prepareStatement("{call sp_existeDocente(?)}");
            pstm.setInt(1, numInterno);
            ResultSet rs = pstm.executeQuery();
            rs.next();
            estado = rs.getInt(1);
            rs.close();
            pstm.close();
            return estado;
        } catch (SQLException e) {
            return -1;
        }
    }

    public boolean agregarDocente(Docente d) {
        try {
            conexion = GetConnection();
            // Ahora son 10 parámetros (?)
            PreparedStatement pstm = conexion.prepareStatement("{call sp_agregarDocente(?,?,?,?,?,?,?,?,?,?)}");
            pstm.setInt(1, d.getNumeroInterno());
            pstm.setString(2, d.getRun());
            pstm.setString(3, d.getNombre());
            pstm.setString(4, d.getAppat());
            pstm.setString(5, d.getApmat());
            pstm.setString(6, d.getDireccion());
            pstm.setString(7, d.getTelefono());
            pstm.setString(8, d.getEmail());
            pstm.setString(9, d.getEstado());
            pstm.setInt(10, d.getIdProfesion());
            pstm.execute();
            pstm.close();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean actualizarDocente(Docente d) {
        try {
            conexion = GetConnection();
            PreparedStatement pstm = conexion.prepareStatement("{call sp_actualizarDocente(?,?,?,?,?,?,?,?,?,?)}");
            pstm.setInt(1, d.getNumeroInterno());
            pstm.setString(2, d.getRun());
            pstm.setString(3, d.getNombre());
            pstm.setString(4, d.getAppat());
            pstm.setString(5, d.getApmat());
            pstm.setString(6, d.getDireccion());
            pstm.setString(7, d.getTelefono());
            pstm.setString(8, d.getEmail());
            pstm.setString(9, d.getEstado());
            pstm.setInt(10, d.getIdProfesion());
            pstm.execute();
            pstm.close();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean eliminarDocente(int numInterno) {
        try {
            conexion = GetConnection();
            PreparedStatement pstm = conexion.prepareStatement("{call sp_eliminarDocente(?)}");
            pstm.setInt(1, numInterno);
            pstm.execute();
            pstm.close();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean consultarDocente(int numInterno) {
        try {
            conexion = GetConnection();
            PreparedStatement pstm = conexion.prepareStatement("{call sp_consultarDocente(?)}");
            pstm.setInt(1, numInterno);
            ResultSet rs = pstm.executeQuery();
            if (rs.next()) {
                od.setNumeroInterno(rs.getInt(1));
                od.setRun(rs.getString(2));
                od.setNombre(rs.getString(3));
                od.setAppat(rs.getString(4));
                od.setApmat(rs.getString(5));
                od.setDireccion(rs.getString(6));
                od.setTelefono(rs.getString(7));
                od.setEmail(rs.getString(8));
                od.setEstado(rs.getString(9));
                od.setIdProfesion(rs.getInt(10)); // idProfesion ahora es la posición 10
                pstm.close();
                return true;
            }
            return false;
        } catch (SQLException e) {
            return false;
        }
    }

    public Docente obtenerDatosDocente() {
        return od;
    }

    public boolean consultarXtodosDocentes() {
        try {
            ListaDocentes.clear();
            conexion = GetConnection();
            PreparedStatement pstm = conexion.prepareStatement("{call sp_consultarTodoDoc()}");
            ResultSet rs = pstm.executeQuery();
            while (rs.next()) {
                Docente d = new Docente();
                d.setNumeroInterno(rs.getInt(1));
                d.setRun(rs.getString(2));
                d.setNombre(rs.getString(3));
                d.setAppat(rs.getString(4));
                d.setApmat(rs.getString(5));
                d.setDireccion(rs.getString(6));
                d.setTelefono(rs.getString(7));
                d.setEmail(rs.getString(8));
                d.setEstado(rs.getString(9));
                d.setIdProfesion(rs.getInt(10));
                ListaDocentes.add(d);
            }
            rs.close();
            pstm.close();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean consultarDocentesPorCriterio(String criterio) {
        try {
            ListaDocentes.clear();
            conexion = GetConnection();
            PreparedStatement pstm = conexion.prepareStatement("{call sp_consultarDocentesCriterio(?)}");
            pstm.setString(1, criterio);
            ResultSet rs = pstm.executeQuery();
            while (rs.next()) {
                Docente d = new Docente();
                d.setNumeroInterno(rs.getInt(1));
                d.setRun(rs.getString(2));
                d.setNombre(rs.getString(3));
                d.setAppat(rs.getString(4));
                d.setApmat(rs.getString(5));
                d.setDireccion(rs.getString(6));
                d.setTelefono(rs.getString(7));
                d.setEmail(rs.getString(8));
                d.setEstado(rs.getString(9));
                d.setIdProfesion(rs.getInt(10));
                ListaDocentes.add(d);
            }
            rs.close();
            pstm.close();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    public ArrayList<Docente> obtenerDatosDocentes() {
        return ListaDocentes;
    }
}