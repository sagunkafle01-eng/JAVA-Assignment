import java.util.ArrayList;
import java.util.list;

public class CommutePlanner {

    public static void planMyCommute(String origin, String destination, RouteValidator validator, NavigationService navigator) {
        System.out.println("Planning your commute from " + origin + " to " + destination + "...");
        try {
            navigator.navigate(origin, destination, validator);
        } catch (NavigationFailedException e) {
            Throwable cause = e.getCause();
            if (cause != null) {
                System.out.println("Cannot plan: Invalid route details - " + cause.getMessage());
            } else {
                System.out.println("Cannot plan: GPS issue - " + e.getMessage());
            }
        } finally {
            System.out.println("Commute planning for " + origin + " to " + destination + " completed.");
        }
    }

    public static void main(String[] args) {
        KathmanduTrafficValidator validator = new KathmanduTrafficValidator();
        GPSNavigationModule navigator = new GPSNavigationModule();

        planMyCommute("Baneshwor", "Baneshwor", validator, navigator);
        System.out.println();

        planMyCommute("Thamel", "Patan", validator, navigator);
        System.out.println();

        planMyCommute("Kalanki", "Balaju", validator, navigator);
        System.out.println();

        planMyCommute("Chabahil", "Bouddha", validator, navigator);
    }
}
