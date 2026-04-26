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
        }
        // === Prepare objects for UC7-UC10, UC14 ===
        System.out.println("\n--- UC14: Custom Exception ---");
        List<Bogie> bogieObjects = new ArrayList<>();
        try {
            bogieObjects.add(new Bogie("Sleeper", "Passenger", 72));
            bogieObjects.add(new Bogie("AC Chair", "Passenger", 60));
            bogieObjects.add(new Bogie("First Class", "Passenger", 24));
            bogieObjects.add(new Bogie("General", "Passenger", 90));
            // new Bogie("Invalid", "Passenger", 0); // Would throw exception
        } catch (InvalidCapacityException e) {
            System.out.println("Error: " + e.getMessage());
        }
        // === UC7: Comparator ===
        System.out.println("\n--- UC7: Sort Bogies by Capacity ---");
        List<Bogie> sortedBogies = new ArrayList<>(bogieObjects);
        sortedBogies.sort(Comparator.comparingInt(b -> b.capacity));
        System.out.println("Sorted by capacity:");
        sortedBogies.forEach(b -> System.out.println(b.name + " (" + b.capacity + ")"));
        // === UC8: Stream Filtering ===
        System.out.println("\n--- UC8: Stream Filtering ---");
        List<Bogie> highCapacityBogies = bogieObjects.stream()
                .filter(b -> b.capacity > 60)
                .collect(Collectors.toList());
        System.out.println("High Capacity Bogies (>60): ");
        highCapacityBogies.forEach(b -> System.out.println(b.name));
        // === UC9: Grouping by Type ===
        System.out.println("\n--- UC9: Group by Type ---");
        bogieObjects.add(new Bogie("Cargo A", "Goods", 0));
        Map<String, List<Bogie>> groupedBogies = bogieObjects.stream()
                .collect(Collectors.groupingBy(b -> b.type));
        for (String type : groupedBogies.keySet()) {
            System.out.println(type + ": " + groupedBogies.get(type).stream().map(b -> b.name).collect(Collectors.toList()));
        }
        // === UC10: Reduce (Total Seats) ===
        System.out.println("\n--- UC10: Reduce ---");
        int totalSeats = bogieObjects.stream()
                .filter(b -> b.type.equals("Passenger"))
                .map(b -> b.capacity)
                .reduce(0, Integer::sum);
        System.out.println("Total Passenger Seats: " + totalSeats);
        // === UC11: Regex Validation ===
        System.out.println("\n--- UC11: Regex Validation ---");
        String trainId = "TRN-1234";
        String cargoCode = "PET-AB";
        Pattern trainIdPattern = Pattern.compile("TRN-\\d{4}");
        Pattern cargoCodePattern = Pattern.compile("PET-[A-Z]{2}");
        System.out.println("Train ID valid: " + trainIdPattern.matcher(trainId).matches());
        System.out.println("Cargo Code valid: " + cargoCodePattern.matcher(cargoCode).matches());
        // === UC12: Safety Compliance (allMatch) ===
        System.out.println("\n--- UC12: Safety Compliance ---");
        List<GoodsBogie> goodsBogies = Arrays.asList(
                new GoodsBogie("Cylindrical", "Petroleum"),
                new GoodsBogie("Rectangular", "Coal")
        );
        boolean isSafe = goodsBogies.stream()
                .allMatch(g -> !g.shape.equals("Cylindrical") || g.cargo.equals("Petroleum"));
        System.out.println("Train is safety compliant: " + isSafe);
        // === UC13: Performance Comparison ===
        System.out.println("\n--- UC13: Performance Comparison ---");
        long startLoop = System.nanoTime();
        int loopCount = 0;
        for (Bogie b : bogieObjects) {
            if (b.capacity > 50) loopCount++;
        }
        long endLoop = System.nanoTime();

        long startStream = System.nanoTime();
        long streamCount = bogieObjects.stream().filter(b -> b.capacity > 50).count();
        long endStream = System.nanoTime();

        System.out.println("Loop time (ns): " + (endLoop - startLoop));
        System.out.println("Stream time (ns): " + (endStream - startStream));
        // === UC15: Safe Cargo Assignment (try-catch-finally) ===
        System.out.println("\n--- UC15: Safe Cargo Assignment ---");
        try {
            assignCargo("Rectangular", "Petroleum");
        } catch (CargoSafetyException e) {
            System.out.println("Exception caught: " + e.getMessage());
        } finally {
            System.out.println("Cargo assignment operation finalized.");
        }
        // === UC16: Bubble Sort ===
        System.out.println("\n--- UC16: Bubble Sort ---");
        int[] capacities = {72, 24, 60, 90};
        for (int i = 0; i < capacities.length - 1; i++) {
            for (int j = 0; j < capacities.length - 1 - i; j++) {
                if (capacities[j] > capacities[j + 1]) {
                    int temp = capacities[j];
                    capacities[j] = capacities[j + 1];
                    capacities[j + 1] = temp;
                }
            }
        }
        System.out.println("Bubble Sorted Capacities: " + Arrays.toString(capacities));
        // === UC17: Arrays.sort() ===
        System.out.println("\n--- UC17: Arrays.sort() ---");
        String[] bogieNames = {"Sleeper", "First Class", "AC Chair", "General"};
        Arrays.sort(bogieNames);
        System.out.println("Alphabetically sorted names: " + Arrays.toString(bogieNames));
        // === UC18: Linear Search ===
        System.out.println("\n--- UC18: Linear Search ---");
        String[] searchIds = {"BOG-101", "BOG-202", "BOG-303"};
        String searchKey = "BOG-202";
        boolean foundLinear = false;
        for (String id : searchIds) {
            if (id.equals(searchKey)) {
                foundLinear = true;
                break;
            }
        }
        System.out.println("Linear Search - Found " + searchKey + ": " + foundLinear);
        // === UC19: Binary Search ===
        System.out.println("\n--- UC19: Binary Search ---");
        Arrays.sort(searchIds);
        int low = 0, high = searchIds.length - 1;
        boolean foundBinary = false;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = searchIds[mid].compareTo(searchKey);
            if (cmp == 0) {
                foundBinary = true;
                break;
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        System.out.println("Binary Search - Found " + searchKey + ": " + foundBinary);
        // === UC20: Exception Handling During Search ===
        System.out.println("\n--- UC20: Exception Handling in Search ---");
        List<String> emptySearchList = new ArrayList<>();
        try {
            if (emptySearchList.isEmpty()) {
                throw new IllegalStateException("Cannot search: Bogie list is empty.");
            }
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }    }
    public static void assignCargo(String shape, String cargo) {
        if (shape.equals("Rectangular") && cargo.equals("Petroleum")) {
            throw new CargoSafetyException("Unsafe assignment: Petroleum cannot be assigned to Rectangular shape.");
        }
        System.out.println("Cargo assigned safely.");
    }
}

class Bogie {
    String name;
    String type;
    int capacity;
    public Bogie(String name, String type, int capacity) throws InvalidCapacityException {
        if (type.equals("Passenger") && capacity <= 0) {
            throw new InvalidCapacityException("Capacity must be greater than 0 for Passenger bogies.");
        }
        this.name = name;
        this.type = type;
        this.capacity = capacity;
    }
}
class GoodsBogie {
    String shape;
    String cargo;
    public GoodsBogie(String shape, String cargo) {
        this.shape = shape;
        this.cargo = cargo;
    }
}
class InvalidCapacityException extends Exception {
    public InvalidCapacityException(String message) { super(message); }
}
class CargoSafetyException extends RuntimeException {
    public CargoSafetyException(String message) { super(message); }
}