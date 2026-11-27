class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        if (n == 0 || k <= 0 || k > n) {
            return new int[0];
        }

        int[] res = new int[n - k + 1];
        int[] dq = new int[n];
        int head = 0, tail = 0; // deque is dq[head..tail)

        for (int r = 0; r < n; r++) {
            // front index slid out of window (at most one per step)
            if (head < tail && dq[head] <= r - k) {
                head++;
            }
            // drop smaller elements from the back
            while (head < tail && nums[dq[tail - 1]] <= nums[r]) {
                tail--;
            }
            dq[tail++] = r;

            if (r >= k - 1) {
                res[r - k + 1] = nums[dq[head]];
            }
        }
        return res;
    }
}
