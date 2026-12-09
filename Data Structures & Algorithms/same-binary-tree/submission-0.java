class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        // 1. Both nodes are null -> identical at this spot
        if (p == null && q == null) {
            return true;
        }

        // 2. Only one is null -> different structure
        if (p == null || q == null) {
            return false;
        }

        // 3. Different values -> not the same tree
        if (p.val != q.val) {
            return false;
        }

        // 4. Both left and right subtrees must match
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}