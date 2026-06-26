import java.util.List;
import java.util.ArrayList;

class ConnectionLostException extends DataSourceAccessException {
    public ConnectionLostException(String message) {
        super(message);
    }
}

public class AirportArrivalsDataSource extends TouristDataSource {

    public AirportArrivalsDataSource() {
        super("Tribhuvan Airport Arrivals");
    }

    @Override
    public List<String> fetchData() throws DataSourceAccessException {
        if (sourceName.contains("Tribhuvan") && Math.random() < 0.3) {
            throw new ConnectionLostException("Airport data connection lost! Maybe a pigeon sat on the antenna?");
        }
        List<String> data = new ArrayList<>();
        data.add("Visitor: Ramesh Hamal, NP");
        data.add("Visitor: Sita Rai, NP");
        data.add("Visitor: John Carter, USA");
        data.add("Visitor: Emily White, UK");
        return data;
    }

    public static void main(String[] args) {
        AirportArrivalsDataSource source = new AirportArrivalsDataSource();
        for (int i = 0; i < 5; i++) {
            try {
                List<String> data = source.fetchData();
                System.out.println("Fetched " + data.size() + " records from " + source.sourceName);
                for (String record : data) {
                    System.out.println("  " + record);
                }
            } catch (ConnectionLostException e) {
                System.out.println("Connection Error: " + e.getMessage());
            } catch (DataSourceAccessException e) {
                System.out.println("Data Source Error: " + e.getMessage());
            }
        }
    }
}
