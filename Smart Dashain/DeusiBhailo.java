import java.util.List;
import java.util.ArrayList;

class NoRouteException extends FestivalPlanningException {
    public NoRouteException(String message) {
        super(message);
    }
}

public class DeusiBhailo extends FestivalActivity {
    List<String> plannedRoutes;
    int numberOfPerformers;

    public DeusiBhailo(double estimatedCost, List<String> plannedRoutes, int numberOfPerformers) {
        super("Deusi Bhailo Program", estimatedCost);
        this.plannedRoutes = plannedRoutes;
        this.numberOfPerformers = numberOfPerformers;
    }

    @Override
    public void planActivity() throws FestivalPlanningException {
        if (plannedRoutes.isEmpty()) {
            throw new NoRouteException("No routes planned for Deusi Bhailo! Are we just singing in the living room?");
        }
        if (numberOfPerformers < 3) {
            throw new FestivalPlanningException("Need at least 3 performers for a proper Deusi Bhailo!");
        }
        System.out.println("Deusi Bhailo program with " + numberOfPerformers + " performers planned for " + plannedRoutes.size() + " routes!");
    }

    public static void main(String[] args) {
        List<String> routes1 = new ArrayList<>();
        routes1.add("Putalisadak");
        routes1.add("Baneshwor");
        routes1.add("Koteshwor");

        List<String> routes2 = new ArrayList<>();

        List<String> routes3 = new ArrayList<>();
        routes3.add("Chabahil");

        DeusiBhailo event1 = new DeusiBhailo(8000, routes1, 6);
        DeusiBhailo event2 = new DeusiBhailo(5000, routes2, 5);
        DeusiBhailo event3 = new DeusiBhailo(4000, routes3, 2);

        DeusiBhailo[] events = {event1, event2, event3};

        for (DeusiBhailo event : events) {
            event.displayOverview();
            try {
                event.planActivity();
            } catch (NoRouteException e) {
                System.out.println("Planning Warning (Routes): " + e.getMessage());
            } catch (FestivalPlanningException e) {
                System.out.println("General Planning Error: " + e.getMessage());
            }
        }
    }
}
