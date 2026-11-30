class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> stack = new Stack<>();
        int max = 0;
        int n = heights.length;

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && heights[stack.peek()] > heights[i]) {
                int e = stack.peek();
                stack.pop();
                int nse = i;
                int pse = stack.isEmpty() ? -1 : stack.peek();

                max = Math.max((heights[e] * (nse - pse - 1)), max);
            }
            stack.push(i);
        }
        while (!stack.isEmpty()) {
            int nse = n;
            int e = stack.peek();
            stack.pop();

            int pse = stack.isEmpty() ? -1 : stack.peek();
            max = Math.max((heights[e] * (nse - pse - 1)), max);
        }
        return max;
    }
}