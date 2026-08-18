import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class Graph {
    private class Edge {
        String destination;
        int weight;
        Edge(String destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }
    }
    private Map<String, List<Edge>> adjList;
    public Graph() {
        adjList = new HashMap<>();
    }
    public void addStation(String stationName) {
        adjList.putIfAbsent(stationName, new ArrayList<>());
    }
    public void addEdge(String station1, String station2, int distance) {
        addStation(station1);
        addStation(station2);
        adjList.get(station1).add(new Edge(station2, distance));
        adjList.get(station2).add(new Edge(station1, distance));
    }
    public void findNearestStation(String source) {
        if (!adjList.containsKey(source)) {
            System.out.println("Station \"" + source + "\" does not exist in the graph.");
            return;
        }
        Map<String, Integer> distance = new HashMap<>();
        Map<String, String> previous = new HashMap<>();
        for (String station : adjList.keySet()) {
            distance.put(station, Integer.MAX_VALUE);
        }
        distance.put(source, 0);
        PriorityQueue<String> pq = new PriorityQueue<>((a, b) -> distance.get(a) - distance.get(b));
        pq.add(source);
        while (!pq.isEmpty()) {
            String current = pq.poll();
            for (Edge edge : adjList.get(current)) {
                int newDist = distance.get(current) + edge.weight;
                if (newDist < distance.get(edge.destination)) {
                    distance.put(edge.destination, newDist);
                    previous.put(edge.destination, current);
                    pq.add(edge.destination);
                }
            }
        }
        String nearestStation = null;
        int minDistance = Integer.MAX_VALUE;
        for (String station : distance.keySet()) {
            if (!station.equals(source) && distance.get(station) < minDistance) {
                minDistance = distance.get(station);
                nearestStation = station;
            }
        }
        System.out.println("\n----- Shortest Distances from " + source + " -----");
        for (String station : distance.keySet()) {
            int d = distance.get(station);
            System.out.println(source + " -> " + station + " : " +
                    (d == Integer.MAX_VALUE ? "Unreachable" : d + " km"));
        }
        if (nearestStation == null) {
            System.out.println("\nNo reachable station found from " + source + ".");
            return;
        }
        List<String> path = new ArrayList<>();
        String step = nearestStation;
        while (step != null) {
            path.add(0, step);
            step = previous.get(step);
        }
        System.out.println("\n✅ Nearest Charging Station : " + nearestStation);
        System.out.println("Shortest Distance          : " + minDistance + " km");
        System.out.println("Shortest Path               : " + String.join(" -> ", path));
    }
}
