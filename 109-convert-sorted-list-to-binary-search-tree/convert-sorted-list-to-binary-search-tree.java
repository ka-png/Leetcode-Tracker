class Solution {
    private ListNode cur;

    public TreeNode sortedListToBST(ListNode head) {
        int n = 0;
        for (ListNode t = head; t != null; t = t.next) n++;
        cur = head;
        return build(0, n - 1);
    }

    private TreeNode build(int left, int right) {
        if (left > right) return null;

        int mid = left + (right - left) / 2;

        TreeNode node = new TreeNode(0);

        node.left = build(left, mid - 1);   // 1. LEFT
        node.val = cur.val;                  // 2. ROOT
        cur = cur.next;
        node.right = build(mid + 1, right);  // 3. RIGHT

        return node;
    }
}   