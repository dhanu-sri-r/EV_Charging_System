import java.util.ArrayList;

public class VehicleRegistration {
    private ArrayList<Vehicle> vehicleList;

    public VehicleRegistration() {
        vehicleList = new ArrayList<>();
    }
    public void registerVehicle(Vehicle vehicle) {
        vehicleList.add(vehicle);
        System.out.println("\n Vehicle registered successfully!");
    }
    public void viewVehicles() {
        if (vehicleList.isEmpty()) {
            System.out.println("\nNo vehicles registered yet.");
            return;
        }
        System.out.println("\n----- Registered Vehicles -----");
        for (Vehicle v : vehicleList) {
            System.out.println(v);
            System.out.println("--------------------------------");
        }
    }
    public Vehicle searchVehicle(String vehicleNumber) {
        for (Vehicle v : vehicleList) {
            if (v.getVehicleNumber().equalsIgnoreCase(vehicleNumber)) {
                return v;
            }
        }
        return null;
    }
    public ArrayList<Vehicle> getVehicleList() {
        return vehicleList;
    }
}
