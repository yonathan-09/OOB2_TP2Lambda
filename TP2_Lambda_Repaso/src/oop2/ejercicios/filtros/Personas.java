package oop2.ejercicios.filtros;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
/**
 * SOLUCION AL EJERCICIO 3 (TP2.1)
 */
public class Personas {

	/**
     * METODO MOTOR (Generico):
     * Este metodo elimina la duplicacion. Recibe la lista y la condicion.
     */
    private List<Persona> filtrar(List<Persona> listaOriginal, Predicate<Persona> condicion) {
        List<Persona> resultado = new ArrayList<>();
        for (Persona persona : listaOriginal) {
            // Evaluamos la condicion recibida por parametro
            if (condicion.test(persona)) {
                resultado.add(persona);
            }
        }
        return resultado;
    }

    // --- MÉTODOS REFACTORIZADOS USANDO LAMBDAS ---

    public List<Persona> nombresQueEmpiezanConE(List<Persona> p) {
        // Llamamos al motor y le pasamos la logica del Punto A
        return filtrar(p, (persona) -> persona.nombre().startsWith("E"));
    }

    public List<Persona> nombresCuyaCantidadDeLetrasEsPar(List<Persona> p) {
        // Llamamos al motor y le pasamos la logica del Punto B
        return filtrar(p, (persona) -> persona.nombre().length() % 2 == 0);
    }
}
