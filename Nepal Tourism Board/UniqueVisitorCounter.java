import java.util.List;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

class EmptyDataException extends DataProcessingException {
    public EmptyDataException(String message) {
        super(message);
    }
}

public class UniqueVisitorCounter implements DataProcessor {

    @Override
    public List<String> process(List<String> rawData) throws DataProcessingException {
        if (rawData.isEmpty()) {
            throw new EmptyDataException("No raw data to process! Did all tourists go missing?");
        }
        Set<String> uniqueNames = new HashSet<>();
        for (String entry : rawData) {
            if (entry.contains(":") && entry.contains(",")) {
                String afterColon = entry.substring(entry.indexOf(":") + 1).trim();
                String name = afterColon.substring(0, afterColon.lastIndexOf(",")).trim();
                uniqueNames.add(name);
            }
        }
        List<String> result = new ArrayList<>();
        result.add("Unique Visitors: " + uniqueNames.size());
        return result;
    }

    public static void main(String[] args) {
        UniqueVisitorCounter counter = new UniqueVisitorCounter();

        List<String> emptyList = new ArrayList<>();
        try {
            counter.process(emptyList);
        } catch (EmptyDataException e) {
            System.out.println("Empty Data Error: " + e.getMessage());
        } catch (DataProcessingException e) {
            System.out.println("Processing Error: " + e.getMessage());
        }

        List<String> sampleData = new ArrayList<>();
        sampleData.add("Visitor: Ram Thapa, NP");
        sampleData.add("Visitor: Sita Rai, NP");
        sampleData.add("Guest: Ram Thapa, NP");
        sampleData.add("Guest: Roshan Karki, NP");
        sampleData.add("Visitor: Alice Smith, AU");

        try {
            List<String> result = counter.process(sampleData);
            for (String r : result) {
                System.out.println(r);
            }
        } catch (DataProcessingException e) {
            System.out.println("Processing Error: " + e.getMessage());
        }
    }
}
