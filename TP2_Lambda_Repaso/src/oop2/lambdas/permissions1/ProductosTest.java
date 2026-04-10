package oop2.lambdas.permissions1;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

class ProductosTest {

	@Test
    void testSeguridadBloqueaUsuarioInvalido() {
        SecuritySubSystem security = new SecuritySubSystem();
        Productos productos = new Productos(new ArrayList<>(), security);

        // Usuario "1" tiene permiso
        assertDoesNotThrow(() -> productos.listAll("1"));

        // Usuario "99" NO tiene permiso, debe lanzar RuntimeException
        assertThrows(RuntimeException.class, () -> {
            productos.listAll("99");
        }, "Debería haber lanzado error de permisos");
    }

}
