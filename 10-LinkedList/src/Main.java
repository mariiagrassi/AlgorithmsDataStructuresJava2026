import java.util.Collections;
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();

        System.out.println("ListNode + Solution:");

        ListNode first1 = new ListNode(1, new ListNode(2, new ListNode(4)));
        ListNode second1 = new ListNode(1, new ListNode(3, new ListNode(4)));
        System.out.print("Example 1: ");
        printList(solution.mergeTwoLists(first1, second1));

        ListNode first2 = null;
        ListNode second2 = null;
        System.out.print("Example 2: ");
        printList(solution.mergeTwoLists(first2, second2));

        ListNode first3 = null;
        ListNode second3 = new ListNode(0);
        System.out.print("Example 3: ");
        printList(solution.mergeTwoLists(first3, second3));

        System.out.println();
        System.out.println("LinkedList + Collections:");

        LinkedList<Integer> a1 = new LinkedList<>();
        LinkedList<Integer> b1 = new LinkedList<>();
        Collections.addAll(a1, 1, 2, 4);
        Collections.addAll(b1, 1, 3, 4);
        System.out.println("Example 1: " + a1 + " + " + b1 + " = " + mergeLinkedLists(a1, b1));

        LinkedList<Integer> a2 = new LinkedList<>();
        LinkedList<Integer> b2 = new LinkedList<>();
        System.out.println("Example 2: " + a2 + " + " + b2 + " = " + mergeLinkedLists(a2, b2));

        LinkedList<Integer> a3 = new LinkedList<>();
        LinkedList<Integer> b3 = new LinkedList<>();
        b3.add(0);
        System.out.println("Example 3: " + a3 + " + " + b3 + " = " + mergeLinkedLists(a3, b3));
    }

    private static LinkedList<Integer> mergeLinkedLists(LinkedList<Integer> list1, LinkedList<Integer> list2) {
        LinkedList<Integer> result = new LinkedList<>();
        result.addAll(list1);
        result.addAll(list2);
        Collections.sort(result);
        return result;
    }

    private static void printList(ListNode node) {
        String result = "[";
        while (node != null) {
            result += node.val;
            if (node.next != null) {
                result += ", ";
            }
            node = node.next;
        }
        System.out.println(result + "]");
    }
}