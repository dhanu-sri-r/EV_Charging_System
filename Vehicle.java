public class Vehicle {
    private String vehicleNumber;
    private String ownerName;
    private String vehicleType;
    public Vehicle(String vehicleNumber, String ownerName, String vehicleType) {
        this.vehicleNumber = vehicleNumber;
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
    }
    public String getVehicleNumber() {
        return vehicleNumber;
    }
    public String getOwnerName() {
        return ownerName;
    }
    public String getVehicleType() {
        return vehicleType;
    }
    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }
    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }
    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }
    @Override
    public String toString() {
        return "Vehicle Number : " + vehicleNumber +
                "\nOwner Name     : " + ownerName +
                "\nVehicle Type   : " + vehicleType;
    }
}
