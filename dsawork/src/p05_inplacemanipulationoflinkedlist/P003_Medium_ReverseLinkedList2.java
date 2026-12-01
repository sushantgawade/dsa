package p05_inplacemanipulationoflinkedlist;

import common.LinkedList;
import common.ListNode;
import common.PrintHyphens;
import common.PrintList;

import java.util.Arrays;
import java.util.List;

public class P003_Medium_ReverseLinkedList2 {

    /*

    Problem: Reverse Linked List II
med
30 min
Reverse Linked List II gives you a singly linked list and two positions, left and right. Reverse the nodes between those positions and return the modified list.
Statement
Given a singly linked list with
n
n
 nodes and two positions, left and right, the objective is to reverse the nodes of the list from left to right. Return the modified list.

 Solution
So far, you’ve probably brainstormed some approaches and have an idea of how to solve this problem. Let’s explore some of these approaches and figure out which to follow based on considerations such as time complexity and implementation constraints.

Naive approach
The naive approach uses two pointers left and right to keep track of the sublist and reverse it. The pointers left and right are intialized to the head of the linked list.

We begin by moving the left pointer to the
m
t
h
m
th

 node, that represents the start of the sublist and the right pointer to the
n
t
h
n
th

 node, that represents the end of the sublist. Next, while the left pointer is behind the right pointer, we take the following steps:

We swap the values of the nodes pointed to by the left and the right pointer.

We move the left pointer one step forward to the
(
m
+
1
)
t
h
(m+1)
th

 node.

Since we are given a singly linked list, and there is no prev, we can’t update the right pointer in the same way as we did for the left pointer, i.e., moving it backward to the
(
n
−
1
)
t
h
(n−1)
th

 node. Instead, on each iteration, we reset the right pointer to the head of the list and then move it forward to the
(
n
−
1
)
t
h
(n−1)
th

 node.

We repeat steps 1–3 until both pointers meet at some point, or the right crosses left.

The time complexity of this solution is
O
(
n
2
)
O(n
2
 )
, since we’re swapping the nodes, and traversing the list per iteration. The space complexity of this solution
O
(
1
)
O(1)
, since we use a constant number of extra variables.

Optimized approach using in-place manipulation of a linked list
The essence of this algorithm lies in refining the process of reversing specific sublists within a linked list by directly adjusting the pointer of the nodes, ensuring efficient in-place manipulation without using additional memory. It begins with the initialization of a dummy node, placed before the head of the list, to simplify edge cases, such as sublist reversals starting from the first node of the list. The algorithm starts by linking the dummy node to the head of the list and iterating the list until reaching the node immediately preceding the sublist to be reversed, marking it as the previous node. Then, for each node in the sublist, it moves that node to the front of the sublist and connects it to the previous node, effectively reversing its order and seamlessly integrating the reversed sublist back into the main list. The algorithm returns the dummy next as the head of the newly reversed linked list.

Now, let’s look at this algorithm in detail:

This optimized approach directly modifies the pointers of the nodes within the linked list. It achieves this by carefully tracking the sublist’s current, next, and previous nodes within the sublist to be reversed.

The algorithm steps are given below:

We initialize a dummy node, which will be helpful in scenarios where the reversal of the sublist starts from the head of the list.

We set the next node of dummy to point to the head of the list.

We initialize a pointer, prev, to the dummy node. This pointer will help us reconnect the sublist to the entire list after it has been reversed.

We use a loop to traverse the list with the prev pointer and until it reaches the node immediately before the sublist to be reversed.

We initialize a curr pointer, which points to the node next to prev.

Another loop is used to reverse the sublist. This loop iterates right - left times, which is the number of nodes in the sublist minus one:

We set next_node to curr.next, representing the node to be moved to the front of the reversed sublist.
We update curr.next to next_node.next, effectively removing next_node from its current position in the sublist.
We set next_node.next to prev.next, inserting next_node at the beginning of the reversed sublist.
We update prev.next to next_node, adjusting the pointer to next_node for the next iteration.
Finally, we return dummy.next, which is the head of the modified linked list.

The slides below illustrate how the algorithm runs:

Let’s look at the code for this solution below:

Solution summary
To recap, the solution to this problem can be divided into the following five main steps:

We initialize a dummy node and link it to the head of the linked list.

We locate the node preceding the sublist to be reversed by traversing the list.

We set a pointer to the starting node of the sublist to be reversed.

Within a loop, we iteratively reverse the sublist by adjusting pointers, moving one node at a time.

We return the head of the reversed sublist, ensuring the original list remains intact.

Time complexity
The time complexity of this solution is
O
(
n
)
O(n)
, where
n
n
 is the number of nodes in the linked list. This is because each node will be processed at most one time.

Space complexity
The space complexity of this solution is
O
(
1
)
O(1)
, since we are using a constant number of additional variables to maintain the connections between the nodes during the reversal process.

 public static ListNode reverseBetween(ListNode head, int left, int right) {

        // Check if the linked list is empty or if the range to reverse consists of only a single node.
        // If either condition is true, return the original head immediately as no modification is necessary.

        // Initialize a dummy node to act as a placeholder before the start of the list.
        // Set the dummy node's next pointer to the current head of the list.
        // This dummy node facilitates reversals that start at the first position of the list.

        // Initialize a pointer to track the node immediately preceding the segment to be reversed.

        // Iterate through the list to move the preceding pointer forward (left - 1) times.
        // After this, the pointer will be positioned just before the 'left' index.

        // Identify the node at the 'left' position, which will become the tail of the reversed segment.

        // Reverse the segment by iterating a total of (right - left) times:
            // Identify the node that follows the current segment tail as the one to be moved to the segment front.

            // Connect the current segment tail to the node immediately after the node being moved.
            // This effectively removes the target node from its original position.

            // Re-insert the target node at the front of the sublist segment by pointing its next to the node currently after the preceding pointer.

            // Update the preceding pointer's next reference to point to the newly moved node.

        // Return the updated head of the list, which is the node immediately following the dummy node.
    }


     */

    private static ListNode reverseBetween(ListNode head, int left, int right) {

        if(head == null || left == right) {
            return head;
        }

        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;

        for(int i = 0; i < left -1; i++ ) {

            prev =  prev.next;
        }

        ListNode curr = prev.next;

        for(int i = 0; i < right - left; i++) {

            ListNode nextNode = curr.next;
            curr.next = nextNode.next;
            nextNode.next = prev.next;
            prev.next = nextNode;
        }

        return dummy.next;

    }

    public static void main(String[] args) {
        List<List<Integer>> input = Arrays.asList(
                Arrays.asList(1, 2, 3, 4, 5, 6, 7),
                Arrays.asList(6, 9, 3, 10, 7, 4, 6),
                Arrays.asList(6, 9, 3, 4),
                Arrays.asList(6, 2, 3, 6, 9),
                Arrays.asList(6, 2)
        );

        int[] left = {1, 3, 2, 1, 1};
        int[] right = {5, 6, 4, 3, 2};
        for(int i=0; i<input.size(); i++){
            System.out.print(i+1);
            LinkedList list = new LinkedList(input.get(i));
            System.out.print(".\tOriginal linked list:  ");
            PrintList.display(list.head);
            System.out.print("\tLeft: " + left[i] + ", Right: " + right[i] + "\n\n");
            System.out.print("\tReversed linked list:  " );
            PrintList.display(reverseBetween(list.head,left[i],right[i]));
            System.out.println(PrintHyphens.repeat("-", 100));
        }
    }

}
