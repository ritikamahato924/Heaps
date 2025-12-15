package Question;
import java.util.*;

public class minOperation {
    public static void main(String[] args) {
        int arr[] = {1, 5, 8, 19};

        PriorityQueue<Double> pq = new PriorityQueue<>(Collections.reverseOrder());
        double sum = 0;
        int count = 0;

        for(int i=0; i<arr.length; i++) {
            pq.add((double) arr[i]);
            sum += pq.peek();
        }

        double halve = sum / 2;

        while(sum > halve) {
            double largest = pq.poll();
            double halve2 = largest / 2;

            sum = sum - largest + halve2; // update sum
            pq.add(halve2);

            count++;
        }

        System.out.println(count);
    }
}
