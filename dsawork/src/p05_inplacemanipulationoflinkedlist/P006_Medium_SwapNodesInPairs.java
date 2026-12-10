package p05_inplacemanipulationoflinkedlist;

import common.LinkedList;
import common.ListNode;
import common.PrintList;

import java.util.Arrays;
import java.util.List;

public class P006_Medium_SwapNodesInPairs {


    /*
    Problem: Swap Nodes in Pairs
    med
    30 min
    Swap Nodes in Pairs rearranges a singly linked list by exchanging each adjacent pair and returns the new head, without changing any node values.
    Statement
    Given a singly linked list, swap every two adjacent nodes of the linked list. After the swap, return the head of the linked list.

    Note: Solve the problem without modifying the values in the list’s nodes. In other words, only the nodes themselves can be changed.

Solution
The essence of this solution lies in understanding that we need to swap nodes in pairs without altering the values within the nodes. To accomplish this, we use an in-place reversal approach, manipulating pointers to rearrange the nodes while preserving the overall structure of the linked list. By adjusting the pointers of each node, we can efficiently swap the nodes in place in linear time without needing extra space or altering the data. This method ensures that the linked list remains intact and correctly ordered, with each pair of nodes swapped seamlessly as we progress through the list.

The algorithm for this problem is as follows:

Initialize a dummy node that would reference the first node of the linked list, which is the head of the linked list. We’ll use prevNode to update the pointer of the dummy node.

Next, we iterate over the linked list and swap the pairs of nodes as we proceed. The two nodes to be swapped can be represented as firstNode and secondNode.

These steps are represented in the following illustration:


After the swap, update the position of the previous node and the head node for the next swap.

Reinitialize firstNode to prevNode to ensure that the nodes are swapped on the go and attached to the previously swapped list. Ultimately, we’ll get the final reversed pairs of linked lists.

Note: Ultimately, we have to return the second node because, at the end of the final iteration, the second node of the list would have technically become the first node of the list.

The reference of the first node is secured by the previous node in the first swap when we assign prevNode = firstNode.

The following illustration shows these steps in detail:

Let’s look at the code for this solution below:

Time complexity
The time complexity of the solution above is
O
(
n
)
O(n)
, where
n
n
 is the number of nodes in the linked list.

Space complexity
The space complexity of the solution above is
O
(
1
)
O(1)
.

   public static ListNode swapPairs(ListNode head) {
        // Check if the list is empty or contains only one node.
        // If so, return the head as no swaps are necessary.

        // Initialize a dummy node and set its next reference to the current head of the list.
        // This node serves as a permanent reference to the start of the list before any swaps.

        // Create a pointer 'prev' and initialize it to point to the dummy node.
        // This pointer will track the node immediately preceding the pair being swapped.

        // Loop while the 'head' and the node following it are not null.
            // Identify the first node in the pair (the current head).
            // Identify the second node in the pair (head.next).

            // Update the 'prev' node's next pointer to point to the second node.
            // This connects the previous part of the list to the newly swapped pair.

            // Update the first node's next pointer to point to the node after the second node.
            // This maintains the link to the rest of the list.

            // Update the second node's next pointer to point back to the first node.
            // This effectively completes the swap of the two adjacent nodes.

            // Move 'prev' forward to the first node, which is now at the end of the swapped pair.
            // Advance 'head' to the next pair of nodes (the original next of the second node).

        // Return the node following the dummy node as the new head of the list.
        return head;
    }



     */


    private static ListNode swapPairs(ListNode head) {

        ListNode dummyNode = new ListNode(0);
        dummyNode.next = head;
        ListNode prevNode = dummyNode;

        while( head != null && head.next != null) {

            ListNode firstNode = head;
            ListNode secondNode = head.next;

            prevNode.next = secondNode;
            firstNode.next = secondNode.next;
            secondNode.next = firstNode;

            prevNode = firstNode;

            head = firstNode.next;
        }

        return dummyNode.next;
    }

    public static void main(String[] args) {

        List<List<Integer>> inputLists = Arrays.asList(
                Arrays.asList(1, 2, 3, 4),
                Arrays.asList(10, 11, 12, 13, 14),
                Arrays.asList(15),
                Arrays.asList(16, 17)
        );

        // Run and print results
        for (int i = 0; i < inputLists.size(); i++) {
            LinkedList linkList = new LinkedList(inputLists.get(i));
            System.out.print((i + 1) + ".\tBefore swapping nodes in pairs: ");
            PrintList.display(linkList.head);
            System.out.print("\n\n\tAfter swapping nodes in pairs: ");
            PrintList.display(swapPairs(linkList.head));
            System.out.print("\n");
            System.out.println(new String(new char[100]).replace('\0', '-'));        }

    }


}
