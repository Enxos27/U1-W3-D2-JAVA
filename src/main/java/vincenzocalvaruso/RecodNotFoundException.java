package vincenzocalvaruso;

public class RecodNotFoundException extends RuntimeException {
    public RecodNotFoundException(long id) {
        super("Impossibile trovare il recod con id: " + id);
    }
}
