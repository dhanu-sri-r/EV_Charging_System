import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static VehicleRegistration vehicleRegistration = new VehicleRegistration();
    private static ArrayList<ChargingStation> stationList = new ArrayList<>();
    private static QueueManager queueManager = new QueueManager();
    private static ChargingHistory chargingHistory = new ChargingHistory();
    private static Graph graph = new Graph();
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        setupStations(); 
        setupGraph();   
        int choice;
        do {
            printMenu();
            choice = readInt("Enter your choice(1-9): ");
            switch (choice) {
                case 1:
                    registerVehicle();
                    break;
                case 2:
                    vehicleRegistration.viewVehicles();
                    break;
                case 3:
                    bookChargingSlot();
                    break;
                case 4:
                    queueManagementMenu();
                    break;
                case 5:
                    queueManager.displayQueue();
                    break;
                case 6:
                    chargingHistory.displayHistory();
                    break;
                case 7:
                    processPayment();
                    break;
                case 8:
                    findNearestStation();
                    break;
                case 9:
                    System.out.println("\nExiting application. Thank you for using EV Charging System!");
                    break;
                default:
                    System.out.println("\n Invalid choice. Please try again.");
            }
        } while (choice != 9);
        scanner.close();
    }
    private static void setupStations() {
        stationList.add(new ChargingStation("S1", "Station A", 2));
        stationList.add(new ChargingStation("S2", "Station B", 1));
        stationList.add(new ChargingStation("S3", "Station C", 2));
        stationList.add(new ChargingStation("S4", "Station D", 1));
    }
    private static void setupGraph() {
        graph.addEdge("Station A", "Station B", 5);
        graph.addEdge("Station A", "Station C", 8);
        graph.addEdge("Station B", "Station D", 4);
        graph.addEdge("Station C", "Station D", 2);
    }
    private static void printMenu() {
        System.out.println("\n==============================");
        System.out.println(" EV Charging Station Management");
        System.out.println("==============================");
        System.out.println("1. Vehicle Registration");
        System.out.println("2. View Registered Vehicles");
        System.out.println("3. Book Charging Slot");
        System.out.println("4. Queue Management");
        System.out.println("5. Display Queue");
        System.out.println("6. Charging History");
        System.out.println("7. Payment");
        System.out.println("8. Find Nearest Charging Station");
        System.out.println("9. Exit");
    }
    private static void registerVehicle() {
        System.out.print("\nEnter Vehicle Number(eg. TN 38 1234) : ");
        String number = scanner.nextLine().trim();
        System.out.print("Enter Owner Name(eg. Hari)    : ");
        String owner = scanner.nextLine().trim();
        System.out.print("Enter Vehicle Type(eg. Scooty)   : ");
        String type = scanner.nextLine().trim();
        Vehicle vehicle = new Vehicle(number, owner, type);
        vehicleRegistration.registerVehicle(vehicle);
    }
    private static void bookChargingSlot() {
        if (vehicleRegistration.getVehicleList().isEmpty()) {
            System.out.println("\nNo vehicles registered yet. Please register a vehicle first.");
            return;
        }
        System.out.print("\nEnter Vehicle Number : ");
        String vehicleNumber = scanner.nextLine().trim();
        Vehicle vehicle = vehicleRegistration.searchVehicle(vehicleNumber);
        if (vehicle == null) {
            System.out.println(" Vehicle not found. Please register the vehicle first.");
            return;
        }
        displayStations();
        System.out.print("Select Station ID    : ");
        String stationId = scanner.nextLine().trim();
        ChargingStation station = findStationById(stationId);
        if (station == null) {
            System.out.println("! Invalid station ID.");
            return;
        }
        boolean booked = station.bookSlot();
        if (booked) {
            System.out.println("\nSlot booked successfully for vehicle " + vehicleNumber +" at " + station.getStationName() + "!");
        } else {
            System.out.println("\n " + station.getStationName() + " is full.");
            queueManager.enqueueVehicle(vehicleNumber);
        }
    }
    private static void queueManagementMenu() {
        System.out.println("\n----- Queue Management -----");
        System.out.println("1. Add Vehicle to Waiting Queue");
        System.out.println("2. Release a Slot (auto-assign to next waiting vehicle)");
        int choice = readInt("Enter choice: ");
        if (choice == 1) {
            System.out.print("Enter Vehicle Number to enqueue: ");
            String vehicleNumber = scanner.nextLine().trim();
            queueManager.enqueueVehicle(vehicleNumber);
        } else if (choice == 2) {
            displayStations();
            System.out.print("Select Station ID whose slot just became free(eg. S1): ");
            String stationId = scanner.nextLine().trim();
            ChargingStation station = findStationById(stationId);
            if (station == null) {
                System.out.println(" Invalid station ID.");
                return;
            }
            station.releaseSlot();
            System.out.println(" Slot released at " + station.getStationName() + ".");
            if (!queueManager.isEmpty()) {
                String nextVehicle = queueManager.dequeueVehicle();
                station.bookSlot();
                System.out.println(" Vehicle " + nextVehicle +" has been automatically assigned the free slot at " +
                        station.getStationName() + "!");
            } else {
                System.out.println("No vehicles were waiting. Slot remains free.");
            }
        } else {
            System.out.println(" Invalid choice.");
        }
    }
    private static void processPayment() {
        System.out.print("\nEnter Vehicle Number      : ");
        String vehicleNumber = scanner.nextLine().trim();
        System.out.print("Enter Station Name        : ");
        String stationName = scanner.nextLine().trim();
        double units = readDouble("Enter Units Consumed (kWh): ");
        double rate = readDouble("Enter Rate per Unit (₹)   : ");
        Payment payment = new Payment(vehicleNumber, units, rate);
        payment.displayPaymentDetails();
        System.out.print("\nSave this session to charging history? (y/n): ");
        String save = scanner.nextLine().trim();
        if (save.equalsIgnoreCase("y")) {
            System.out.print("Enter Date (dd-mm-yyyy) : ");
            String date = scanner.nextLine().trim();
            System.out.print("Enter Time (hh:mm)      : ");
            String time = scanner.nextLine().trim();
            ChargingHistory.HistoryRecord record = new ChargingHistory.HistoryRecord(
                vehicleNumber, stationName, date, time, units, payment.getTotalAmount());
            chargingHistory.addHistory(record);
        }
    }
    private static void findNearestStation() {
        displayStations();
        System.out.print("\nEnter source station name (e.g., Station A): ");
        String source = scanner.nextLine().trim();
        graph.findNearestStation(source);
    }
    private static void displayStations() {
        System.out.println("\n----- Charging Stations -----");
        for (ChargingStation station : stationList) {
            station.displaySlotInfo();
        }
    }
    private static ChargingStation findStationById(String stationId) {
        for (ChargingStation station : stationList) {
            if (station.getStationId().equalsIgnoreCase(stationId)) {
                return station;
            }
        }
        return null;
    }
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("! Please enter a valid whole number.");
            }
        }
    }
    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println(" Please enter a valid number.");
            }
        }
    }
}
