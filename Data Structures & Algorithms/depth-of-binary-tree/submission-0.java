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
    public int maxDepth(TreeNode root) {
        int maxLev;

        maxLev = 0;
        if (root != null)
            maxLev = goDownDepth(root, 0);

        return (maxLev);
    }

    private int goDownDepth(TreeNode tn, int parlevel) {
        int newLev;
        int leftLev;
        int rightLev;

        newLev = parlevel + 1;
        leftLev = newLev;
        rightLev = newLev;

        if (tn.left != null) {
            leftLev = goDownDepth(tn.left, leftLev);
        }

        if (tn.right != null) {
            rightLev = goDownDepth(tn.right, rightLev);
        }

        if (leftLev >= rightLev) {
            return (leftLev);
        } else {
            return (rightLev);
        }

    }
}
