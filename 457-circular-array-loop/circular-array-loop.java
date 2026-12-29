class Solution {
    public boolean circularArrayLoop(int[] nums) {
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            // Skip already-checked dead paths
            if (nums[i] == 0) continue;

            boolean isForward = nums[i] > 0;
            int slow = i;
            int fast = i;

            while (true) {
                slow = getNextIndex(nums, isForward, slow);
                fast = getNextIndex(nums, isForward, fast);
                if (fast != -1) {
                    fast = getNextIndex(nums, isForward, fast);
                }

                // Dead end: direction changed, self-loop, or hit a 0
                if (slow == -1 || fast == -1) {
                    break;
                }

                // Valid cycle found
                if (slow == fast) {
                    return true;
                }
            }

            // Mark all nodes in this failed path as 0 so we don't revisit them
            int curr = i;
            while (nums[curr] != 0 && (nums[curr] > 0) == isForward) {
                int next = ((curr + nums[curr]) % n + n) % n;
                nums[curr] = 0;
                curr = next;
            }
        }

        return false;
    }

    private int getNextIndex(int[] nums, boolean isForward, int curr) {
        if (nums[curr] == 0) return -1;

        boolean direction = nums[curr] > 0;
        if (direction != isForward) return -1; // Direction changed

        int n = nums.length;
        int next = ((curr + nums[curr]) % n + n) % n;

        if (next == curr) return -1; // Single-element loop (k == 1)

        return next;
    }
}