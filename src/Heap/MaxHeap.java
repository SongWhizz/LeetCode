package Heap;

import java.util.PriorityQueue;

public class MaxHeap {
    private static class Pair{
        int value;
        int index;

        public Pair(int value, int index){
            this.value = value;
            this.index = index;
        }
    }
    public static void main(String[] args) {

        // 默认是小根堆
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.offer(5);
        minHeap.offer(2);
        minHeap.offer(8);
        System.out.println(minHeap.peek());

        // 构建大根堆，需要自定义比较器
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b -a);
        maxHeap.offer(5);
        maxHeap.offer(2);
        maxHeap.offer(9);
        System.out.println(maxHeap.peek());

        PriorityQueue<Pair> pq =new PriorityQueue<>((a, b) -> b.value - a.value);
        pq.offer(new Pair(10, 1));
        pq.offer(new Pair(5, 2));
        System.out.println(pq.peek().value);
    }
}
