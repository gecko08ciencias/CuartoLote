//234. Palindrome Linked List
class Solution {
    public boolean isPalindrome(ListNode head) {
        List<Integer> valores = new ArrayList<>();
        ListNode actual = head;

        while (actual != null) {
            valores.add(actual.val);
            actual = actual.next;
        }

        int i = 0;
        int j = valores.size() - 1;

        while (i < j) {
            int a = valores.get(i);
            int b = valores.get(j);
            if (a != b) {
                return false;
            }
            i++;
            j--;
        }

        return true;
    }
}
