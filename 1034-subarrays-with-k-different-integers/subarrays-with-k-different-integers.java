
class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }

    public int atMost(int[] nums, int k) {
        int left = 0;
        int count = 0;
        int n = nums.length;

        int[] freq = new int[n + 1];

        for (int right = 0; right < n; right++) {

            if (freq[nums[right]] == 0) {
                k--;
            }

            freq[nums[right]]++;

            while (k < 0) {
                freq[nums[left]]--;

                if (freq[nums[left]] == 0) {
                    k++;
                }

                left++;
            }

            count += right - left + 1;
        }

        return count;
    }
}