public class Payment {
    private String vehicleNumber;
    private double unitsConsumed;
    private double ratePerUnit;
    private double totalAmount;
    public Payment(String vehicleNumber, double unitsConsumed, double ratePerUnit) {
        this.vehicleNumber = vehicleNumber;
        this.unitsConsumed = unitsConsumed;
        this.ratePerUnit = ratePerUnit;
        // Core payment calculation
        this.totalAmount = unitsConsumed * ratePerUnit;
    }
    public String getVehicleNumber() {
        return vehicleNumber;
    }
    public double getUnitsConsumed() {
        return unitsConsumed;
    }
    public double getRatePerUnit() {
        return ratePerUnit;
    }
    public double getTotalAmount() {
        return totalAmount;
    }
    public void displayPaymentDetails() {
        System.out.println("\n----- Payment Receipt -----");
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Units Consumed : " + unitsConsumed + " kWh");
        System.out.println("Rate per Unit  : ₹" + ratePerUnit);
        System.out.println("Total Amount   : ₹" + totalAmount);
        System.out.println("----------------------------");
    }
}
