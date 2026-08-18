import java.util.LinkedList;
import java.util.Queue;

public class QueueManager {
    private Queue<String> waitingQueue;
    public QueueManager() {
        waitingQueue = new LinkedList<>();
    }
    public void enqueueVehicle(String vehicleNumber) {
        waitingQueue.add(vehicleNumber);
        System.out.println(" Vehicle " + vehicleNumber +
                " added to the waiting queue (position " + waitingQueue.size() + ").");
    }
    public String dequeueVehicle() {
        return waitingQueue.poll(); 
    }
    public boolean isEmpty() {
        return waitingQueue.isEmpty();
    }
    public int size() {
        return waitingQueue.size();
    }
    public void displayQueue() {
        if (waitingQueue.isEmpty()) {
            System.out.println("\nNo vehicles are currently waiting.");
            return;
        }
        System.out.println("\n----- Waiting Queue (Front -> Rear) -----");
        int position = 1;
        for (String vehicleNumber : waitingQueue) {
            System.out.println(position + ". " + vehicleNumber);
            position++;
        }
    }
}
