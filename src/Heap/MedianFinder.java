package Heap;

import java.util.PriorityQueue;

public class MedianFinder {
    PriorityQueue<Integer> biggerQueue;
    PriorityQueue<Integer> smallerQueue;

    public MedianFinder(){
        biggerQueue = new PriorityQueue<>((a, b) -> (a - b));
        smallerQueue = new PriorityQueue<>((a, b) -> (b - a));
    }

    public void addNum(int num) {
        if (smallerQueue.isEmpty() || smallerQueue.peek() > num){
            smallerQueue.add(num);
            if (smallerQueue.size() - 1 > biggerQueue.size()){
                biggerQueue.offer(smallerQueue.poll());
            }
        }else {
            biggerQueue.offer(num);
            if (biggerQueue.size() > smallerQueue.size()){
                smallerQueue.offer(biggerQueue.poll());
            }
        }
    }

    public double findMedian() {
        if (smallerQueue.size() > biggerQueue.size()){
            return smallerQueue.peek();
        }
        return (smallerQueue.peek()+biggerQueue.peek()) / 2.0;
    }
}
