import java.util.ArrayList;

public class ChargingHistory {
    public static class HistoryRecord {
        private String vehicleNumber;
        private String stationName;
        private String date;
        private String time;
        private double unitsConsumed;
        private double amountPaid;
        public HistoryRecord(String vehicleNumber, String stationName, String date,
                              String time, double unitsConsumed, double amountPaid) {
            this.vehicleNumber = vehicleNumber;
            this.stationName = stationName;
            this.date = date;
            this.time = time;
            this.unitsConsumed = unitsConsumed;
            this.amountPaid = amountPaid;
        }
        @Override
        public String toString() {
            return "Vehicle Number : " + vehicleNumber +
                    "\nStation        : " + stationName +
                    "\nDate           : " + date +
                    "\nTime           : " + time +
                    "\nUnits Consumed : " + unitsConsumed +
                    "\nAmount Paid    : ₹" + amountPaid;
        }
    }
    private ArrayList<HistoryRecord> historyList;
    public ChargingHistory() {
        historyList = new ArrayList<>();
    }
    public void addHistory(HistoryRecord record) {
        historyList.add(record);
        System.out.println("\n Charging history recorded successfully.");
    }
    public void displayHistory() {
        if (historyList.isEmpty()) {
            System.out.println("\n No charging history available yet.");
            return;
        }
        System.out.println("\n----- Charging History -----");
        for (HistoryRecord record : historyList) {
            System.out.println(record);
            System.out.println("--------------------------------");
        }
    }
}
