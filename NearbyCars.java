import java.util.PriorityQueue;

public class NearbyCars {
    static class Point implements Comparable<Point>{
        int x;
        int y;
        int distSq;
        int idx;

        public Point(int x, int y, int distSq, int idx) {
            this.x = x;
            this.y = y;
            this.distSq = distSq;
            this.idx = idx;
        }

        @Override
        public int compareTo(Point p2) {
            return this.distSq - p2.distSq;
        }
    }
    public static void main(String[] args) {
        int cars[][] = {{3,3}, {5,-1}, {-2,4}};
        int k=2;

        PriorityQueue<Point> pq = new PriorityQueue<>();
        for(int i=0; i<cars.length; i++) {
            int distSq = cars[i][0]*cars[i][0] + cars[i][1]*cars[i][1]; //x^2 + y^2 
            pq.add(new Point(cars[i][0], cars[i][1], distSq, i));
        }

        //nearest k cars
        for(int i=0; i<k; i++) {
            System.out.println("C"+ pq.remove().idx);
        }
    }
    
}
