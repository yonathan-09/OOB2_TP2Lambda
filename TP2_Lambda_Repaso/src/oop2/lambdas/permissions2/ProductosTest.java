package oop2.lambdas.permissions2;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

class ProductosTest {
	@Test
	void testPermisosEspecíficos() {
		SecuritySubSystem security = new SecuritySubSystem();
		Productos p = new Productos(new ArrayList<>(), security);
		Producto prod = new Producto(null);

		// Probamos que el usuario "1" puede hacer todo
		assertDoesNotThrow(() -> p.addProducto("1", prod));

		// Probamos que otro usuario falla en acciones específicas
		assertThrows(RuntimeException.class, () -> p.removeProducto("invitado", prod));
	}

}
