package queue;
import java.util.*;
import java.util.Queue;

public class DeliveryingPorts {

    public static int boxDelivering(int[][] boxes, int maxBoxes, int maxWeight) {
        Queue<int[]> q = new LinkedList<>();

        // Add all boxes to the queue
        for (int[] b : boxes) {
            q.offer(b);
        }

        int trips = 0;

        while (!q.isEmpty()) {
            int count = 0;
            int weight = 0;
            int portChanges = 0;
            int prevPort = -1;

            // Load boxes for one trip
            while (!q.isEmpty() && count < maxBoxes && weight + q.peek()[1] <= maxWeight) {
                int[] box = q.poll();

                weight += box[1];
                count++;

                // Count port changes
                if (box[0] != prevPort) {
                    portChanges++;
                    prevPort = box[0];
                }
            }

            // Add trips:
            // port visits + return to storage
            trips += portChanges + 1;
        }

        return trips;
    }

    public static void main(String[] args) {
        int[][] boxes = {{1, 1}, {2, 1}, {1, 1}};
        int maxBoxes = 3;
        int maxWeight = 3;

        System.out.println(boxDelivering(boxes, maxBoxes, maxWeight)); // Output: 4
    }
}