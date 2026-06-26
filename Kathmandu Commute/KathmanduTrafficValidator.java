class SameLocationException extends InvalidRouteException {
    public SameLocationException(String message) {
        super(message);
    }
}

public class KathmanduTrafficValidator implements RouteValidator {

    @Override
    public boolean isValidCommuteRoute(String origin, String destination, double distanceKm) throws InvalidRouteException {
        if (origin.equalsIgnoreCase(destination)) {
            throw new SameLocationException("Origin and destination cannot be the same! Are you just spinning in circles, Damodar?");
        }
        if (distanceKm < 0.1 || distanceKm > 30) {
            throw new InvalidRouteException("Distance " + distanceKm + "km is unrealistic for Kathmandu commute!");
        }
        return true;
    }

    public static void main(String[] args) {
        KathmanduTrafficValidator validator = new KathmanduTrafficValidator();

        String[][] testCases = {
            {"Baneshwor", "Baneshwor"},
            {"Thamel", "Patan"},
            {"Kalanki", "Balaju"},
            {"Chabahil", "Bhaktapur"}
        };
        double[] distances = {5.0, 4.5, 0.05, 35.0};

        for (int i = 0; i < testCases.length; i++) {
            String origin = testCases[i][0];
            String destination = testCases[i][1];
            try {
                boolean result = validator.isValidCommuteRoute(origin, destination, distances[i]);
                if (result) {
                    System.out.println("Route from " + origin + " to " + destination + " is valid.");
                }
            } catch (SameLocationException e) {
                System.out.println("Same Location Error: " + e.getMessage());
            } catch (InvalidRouteException e) {
                System.out.println("Invalid Route Error: " + e.getMessage());
            }
        }
    }
}
