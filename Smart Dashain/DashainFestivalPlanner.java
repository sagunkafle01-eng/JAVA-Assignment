import java.util.List;
import java.util.ArrayList;

public class DashainFestivalPlanner {

    public static void executeFestivalPlan(List<FestivalActivity> activities) {
        for (FestivalActivity activity : activities) {
            activity.displayOverview();
            try {
                activity.planActivity();
            } catch (InvalidGuestCountException e) {
                System.out.println("Planning Warning (Guests): " + e.getMessage());
            } catch (BudgetExceededException e) {
                System.out.println("Planning Warning (Budget): " + e.getMessage());
            } catch (NoRouteException e) {
                System.out.println("Planning Warning (Routes): " + e.getMessage());
            } catch (FestivalPlanningException e) {
                System.out.println("General Planning Error: " + e.getMessage());
            } finally {
                System.out.println("Activity planning attempt for " + activity.activityName + " completed.");
            }
        }
    }

    public static void main(String[] args) {
        List<FestivalActivity> festivalPlan = new ArrayList<>();

        festivalPlan.add(new TikaCeremony(30000, 25, "Ram Bahadur Shrestha"));
        festivalPlan.add(new TikaCeremony(15000, 2, "Shyam Prasad Adhikari"));
        festivalPlan.add(new TikaCeremony(80000, 40, "Roshan Kumar Thapa"));

        List<String> routes1 = new ArrayList<>();
        routes1.add("Putalisadak");
        routes1.add("Baneshwor");
        routes1.add("Koteshwor");
        festivalPlan.add(new DeusiBhailo(9000, routes1, 7));

        List<String> emptyRoutes = new ArrayList<>();
        festivalPlan.add(new DeusiBhailo(6000, emptyRoutes, 4));

        List<String> routes2 = new ArrayList<>();
        routes2.add("Chabahil");
        festivalPlan.add(new DeusiBhailo(5000, routes2, 1));

        executeFestivalPlan(festivalPlan);
    }
}
