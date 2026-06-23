import java.util.*;

class Edge {
    String dest;
    int weight;

    Edge(String dest, int weight) {
        this.dest = dest;
        this.weight = weight;
    }
}

class Node implements Comparable<Node> {
    String city;
    int distance;

    Node(String city, int distance) {
        this.city = city;
        this.distance = distance;
    }

    @Override
    public int compareTo(Node other) {
        return this.distance - other.distance;
    }
}

public class Main {

    static Map<String, List<Edge>> graph = new HashMap<>();

    static void addRoad(String source, String dest, int distance) {
        graph.putIfAbsent(source, new ArrayList<>());
        graph.putIfAbsent(dest, new ArrayList<>());

        graph.get(source).add(new Edge(dest, distance));
        graph.get(dest).add(new Edge(source, distance));
    }

    static void shortestPath(String source, String destination) {

        Map<String, Integer> dist = new HashMap<>();
        Map<String, String> parent = new HashMap<>();

        for (String city : graph.keySet()) {
            dist.put(city, Integer.MAX_VALUE);
        }

        dist.put(source, 0);

        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(new Node(source, 0));

        while (!pq.isEmpty()) {

            Node current = pq.poll();

            for (Edge edge : graph.get(current.city)) {

                int newDist = dist.get(current.city) + edge.weight;

                if (newDist < dist.get(edge.dest)) {
                    dist.put(edge.dest, newDist);
                    parent.put(edge.dest, current.city);
                    pq.add(new Node(edge.dest, newDist));
                }
            }
        }

        if (!dist.containsKey(destination) ||
            dist.get(destination) == Integer.MAX_VALUE) {
            System.out.println("No Route Found!");
            return;
        }

        List<String> path = new ArrayList<>();

        String current = destination;

        while (current != null) {
            path.add(current);
            current = parent.get(current);
        }

        Collections.reverse(path);

        System.out.println("\nBest Route:");
        System.out.println(String.join(" -> ", path));

        System.out.println("\nDistance:");
        System.out.println(dist.get(destination) + " KM");

        System.out.println("\nEstimated Time:");
        System.out.println(dist.get(destination) * 2 + " Minutes");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number of Roads: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            System.out.println("\nRoad " + i);

            System.out.print("Source: ");
            String source = sc.next();

            System.out.print("Destination: ");
            String dest = sc.next();

            System.out.print("Distance (KM): ");
            int distance = sc.nextInt();

            addRoad(source, dest, distance);
        }

        System.out.print("\nEnter Source Location: ");
        String start = sc.next();

        System.out.print("Enter Destination Location: ");
        String end = sc.next();

        shortestPath(start, end);

        sc.close();
    }
}