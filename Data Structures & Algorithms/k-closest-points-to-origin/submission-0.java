class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int []> maxHeap= new PriorityQueue<>(
            (a,b)->Integer.compare(
                distance(b[0], b[1]),
                distance(a[0], a[1])
            )
        );

        for(int [] point : points){
            maxHeap.offer(point);
            if(maxHeap.size()>k){
                maxHeap.poll();
            }
        }
        int[][] result = new int[k][2];
        for (int i = 0; i < k; i++) {
            result[i] = maxHeap.poll();
        }
        return result;

    }
    private int distance (int x, int y){
        return ((x-0)*(x-0)+(y-0)*(y-0));
    }
}
