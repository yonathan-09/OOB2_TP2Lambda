package oop2.lambdas.permissions1;

import java.util.Collections;
import java.util.List;
/**
 * EJERCICIO 5 TP2.1
 */
public class Productos {
	public static final String SIN_PERMISOS = "No tiene los permisos necesarios";
	private List<Producto> productos;
	private SecuritySubSystem security;

	public Productos(List<Producto> productos, SecuritySubSystem security) {
		this.security = security;
		this.productos = productos;
	}

	/**
	 * MÉTODO MOTOR: Centraliza la validación de seguridad. Recibe el userId y la
	 * acción (lambda) a realizar.
	 */
	private <T> T ejecutarSiTienePermiso(String userId, SecurityAction<T> accion) {
		if (!this.security.checkPermission(userId)) {
			throw new RuntimeException(SIN_PERMISOS);
		}
		return accion.ejecutar();
	}

	// --- MÉTODOS REFACTORIZADOS ---

	public void addProducto(String userId, Producto producto) {
		ejecutarSiTienePermiso(userId, () -> {
			this.productos.add(producto);
			return null; // Usamos null porque el método original es void
		});
	}

	public void removeProducto(String userId, Producto producto) {
		ejecutarSiTienePermiso(userId, () -> {
			this.productos.remove(producto);
			return null;
		});
	}

	public List<Producto> listAll(String userId) {
		return ejecutarSiTienePermiso(userId, () -> Collections.unmodifiableList(this.productos));
	}

	int cantidad() {
		return this.productos.size();
	}

	boolean contiene(Producto unProducto) {
		return this.productos.contains(unProducto);
	}
}
