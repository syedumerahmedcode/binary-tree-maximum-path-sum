public class Solution {

    /**
     * initilized to most -ve value possible
     */
    int maxSum = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        maxGain(root);
        return maxSum;
    }
    
    private int maxGain(TreeNode node) {
        /**
         * Terminating condition
         * 
         */
        if (node == null) {
            return 0;
        }
        /**
         * determine maxGain on left and right side of the tree
         * If the gain is in -ve, we take 0 instead
         */
        int leftGain = Math.max(maxGain(node.left), 0);
        int rightGain = Math.max(maxGain(node.right), 0);

        /**
         * sum of the current path
         */
        int currentPathValue = node.val + leftGain + rightGain;

        /**
         * update the current maxSum value
         */
        maxSum = Math.max(maxSum, currentPathValue);

        return node.val + Math.max(leftGain, rightGain);


    }

}
