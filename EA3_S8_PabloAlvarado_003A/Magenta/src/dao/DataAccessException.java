// Excepción personalizada para manejar errores técnicos de acceso a la base de datos.

package dao;

public class DataAccessException extends RuntimeException {
    public DataAccessException(String message, Throwable cause) {
        super(message, cause);
    }
    public DataAccessException(String message) { super(message); }
}
