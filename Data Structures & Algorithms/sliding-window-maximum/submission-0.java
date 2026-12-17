class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        // Determine the length of the int to return (somehow not a List)
        int lengthOfResult = nums.length - k + 1;
        int[] result = new int[lengthOfResult];

        // Create a Max Heap
        PriorityQueue<int[]> maxHeap =
            new PriorityQueue<>(
                (a,b) -> Integer.compare(b[0], a[0]));

        int start = 0, end = 0;

        while (end < nums.length) {

            maxHeap.offer(new int[]{nums[end], end});

            if (end - start + 1 > k) {
                start++;
                while (!maxHeap.isEmpty() && maxHeap.peek()[1] < start) {
                    maxHeap.poll();
                }
            }

            if (end - start + 1 == k) {
                result[start] = maxHeap.peek()[0];
            }

            end++;
        }
        
        return result;
    }
}
