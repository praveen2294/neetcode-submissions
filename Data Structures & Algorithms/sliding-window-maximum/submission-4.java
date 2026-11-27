class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> deq = new ArrayDeque<>();
        int arr [] = new int[nums.length-k+1];
        int p =0;
        for(int i=0;i<k;i++){
            while(!deq.isEmpty() && nums[i]>= nums[deq.peekLast()]){
                deq.pollLast();
            }
            deq.offerLast(i);
        }
        
        for(int i=k;i<nums.length;i++){
            arr[p++] = nums[deq.peekFirst()];
            while(!deq.isEmpty() && deq.peekFirst()<=i-k){
                deq.pollFirst();
            }
            while(!deq.isEmpty()&& nums[i] >= nums[deq.peekLast()]){
                deq.pollLast();
            }
            deq.offerLast(i);
        }
        arr[p++] = nums[deq.peekFirst()];
        return arr;
    }
}
