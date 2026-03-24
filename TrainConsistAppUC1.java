import java.util.ArrayList;
import java.util.List;

// UC1: Initialize Train and Display Consist Summary
public class TrainConsistAppUC1 {

    public static void main(String[] args) {
        // Welcome message
        System.out.println("=== Train Consist Management App ===\n");

        // Initialize an empty list of bogies
        List<String> trainConsist = new ArrayList<>();

        // Display initial bogie count
        System.out.println("Initial bogie count: " + trainConsist.size());

        // Program continues...
        System.out.println("\nTrain consist initialized. Ready to add bogies.");
    }
}