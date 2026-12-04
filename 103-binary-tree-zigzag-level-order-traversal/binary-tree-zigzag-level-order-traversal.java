/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();

        if (root == null) {
            return ans;
        }
        Deque<TreeNode> deque = new LinkedList<>();
        deque.addFirst(root);
        boolean reverse = false;

        while (!deque.isEmpty()) {
            int level = deque.size();
            List<Integer> list = new ArrayList<>(level);

            for (int i = 0; i < level; i++) {
                if (!reverse) {
                    TreeNode curr = deque.pollFirst();
                    list.add(curr.val);

                    if (curr.left != null) {
                        deque.addLast(curr.left);
                    }

                    if (curr.right != null) {
                        deque.addLast(curr.right);
                    }
                } else {
                    TreeNode curr = deque.pollLast();
                    list.add(curr.val);

                    if (curr.right != null) {
                        deque.addFirst(curr.right);
                    }

                    if (curr.left != null) {
                        deque.addFirst(curr.left);
                    }
                }
            }
            ans.add(list);
            reverse = !reverse;
        }
        return ans;
    }
}