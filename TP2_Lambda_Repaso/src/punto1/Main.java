package punto1;

public class Main {

	public static void main(String[] args) {
		AprendiendoLambdas a = new AprendiendoLambdas();

		// --- RESOLUCIÓN DEL TRABAJO PRÁCTICO ---

		// 1. Invocación: unMetodo(B b)
		// Por qué: Recibe un parámetro y no tiene return (es void). Coincide con
		// interfaz B.
		a.unMetodo((b) -> {
			System.out.println("abcd" + b);
		});

		// 2. Invocación: unMetodo(A a)
		// Por qué: No recibe parámetros (paréntesis vacíos). Coincide con interfaz A.
		a.unMetodo(() -> System.out.println("abcd"));

		// 3. Invocación: unMetodo(B b)
		// Por qué: Recibe un parámetro y es void. El compilador prioriza B sobre C/D
		// porque no hay valor de retorno.
		a.unMetodo((variable) -> {
			System.out.println("abcd");
		});

		// 4. Invocación: unMetodo(C c)
		// Por qué: Recibe un parámetro y retorna un boolean.
		// NOTA: Usamos (String variable) para evitar el error de ambigüedad con el
		// genérico D.
		a.unMetodo((String variable) -> {
			System.out.println("abcd");
			return true;
		});

		// 5. Invocación: unMetodo(D d)
		// Por qué: Especifica el tipo Long en la entrada y retorna un valor numérico
		// (10L).
		a.unMetodo((Long variable) -> {
			System.out.println("abcd");
			return 10L;
		});
	}

}
