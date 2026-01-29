public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        /**
         * A path in a binary tree is a sequence of nodes where each pair of adjacent nodes in the sequence has an edge connecting them. A node can only appear in the sequence at most once. Note that the path does not need to pass through the root.
        
        The path sum of a path is the sum of the node's values in the path.
        
        Given the root of a binary tree, return the maximum path sum of any non-empty path.
        
        
        
        Example 1:
        
        
        Input: root = [1,2,3]
        Output: 6
        Explanation: The optimal path is 2 -> 1 -> 3 with a path sum of 2 + 1 + 3 = 6.
        Example 2:
        
        
        Input: root = [-10,9,20,null,null,15,7]
        Output: 42
        Explanation: The optimal path is 15 -> 20 -> 7 with a path sum of 15 + 20 + 7 = 42.
        
         */
        
        Solution solution = new Solution();
        // Test case 1: Basic binary tree
        TreeNode root1 = new TreeNode(1);
        root1.left = new TreeNode(2);
        root1.right = new TreeNode(3);
        int maxPathSum1 = solution.maxPathSum(root1);
        System.out.println("Max Path Sum 1: " + maxPathSum1);  // Expected output: 6 (2 + 1 + 3)

        // Test case 2: Tree with negative values
         Solution solution2 = new Solution();
        TreeNode root2 = new TreeNode(-10);
        root2.left = new TreeNode(9);
        root2.right = new TreeNode(20);
        root2.right.left = new TreeNode(15);
        root2.right.right = new TreeNode(7);
        int maxPathSum2 = solution2.maxPathSum(root2);
        System.out.println("Max Path Sum 2: " + maxPathSum2);  // Expected output: 42 (15 + 20 + 7)

        // Test case 3: All nodes negative
         Solution solution3 = new Solution();
        TreeNode root3 = new TreeNode(-1);
        root3.left = new TreeNode(-2);
        root3.right = new TreeNode(-3);
        int maxPathSum3 = solution3.maxPathSum(root3);
        System.out.println("Max Path Sum 3: " + maxPathSum3);  // Expected output: -1

        // Test case 4: Single node
         Solution solution4 = new Solution();
        TreeNode root4 = new TreeNode(5);
        int maxPathSum4 = solution4.maxPathSum(root4);
        System.out.println("Max Path Sum 4: " + maxPathSum4);  // Expected output: 5
    }
}
