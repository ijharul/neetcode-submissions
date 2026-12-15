class MedianFinder {

    PriorityQueue<Integer> left = new PriorityQueue<>(Collections.reverseOrder());
    PriorityQueue<Integer> right = new PriorityQueue<>();

    public MedianFinder() {
        
    }
    
    public void addNum(int num) {
        if(left.isEmpty() || num < left.peek()){
            left.add(num);
        }else{
            right.add(num);
        }

        if(left.size()-right.size() > 1){
            right.add(left.peek());
            left.poll();
        }else if(left.size()<right.size()){
            left.add(right.peek());
            right.poll();
        }
    }
    
    public double findMedian() {
        if(left.size()==right.size()){
            double mean = (left.peek() + right.peek())/2.0;
            return mean;
        }

        return left.peek();
    }
}
