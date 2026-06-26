class InvalidRouteException extends Exception {
    public InvalidRouteException(String message) {
        super(message);
    }
    public InvalidRouteException(String message, Throwable cause) {
        super(message, cause);
    }
}

public interface RouteValidator {
    boolean isValidCommuteRoute(String origin, String destination, double distanceKm) throws InvalidRouteException;
}
