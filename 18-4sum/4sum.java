class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        if (nums.length < 4) {
            return new ArrayList<>();
        }

        Arrays.sort(nums);

        int len = nums.length;
        List<List<Integer>> list = new ArrayList<>();

        for (int i = 0; i < len - 3; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            for (int j = i + 1; j < len - 2; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }
                int m = j + 1;
                int n = len - 1;

                while (m < n) {
                    long sum = (long) nums[i] + nums[j] + nums[m] + nums[n];
                    if (sum == target) {
                        list.add(Arrays.asList(nums[i], nums[j], nums[m], nums[n]));
                        m++;
                        n--;

                        while (m < n && nums[m] == nums[m - 1]) {
                            m++;
                        }
                        while (m < n && nums[n] == nums[n + 1]) {
                            n--;
                        }
                    }

                    else if (sum < target) {
                        m++;
                    } else {
                        n--;
                    }
                }
            }
        }
        return list;
    }
}