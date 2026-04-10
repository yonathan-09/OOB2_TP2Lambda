package oop2.lambdas.permissions2;

import java.util.Collections;
import java.util.List;
/**
 * EJERCICIO 6 TP2.1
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
     * MÉTODO MOTOR: Centraliza la validación.
     * param tienePermiso El resultado de llamar al método específico de SecuritySubSystem
     * param accion La lógica a ejecutar si el booleano es true
     */
    private <T> T validarYEjecutar(boolean tienePermiso, SecurityAction<T> accion) {
        if (!tienePermiso) {
            throw new RuntimeException(SIN_PERMISOS);
        }
        return accion.ejecutar();
    }

    // --- MÉTODOS REFACTORIZADOS ---

    public void addProducto(String userId, Producto producto) {
        // Pasamos el resultado del chequeo específico de "Add"
        validarYEjecutar(this.security.checkAddPermission(userId), () -> {
            this.productos.add(producto);
            return null;
        });
    }

    public void removeProducto(String userId, Producto producto) {
        // Pasamos el resultado del chequeo específico de "Remove"
        validarYEjecutar(this.security.checkRemovePermission(userId), () -> {
            this.productos.remove(producto);
            return null;
        });
    }

    public List<Producto> listAll(String userId) {
        // Pasamos el resultado del chequeo específico de "List"
        return validarYEjecutar(this.security.checkListPermission(userId), () -> 
            Collections.unmodifiableList(this.productos)
        );
    }

    int cantidad() {
        return this.productos.size();
    }

    boolean contiene(Producto unProducto) {
        return this.productos.contains(unProducto);
    }
}
