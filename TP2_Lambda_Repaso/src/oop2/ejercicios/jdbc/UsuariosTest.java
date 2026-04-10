package oop2.ejercicios.jdbc;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class UsuariosTest {
	@Test
    void testFlujoDeBaseDeDatos() {
        // Usamos una base de datos en memoria para el test
        String jdbcUrl = "jdbc:derby:memory:testDB;create=true";
        UsuariosDDL ddl = new UsuariosDDL(jdbcUrl);
        Usuarios usuarios = new Usuarios(jdbcUrl);

        // Verificamos que no explote al ejecutar la lógica refactorizada
        assertDoesNotThrow(() -> {
            ddl.crearTablaUsuarios();
            usuarios.insertar("Facundo", "facu@test.com");
            usuarios.actualizarEmail(1, "facu.nuevo@test.com");
        });
    }
}
