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
        System.out.println("Final ArrayList: " + passengerBogies);
        // === UC3: HashSet (Unique Bogie IDs) ===
        System.out.println("\n--- UC3: HashSet ---");
        Set<String> uniqueBogieIds = new HashSet<>();
        uniqueBogieIds.add("BOG-101");
        uniqueBogieIds.add("BOG-102");
        uniqueBogieIds.add("BOG-101"); // Duplicate
        System.out.println("Unique Bogie IDs: " + uniqueBogieIds);
        // === UC4: LinkedList (Ordered Bogie IDs) ===
        System.out.println("\n--- UC4: LinkedList ---");
        LinkedList<String> consistList = new LinkedList<>();
        consistList.add("Engine");
        consistList.add("Sleeper");
        consistList.add("AC");
        consistList.add("Cargo");
        consistList.add("Guard");
        consistList.add(2, "Pantry Car");
        consistList.removeFirst();
        consistList.removeLast();
        System.out.println("Ordered Train Consist: " + consistList);
        // === UC5: LinkedHashSet (Preserve Insertion Order) ===
        System.out.println("\n--- UC5: LinkedHashSet ---");
        Set<String> formation = new LinkedHashSet<>();
        formation.add("Engine");
        formation.add("Sleeper");
        formation.add("Cargo");
        formation.add("Guard");
        formation.add("Sleeper"); // Duplicate ignored
        System.out.println("Train Formation (LinkedHashSet): " + formation);
        // === UC6: HashMap (Map Bogie to Capacity) ===
        System.out.println("\n--- UC6: HashMap ---");
        Map<String, Integer> capacityMap = new HashMap<>();
        capacityMap.put("Sleeper", 72);
        capacityMap.put("AC Chair", 60);
        capacityMap.put("First Class", 24);
        for (Map.Entry<String, Integer> entry : capacityMap.entrySet()) {
            System.out.println(entry.getKey() + " -> Capacity: " + entry.getValue());
        }    }
}