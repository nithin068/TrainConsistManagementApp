import java.util.HashMap;
import java.util.Map;

// UC6: Map Bogie to Capacity using HashMap
public class TrainConsistAppUC6 {

    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App - UC6 ===\n");

        // Initialize HashMap to store bogie-capacity mapping
        Map<String, Integer> bogieCapacityMap = new HashMap<>();

        // Insert bogies and their seating capacities
        bogieCapacityMap.put("Sleeper", 72);
        bogieCapacityMap.put("AC Chair", 54);
        bogieCapacityMap.put("First Class", 36);

        // Iterate over the map and display bogie capacities
        System.out.println("Bogie Capacities:");
        for (Map.Entry<String, Integer> entry : bogieCapacityMap.entrySet()) {
            System.out.println("Bogie: " + entry.getKey() + " | Capacity: " + entry.getValue() + " seats");
        }
    }
}