package p05_inplacemanipulationoflinkedlist;

import common.LinkedList;
import common.ListNode;
import common.PrintHyphens;
import common.PrintList;

import java.util.Arrays;
import java.util.List;

public class P001_Medium_ReorderList {

    /*
    Problem: Reorder List
    75
    med
    30 min
    Reorder List rearranges a singly linked list by alternating nodes from the front and back, changing only the links between nodes and leaving node values untouched.
    Statement
    Given the head of a singly linked list, reorder the list as if it were folded on itself. For example, if the list is represented as follows:

    L
0
L
0
​

 →
L
1
L
1
​

 →
L
2
L
2
​

 → … →
L
n
−
2
L
n−2
​

 →
L
n
−
1
L
n−1
​

 →
L
n
L
n
​

​

This is how you’ll reorder it:

L
0
L
0
​

 →
L
n
L
n
​

 →
L
1
L
1
​

 →
L
n
−
1
L
n−1
​

 →
L
2
L
2
​

 →
L
n
−
2
L
n−2
​

 → …

You don’t need to modify the values in the list’s nodes; only the links between nodes need to be changed.

Solution
So far, you’ve probably brainstormed some approaches and have an idea of how to solve this problem. Let’s explore some of these approaches and figure out which one to follow based on considerations such as time complexity and any implementation constraints.

Naive approach
The naive approach for this problem is to traverse the complete linked list twice. First, we need to start from the first node using the current pointer. To find the last node, we traverse the complete linked list and add the last node in front of the current node. After adding the last node, the current node will move to the next node. Each time the last node is added, the current node will move ahead in the list. For this reason we need to find the last node. To do that, we’ll need to find the last occurring nodes
n
n
 times, which will take
O
(
n
)
O(n)
 time complexity to find the last node each time. We’ll end the program when both current and last nodes become equal.

The total time complexity for this solution is
O
(
n
2
)
O(n
2
 )
, which is way too much. However, the space complexity of this naive approach is
O
(
1
)
O(1)
 as we used the constant extra space.

Optimized approach using in-place manipulation of a linked list
The essence of this approach lies in reorganizing a linked list in three main steps. It begins by using two pointers at different speeds to locate the middle of the list: one moves step by step, and the other two steps at a time. The faster one reaches the end, the slower one is right in the middle. Then, after reaching the middle, the second half of the list is reversed. This means each node of the list now points back to the one before it, effectively flipping the order of this half. The final step merges the two halves together. Starting with the heads of each half, the nodes from the reversed second half are linked and alternated with those from the first half. This is done by adjusting the next pointers: each node in the first half now points to a node from the second half, and similarly, each node from the second half is linked to the subsequent node from the first half. The algorithm performed all steps without using extra space.

We can use two pointers, first and second, to point to the heads of the two halves of the linked list. We’ll traverse both halves in lockstep to merge the two linked lists, interleaving the nodes from the second half into the first half.

The slides below illustrate how we want the algorithm to run:


Let’s go over the steps in detail:

Find the middle node:

We use two pointers to find the middle node, slow and fast.

The slow pointer moves one step at a time: slow = slow.next.
The fast pointer moves two steps at a time: fast = fast.next.next.
This way when the fast pointer reaches the end of the LinkedList, the slow pointer points at the middle node.

Reverse the second part of the list:

We traverse the list from the middle node till the end of the linked list using the slow pointer.

We save the neighbors of each node.

The prev pointer points at the previous node and tmp points at curr.next.

While moving through the linked list, we point curr.next at prev. Then shift the current node to the right for the next iteration, prev = curr and curr = tmp.

Merge lists:

We start by taking the first node of the first and second half of the linked list. Let’s call them first and second respectively. We also save their successors.

While traversing the list, we set first.next = second, and point second.next at the successor of the first node. The first iteration is completed here.

Now we move to the successors of the previously saved nodes for the next iteration.

Let’s look at the solution code:

Solution summary
To recap, the solution to this problem can be divided into the following three parts:

Find the middle node. If there are two middle nodes, then choose the second node.
Reverse the second half of the linked list.
Merge both halves of the linked lists alternatively.
Time complexity
The time complexity of this solution is linear,
O
(
n
)
O(n)
, where
n
n
 is the number of nodes in a linked list.

Space complexity
The space complexity of the solution is constant,
O
(
1
)
O(1)
.

public static ListNode reorderList(ListNode head)
    {
        // Check if the provided linked list is empty.
        // If the head is null, return it immediately as no reordering is required.

        // Initialize 'slow' and 'fast' pointers at the head to find the middle of the linked list.

        // Traverse the list using the slow and fast pointer approach:
        // While the 'fast' pointer is not null and its next node is not null:
            // Advance 'slow' forward by one node.
            // Advance 'fast' forward by two nodes.
        // Upon completion, 'slow' points to the middle of the list.

        // Prepare to reverse the second half of the list starting from the 'slow' node:
        // Initialize 'prev' as null, 'curr' as the 'slow' pointer, and 'next' as null.

        // Reverse the second half of the linked list:
        // While 'curr' is not null:
            // Store the next node in the original sequence.
            // Redirect the 'next' pointer of 'curr' to 'prev' to reverse the link.
            // Advance 'prev' to the current node.
            // Advance 'curr' to the stored next node.
        // 'prev' now acts as the head of the reversed second half.

        // Prepare pointers to interleave the first half and the reversed second half:
        // 'first' is set to the head of the list.
        // 'second' is set to the head of the reversed second half ('prev').
        // 'temp' is set to the head to help traverse the original links.

        // Reorder the list by alternating nodes between both halves:
        // While the next node of the 'second' pointer is not null:
            // Store the next node of 'first' in 'temp'.
            // Link the 'first.next' pointer to the current 'second' node.
            // Move the 'second' pointer to its original next node.
            // Link the 'next' pointer of the newly inserted node back to 'temp'.
            // Move the 'first' pointer to 'temp' to continue the interleaving process.

        // Return the reordered linked list.
        return head;
    }



     */

    private static ListNode reorderList(ListNode head) {

        if(head == null) {
            return head;
        }

        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null) {

            slow =  slow.next;
            fast =  fast.next.next;
        }

        ListNode prev = null;
        ListNode current = slow;
        ListNode next = null;

        while(current != null) {

            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        ListNode first = head;
        ListNode second = prev;
        ListNode temp = head;

        while(second.next != null) {

            temp = temp.next;

            first.next = second;
            second = second.next;
            first.next.next = temp;
            first = first.next.next;
        }

        return head;
    }

    public static void main(String[] args) {

        List<List<Integer>> inputLists = Arrays.asList(
                Arrays.asList(1, 1, 2, 2, 3, -1, 10, 12),
                Arrays.asList(10, 20, -22, 21, -12),
                Arrays.asList(1, 1, 1),
                Arrays.asList(-2, -5, -6, 0, -1, -4),
                Arrays.asList(3, 1, 5, 7, -4, -2, -1, -6)
        );

        for (int i = 0; i < inputLists.size(); i++) {
            LinkedList obj = new LinkedList(inputLists.get(i));

            System.out.print((i + 1) + ".\tOriginal list: ");
            PrintList.display(obj.head);

            reorderList(obj.head);

            System.out.print("\tAfter folding: ");
            PrintList.display(obj.head);

            System.out.println(PrintHyphens.repeat("-", 100));
        }

    }

}
