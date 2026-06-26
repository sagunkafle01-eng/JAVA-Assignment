class InvalidGuestCountException extends FestivalPlanningException {
    public InvalidGuestCountException(String message) {
        super(message);
    }
}

class BudgetExceededException extends FestivalPlanningException {
    public BudgetExceededException(String message) {
        super(message);
    }
}

public class TikaCeremony extends FestivalActivity {
    int expectedGuests;
    String mainFamilyElder;

    public TikaCeremony(double estimatedCost, int expectedGuests, String mainFamilyElder) {
        super("Tika Ceremony", estimatedCost);
        this.expectedGuests = expectedGuests;
        this.mainFamilyElder = mainFamilyElder;
    }

    @Override
    public void planActivity() throws FestivalPlanningException {
        if (expectedGuests < 5) {
            throw new InvalidGuestCountException("Not enough guests for a lively Tika! Is everyone on vacation?");
        }
        if (estimatedCost > 50000) {
            throw new BudgetExceededException("Tika budget too high! Is this for the whole village?");
        }
        System.out.println("Tika ceremony with " + mainFamilyElder + " planned successfully for " + expectedGuests + " guests!");
    }

    public static void main(String[] args) {
        TikaCeremony ceremony1 = new TikaCeremony(25000, 20, "Ram Bahadur Shrestha");
        TikaCeremony ceremony2 = new TikaCeremony(15000, 3, "Shyam Prasad Adhikari");
        TikaCeremony ceremony3 = new TikaCeremony(75000, 30, "Roshan Kumar Thapa");

        TikaCeremony[] ceremonies = {ceremony1, ceremony2, ceremony3};

        for (TikaCeremony ceremony : ceremonies) {
            ceremony.displayOverview();
            try {
                ceremony.planActivity();
            } catch (InvalidGuestCountException e) {
                System.out.println("Planning Warning (Guests): " + e.getMessage());
            } catch (BudgetExceededException e) {
                System.out.println("Planning Warning (Budget): " + e.getMessage());
            } catch (FestivalPlanningException e) {
                System.out.println("General Planning Error: " + e.getMessage());
            }
        }
    }
}
