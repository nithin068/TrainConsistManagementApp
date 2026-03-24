import java.util.LinkedHashSet;
import java.util.Set;

// UC5: Preserve Insertion Order of Bogies using LinkedHashSet
public class TrainConsistAppUC5 {

    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App - UC5 ===\n");

        // Initialize LinkedHashSet for train formation
        Set<String> trainFormation = new LinkedHashSet<>();

        // Attach bogies
        trainFormation.add("Engine");
        trainFormation.add("Sleeper");
        trainFormation.add("Cargo");
        trainFormation.add("Guard");

        // Attempt to attach a duplicate bogie (Sleeper)
        trainFormation.add("Sleeper");

        // Display the final formation
        System.out.println("Train formation with insertion order preserved (duplicates removed): " + trainFormation);
    }
}