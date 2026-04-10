package oop2.ejercicios.filtros;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

class PersonasTest {
	@Test
    void testFiltrosDePersonas() {
        Personas gestor = new Personas();
        List<Persona> lista = Arrays.asList(
            new Persona("Enzo", "Perez"),   // Empieza con E, largo 4 (par)
            new Persona("Elena", "Gomez"),  // Empieza con E, largo 5 (impar)
            new Persona("Raul", "Lopez")    // No empieza con E, largo 4 (par)
        );

        // Prueba nombres con E
        List<Persona> conE = gestor.nombresQueEmpiezanConE(lista);
        assertEquals(2, conE.size(), "Deberían ser 2: Enzo y Elena");

        // Prueba nombres con largo par
        List<Persona> pares = gestor.nombresCuyaCantidadDeLetrasEsPar(lista);
        assertEquals(2, pares.size(), "Deberían ser 2: Enzo y Raul");
    }

}
