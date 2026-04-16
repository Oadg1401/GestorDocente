package Aplicacion;

import Libreria.Docente;
import Libreria.ADO_Docente;
import java.util.ArrayList;

public class testDocente {

    public static void main(String[] args) {
        // Instancia de la clase lógica
        ADO_Docente ado = new ADO_Docente();

        System.out.println("=== INICIANDO PRUEBAS DE SISTEMA DOCENTE ===");

        // 1. CREAR OBJETO DE PRUEBA (Sin idComuna)
        // Estructura: numInterno, run, nombre, appat, apmat, direccion, telefono, email, estado, idProfesion
        Docente nuevoDoc = new Docente(700, "12345678-9", "Ricardo", "Milos", "Duarte", 
                                      "Calle Ficticia 123", "+569888877", "ricardo@u.cl", "A", 3);

        // 2. PRUEBA: AGREGAR REGISTRO
        System.out.println("\n1. Probando Agregar Docente...");
        if (ado.agregarDocente(nuevoDoc)) {
            System.out.println("-> OK: Docente registrado correctamente.");
        } else {
            System.out.println("-> ERROR: No se pudo agregar el docente.");
        }

        // 3. PRUEBA: VERIFICAR SI EXISTE
        System.out.println("\n2. Probando Verificar Existencia (ID 700)...");
        int existe = ado.existeDocente(700);
        if (existe == 1) {
            System.out.println("-> OK: El registro existe en la base de datos.");
        } else {
            System.out.println("-> AVISO: Registro no encontrado.");
        }

        // 4. PRUEBA: CONSULTAR POR DATOS DE UN REGISTRO (INDIVIDUAL)
        System.out.println("\n3. Probando Consultar Un Registro...");
        if (ado.consultarDocente(700)) {
            Docente d = ado.obtenerDatosDocente();
            System.out.println("-> OK: Datos recuperados:");
            System.out.println("   Nombre Completo: " + d.getNombre() + " " + d.getAppat());
            System.out.println("   Email: " + d.getEmail());
        }

        // 5. PRUEBA: ACTUALIZAR REGISTRO
        System.out.println("\n4. Probando Actualizar (Cambiando Email y Teléfono)...");
        nuevoDoc.setEmail("ricardo.nuevo@u.cl");
        nuevoDoc.setTelefono("+569000000");
        if (ado.actualizarDocente(nuevoDoc)) {
            System.out.println("-> OK: Registro actualizado.");
        }

        // 6. PRUEBA: CONSULTAR POR CRITERIO (Ejemplo: Buscar por Apellido 'Milos')
        System.out.println("\n5. Probando Consultar por Criterio ('Milos')...");
        if (ado.consultarDocentesPorCriterio("Milos")) {
            ArrayList<Docente> filtro = ado.obtenerDatosDocentes();
            System.out.println("-> OK: Se encontraron " + filtro.size() + " coincidencias.");
        }

        // 7. PRUEBA: CONSULTAR TODOS LOS REGISTROS
        System.out.println("\n6. Probando Consultar Todos los Datos...");
        if (ado.consultarXtodosDocentes()) {
            ArrayList<Docente> listaCompleta = ado.obtenerDatosDocentes();
            System.out.println("-> Lista de Docentes en Sistema:");
            for (Docente d : listaCompleta) {
                System.out.println("   - ID: " + d.getNumeroInterno() + " | " + d.getNombre() + " " + d.getAppat());
            }
        }

        // 8. PRUEBA: ELIMINAR REGISTRO
        System.out.println("\n7. Probando Eliminar Docente (ID 700)...");
        if (ado.eliminarDocente(700)) {
            System.out.println("-> OK: Registro eliminado satisfactoriamente.");
        } else {
            System.out.println("-> ERROR: No se pudo eliminar.");
        }

        System.out.println("\n=== FIN DE LAS PRUEBAS ===");
    }
}