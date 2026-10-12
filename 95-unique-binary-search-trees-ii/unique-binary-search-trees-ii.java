class Solution {
    public List<TreeNode> generateTrees(int n) {
        return generate(1, n);
    }

    public List<TreeNode> generate(int low, int high){
        if(low > high){
            List<TreeNode> arr = new ArrayList<>();
            arr.add(null);
            return arr;
        }
        if(low == high){
            List<TreeNode> arr = new ArrayList<>();
            arr.add(new TreeNode(low));
            return arr;
        }
        List<TreeNode> current = new ArrayList<>();
        for(int i = low; i <= high; i++){
            List<TreeNode> left = generate(low, i - 1);
            List<TreeNode> right = generate(i + 1, high);
            for(TreeNode node : left){
                for(TreeNode r : right){
                    TreeNode root = new TreeNode(i);
                    root.left = node;
                    root.right = r;
                    current.add(root);
                }
            }
        }
        return current;
    }
}