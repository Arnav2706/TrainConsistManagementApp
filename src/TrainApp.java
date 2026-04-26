import java.util.*;
import java.util.regex.*;
import java.util.stream.*;

public class TrainApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App v1.0 ===");
        try {
            runAllUseCases();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void runAllUseCases() throws Exception {
        // === UC1 & UC2: ArrayList Operations ===
        System.out.println("\n--- UC1 & UC2: ArrayList ---");
        List<String> passengerBogies = new ArrayList<>();
        System.out.println("Initial bogie count: " + passengerBogies.size());        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");
        System.out.println("After adding: " + passengerBogies);
        passengerBogies.remove("AC Chair");
        System.out.println("Contains 'Sleeper'? " + passengerBogies.contains("Sleeper"));
        System.out.println("Final ArrayList: " + passengerBogies);    }
}