class Solution {
    public int trap(int[] height) {
        int[] prefix = PrefixMax(height);
        int[] suffix = SuffixMax(height);
        int total = 0;

        for (int i = 0; i < height.length; i++) {
            int p = prefix[i];
            int s = suffix[i];

            if (height[i] < p && height[i] < s) {
                total += Math.min(p, s) - height[i];
            }
        }
        return total;
    }

    public int[] PrefixMax(int[] arr) {
        int n = arr.length;
        int[] prefix = new int[n];
        prefix[0] = arr[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = Math.max(prefix[i - 1], arr[i]);
        }
        return prefix;
    }

    public int[] SuffixMax(int[] arr) {
        int n = arr.length;
        int[] suffix = new int[n];
        suffix[n - 1] = arr[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = Math.max(suffix[i + 1], arr[i]);
        }
        return suffix;
    }
}