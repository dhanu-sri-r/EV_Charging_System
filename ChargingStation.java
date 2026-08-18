public class ChargingStation {
    private String stationId;
    private String stationName;
    private int totalSlots;
    private int availableSlots;
    public ChargingStation(String stationId, String stationName, int totalSlots) {
        this.stationId = stationId;
        this.stationName = stationName;
        this.totalSlots = totalSlots;
        this.availableSlots = totalSlots;
    }
    public String getStationId() {
        return stationId;
    }
    public String getStationName() {
        return stationName;
    }
    public int getTotalSlots() {
        return totalSlots;
    }
    public int getAvailableSlots() {
        return availableSlots;
    }
    public void setAvailableSlots(int availableSlots) {
        this.availableSlots = availableSlots;
    }
    public void displaySlotInfo() {
        System.out.println(stationId + " - " + stationName +
                " | Total Slots: " + totalSlots +
                " | Available: " + availableSlots);
    }
    public boolean bookSlot() {
        if (availableSlots > 0) {
            availableSlots--;
            return true;
        }
        return false; 
    }
    public void releaseSlot() {
        if (availableSlots < totalSlots) {
            availableSlots++;
        }
    }
}
