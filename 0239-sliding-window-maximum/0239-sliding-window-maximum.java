class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] result = new int[n - k + 1];
        Deque<Integer> dq = new ArrayDeque<>();   // needs java.util.*

        for (int i = 0; i < n; i++) {
            // remove the index that left the window
            if (!dq.isEmpty() && dq.peekFirst() == i - k)
                dq.pollFirst();

            // remove smaller values, they can never be the maximum now
            while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[i])
                dq.pollLast();

            dq.offerLast(i);

            if (i >= k - 1)
                result[i - k + 1] = nums[dq.peekFirst()];
        }
        return result;
    }
}