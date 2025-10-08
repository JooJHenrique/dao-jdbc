package database;

import java.io.Serial;

public class DataBaseIntegrityException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    public DataBaseIntegrityException(String message) {
        super(message);
    }
}
