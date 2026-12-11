class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> list = new ArrayList<>();
        haha(list, 0, 0, "", n);
        return list;
    }

    public void haha(List<String> list, int left, int right, String s, int n) {
        if (s.length() == n * 2) { //because theres 2- open:( and close:) 
            list.add(s);
            return;
        }

        if (left < n) {
            haha(list, left + 1, right, s + "(", n);
        }
        if (right < left) { //need open and close to be same
            haha(list, left, right + 1, s + ")", n);
        }
    }
}