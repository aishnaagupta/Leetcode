//PREVIOUS GREATER ELEMENT CONCEPT
class StockSpanner {
    Stack<int[]> s; //stores:- value | index
    int i;

    public StockSpanner() {
        s = new Stack<>();
        i = 0;
    }

    public int next(int price) {
        i++; //index increases after each element is added
        while (!s.isEmpty() && s.peek()[0] <= price) {
            s.pop();
        }
        int ans = s.isEmpty() ? i : i - s.peek()[1]; //[1] bcoz stack stores two values:  [0] = stock price & [1] = day/index when that price occurred.

        s.push(new int[] { price, i });
        return ans;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */