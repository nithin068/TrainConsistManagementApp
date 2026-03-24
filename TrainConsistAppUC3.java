import java.util.HashSet;
import java.util.Set;

// UC3: Track Unique Bogie IDs using HashSet
public class TrainConsistAppUC3 {

    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App - UC3 ===\n");

        // Initialize a HashSet to store unique bogie IDs
        Set<String> bogieIDs = new HashSet<>();

        // Add bogie IDs (including duplicates)
        bogieIDs.add("BG101");
        bogieIDs.add("BG102");
        bogieIDs.add("BG101"); // duplicate
        bogieIDs.add("BG103");
        bogieIDs.add("BG102"); // duplicate

        // Display unique bogie IDs
        System.out.println("Unique bogie IDs in the train consist: " + bogieIDs);
    }
}