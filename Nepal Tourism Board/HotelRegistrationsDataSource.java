import java.util.List;
import java.util.ArrayList;

class AuthenticationFailedException extends DataSourceAccessException {
    public AuthenticationFailedException(String message) {
        super(message);
    }
}

public class HotelRegistrationsDataSource extends TouristDataSource {

    public HotelRegistrationsDataSource() {
        super("Kathmandu Hotels Registrations");
    }

    @Override
    public List<String> fetchData() throws DataSourceAccessException {
        if (sourceName.contains("Hotels") && Math.random() < 0.2) {
            throw new AuthenticationFailedException("Hotel API authentication failed! Did someone forget the password again?");
        }
        List<String> data = new ArrayList<>();
        data.add("Guest: Ram Thapa, NP");
        data.add("Guest: Shyam Adhikari, NP");
        data.add("Guest: Alice Smith, AU");
        data.add("Guest: Roshan Karki, NP");
        return data;
    }

    public static void main(String[] args) {
        HotelRegistrationsDataSource source = new HotelRegistrationsDataSource();
        for (int i = 0; i < 5; i++) {
            try {
                List<String> data = source.fetchData();
                System.out.println("Fetched " + data.size() + " records from " + source.sourceName);
                for (String record : data) {
                    System.out.println("  " + record);
                }
            } catch (AuthenticationFailedException e) {
                System.out.println("Auth Error: " + e.getMessage());
            } catch (DataSourceAccessException e) {
                System.out.println("Data Source Error: " + e.getMessage());
            }
        }
    }
}
