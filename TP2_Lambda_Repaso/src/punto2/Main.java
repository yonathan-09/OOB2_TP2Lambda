package punto2;

//3. Clase Main con las resoluciones específicas
public class Main {

	public static void main(String[] args) {
		AprendiendoLambdas objeto = new AprendiendoLambdas();

		// --- RESOLUCIÓN PUNTO 2.a ---
		// Consigna: Imprimir true si el largo es par, false si es impar.
		// La lambda recibe 's' (que será "abcd") y verifica si el resto de dividir por
		// 2 es 0.
		System.out.print("Punto A (Largo de 'abcd' es par?): ");
		objeto.unMetodo((s) -> s.length() % 2 == 0);

		// --- RESOLUCIÓN PUNTO 2.b ---
		// Consigna: Imprimir true si empieza con "a" minúscula.
		// Usamos el método startsWith de la clase String.
		System.out.print("Punto B ('abcd' empieza con 'a'?): ");
		objeto.unMetodo((s) -> s.startsWith("a"));
	}

}
