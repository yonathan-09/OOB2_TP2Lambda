package oop2.ejercicios.jdbc;
import java.sql.Connection;
import java.sql.SQLException;

//Esta interfaz representa una accion que recibe una 
//Connection y puede lanzar una SQLException

public interface SqlAction {
	void ejecutar(Connection connection) throws SQLException;
}
