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
class Result{
    int count;
    int kNum;

    public Result(int c, int k )
    {
        count = c;
        kNum = k;
    }
}

class Solution {
    public int kthSmallest(TreeNode root, int k) {
        return dfs(root,k).kNum;
    }

    public Result dfs(TreeNode root,int k)
    {
        if(root == null)
        {
            return new Result(0,0);
        }

        Result left = dfs(root.left,k);

        if(left.count >= k)
        {
            return left;
        }

        if(left.count == k - 1)
        {
            return new Result(k,root.val);
        }

        int rightK = k - left.count - 1;
        Result right = dfs(root.right, rightK);

        return new Result(right.count + 1 + left.count,right.kNum);
    }
}
