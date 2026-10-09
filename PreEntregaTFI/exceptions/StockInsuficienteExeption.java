package exceptions;

public class StockInsuficienteExeption extends RuntimeException {
    public StockInsuficienteExeption(String message) {
        super(message);
    }
}
