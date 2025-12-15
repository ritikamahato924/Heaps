package Question;
import java.util.*;

//Minimum time required to fill given N slots

public class fillSlots {
    public static void main(String[] args) {
        int filled[] = {1, 2, 3, 4, 5};
        int N = 5;

        int maxTime = 0;

        Arrays.sort(filled);
        //filled slots in left side 
        maxTime = Math.max(maxTime, filled[0]-1);

        //filled slots in middle
        for(int i=1; i<filled.length; i++) {
            int gap = filled[i] - filled[i-1] - 1;
            int time = (gap+1)/2;
            maxTime = Math.max(maxTime, time);

        }

        //filled slots in right side
        maxTime = Math.max(maxTime, N - filled[filled.length - 1]);  // 10 - 6 = 4

        System.out.println("Minimum time required to fill given N slots is : " + maxTime);

    }
}
