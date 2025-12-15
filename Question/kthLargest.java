package Question;

import java.util.*;

// K'th largest element in a stream

public class kthLargest {
    public static void main(String[] args) {
        int stream[] = {10, 20, 11, 70, 50, 40, 100, 5};
        int k = 3;

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int i=0; i<stream.length; i++) {
            pq.add(stream[i]);

            if(pq.size() > k) {
                pq.poll();
            }

            if(pq.size() < k) {
                System.out.print("_ ");
            }

            else {
                System.out.print(pq.peek()+ " ");
            }
        }
    }
    
}
