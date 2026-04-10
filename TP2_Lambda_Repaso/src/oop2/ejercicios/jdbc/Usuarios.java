package oop2.ejercicios.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * EJERCICIO 4 DEL (TP2.1)
 */
public class Usuarios {

	private final String jdbcUrl;

	public Usuarios(String jdbcUrl) {
		this.jdbcUrl = jdbcUrl;
	}

	/**
	 * METODO MOTOR: Centraliza la gestin de transacciones. Este metodo se encarga
	 * del Connect, Commit y Rollback.
	 */
	private void ejecutarEnTransaccion(SqlAction accion) {
		try (Connection connection = DriverManager.getConnection(this.jdbcUrl)) {
			connection.setAutoCommit(false);
			try {
				// Ejecutamos la logica que viene por la Lambda
				accion.ejecutar(connection);
				connection.commit();
			} catch (SQLException e) {
				connection.rollback();
				throw new RuntimeException("Error en la transacción, se realizó rollback", e);
			}
		} catch (SQLException e) {
			throw new RuntimeException("Error de conexión a la base de datos", e);
		}
	}

	// --- METODOS REFACTORIZADOS ---

	public void insertar(String nombre, String email) {
		ejecutarEnTransaccion(connection -> {
			try (PreparedStatement ps = connection
					.prepareStatement("INSERT INTO usuarios (nombre, email) VALUES (?, ?)")) {
				ps.setString(1, nombre);
				ps.setString(2, email);
				ps.executeUpdate();
			}
		});
	}

	public void actualizarEmail(int id, String nuevoEmail) {
		ejecutarEnTransaccion(connection -> {
			try (PreparedStatement ps = connection.prepareStatement("UPDATE usuarios SET email = ? WHERE id = ?")) {
				ps.setString(1, nuevoEmail);
				ps.setInt(2, id);
				ps.executeUpdate();
			}
		});
	}
}