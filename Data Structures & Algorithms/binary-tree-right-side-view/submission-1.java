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
    public List<Integer> rightSideView(TreeNode root) {
        List<List<Integer>> levels = new ArrayList<>();
        List<Integer> res = new ArrayList<>();

        Deque<TreeNode> q = new ArrayDeque<>();

        if(root == null)
        {
            return res;
        }

        q.add(root);
        
        while(!q.isEmpty())
        {
            int size = q.size();
            List<Integer> level = new ArrayList<>();

            for(int i = 0; i < size; i ++)
            {
                TreeNode node = q.poll();
                level.add(node.val);

                if(node.left != null) q.add(node.left);
                if(node.right != null) q.add(node.right);
            }

            levels.add(level);
        }

        for(int i = 0; i < levels.size(); i ++)
        {
            res.add(levels.get(i).getLast());
        }

        // System.out.println(levels);

        return res;
    }
}
