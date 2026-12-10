package p05_inplacemanipulationoflinkedlist;

import common.LinkedList;
import common.ListNode;
import common.PrintList;

import java.util.Arrays;
import java.util.List;

public class P005_Medium_ReverseNodesInEvenLengthGroups {


    /*

    Problem: Reverse Nodes In Even Length Groups
med
30 min
Reverse Nodes in Even Length Groups splits a linked list into groups of increasing size, reverses every group with an even actual length, and returns the modified list.
Statement
Given the head of a linked list, the nodes in it are assigned to each group in a sequential manner. The length of these groups follows the sequence of natural numbers. Natural numbers are positive whole numbers denoted by
(
1
,
2
,
3
,
4...
)
(1,2,3,4...)
.

In other words:

The
1
s
t
1
st

 node is assigned to the first group.

The
2
n
d
2
nd

 and
3
r
d
3
rd

 nodes are assigned to the second group.

The
4
t
h
4
th

,
5
t
h
5
th

, and
6
t
h
6
th

 nodes are assigned to the third group, and so on.

Your task is to reverse the nodes in each group with an even number of nodes and return the head of the modified linked list.

Solution
This solution reverses every even number group of nodes without using extra storage by directly altering the links between nodes. It starts by distinguishing these groups based on their size, skipping groups with an odd number of nodes, and focusing on reversing the even-numbered ones. The reversal process uses previous, current, and next pointers to reverse nodes within these even groups. Adjustments are made to the connections at the end of each reversed group to integrate the reversed segments into the original list, ensuring a correct link with the rest. After this, we return the head of the modified linked list. This in-place reversal ensures that the sequence of nodes in odd-numbered groups remains unchanged.

The detailed workflow of the algorithm to achieve the solution is as follows:

We first initialize two variables, prev and groupLen, to point to the current group’s previous node and the current group’s length, respectively. We will set groupLen to 2 at the beginning, as the first node of the linked list cannot be reversed since its group’s length is odd, i.e., 1.

Iterate the nodes of the linked list, and in each iteration, we set a variable node to track the current node and numNodes to account for the number of nodes in the current group.

Next, we check the current group and count the nodes in it using numNodes. If the current group’s length is odd, it means that the group needs to be skipped, so the prev pointer is moved to the current node to start the next group’s processing.

For groups with an even number of nodes, we will follow this procedure to reverse the nodes:

We maintain three pointers, i.e., prev, curr, and reverse to point to the node immediately before the current group, to the first node of the current group, and to the next node of the current group, respectively.

We loop over the length of the group to reverse the nodes. For each node in the group, we save the reference to the next node, currNext, since we will change curr’s next pointer.

Next, make curr.next point to the previous node reverse. This step effectively reverses the pointer direction.

Move reverse to the current node curr because it will be the next node in the reversed group.

Then, move curr to the next node in the original order currNext to continue the reversal process.

Once the whole group is reversed, we update the prev.next to the last node and prev to the first node of the current group.

We keep on doing this until all the nodes of the linked list have been processed. Let’s look at the illustration below to better understand the solution:


We can see the code of this solution below:

Time complexity
The time complexity will be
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
The space complexity will be
O
(
1
)
O(1)
, since we use a constant number of additional variables to maintain the proper connections between the nodes during reversal.

 public static ListNode reverseEvenLengthGroups(ListNode head)
    {
        // Initialize the 'prev' node as the head since the first group (length 1) is odd and won't be reversed.
        // Prepare pointers for group traversal, reversal head tracking, and sequence counters.
        // Set the initial expected group length to 2.

        // While the 'prev' node has a next node available:
            // Set a temporary traversal node to 'prev' and reset the current group node count.

            // Count the actual number of nodes in the current group (up to the current group sequence length):
                // If the next node is null, terminate the count for this group.
                // Increment the group node counter.
                // Move the traversal node forward.

            // Determine if the actual count of nodes in the group is even or odd.
            // If the count is odd:
                // Advance 'prev' to the last node of the current group without reversing.
            // If the count is even:
                // Store the node immediately following this group to facilitate the reversal tail linkage.
                // Record the current first node of the group (which will become the new tail).
                // Iteratively reverse the pointers of all nodes in this group:
                    // Keep track of the original next node to continue traversal.
                    // Point the current node to the new head of the reversed portion.
                    // Move the reversed head reference to the current node.
                    // Advance to the next node in the original sequence.
                // Connect the 'prev' node's next pointer to the new head of the reversed segment.
                // Update 'prev' to the tail of the newly reversed group (the original first node).

            // Increment the expected group sequence length for the next iteration.

        // Return the modified head of the linked list.
    }

     */


    private static ListNode reverseEvenLengthGroups(ListNode head) {


        ListNode prev = head;
        ListNode node , reverse, curr, currNext, prevNext = null;
        int groupLen = 2;
        int numNodes = 0;

        while(prev.next != null) {

            node = prev;
            numNodes = 0;

            for(int i =0; i < groupLen; i++) {

                if(node.next == null) {
                    break;
                }

                numNodes += 1;

                node = node.next;
            }

            if(numNodes % 2 != 0) {
                prev = node;
            }
            else {

                reverse = node.next;
                curr = prev.next;

                for(int j =0; j < numNodes; j++) {

                    currNext = curr.next;
                    curr.next = reverse;
                    reverse = curr;
                    curr = currNext;
                }

                prevNext = prev.next;
                prev.next = node;

                prev = prevNext;
            }

            groupLen += 1;

        }

        return head;

    }

    public static void main(String[] args) {

        List<List<Integer>> inputLists = Arrays.asList(
                Arrays.asList(1, 2, 3, 4),
                Arrays.asList(10, 11, 12, 13, 14),
                Arrays.asList(15),
                Arrays.asList(16, 17)
        );

        for (int i = 0; i < inputLists.size(); i++) {
            LinkedList inputLinkedList = new LinkedList(inputLists.get(i));

            System.out.print((i + 1) + ".\tIf we reverse the even length groups of the linked list: ");
            PrintList.display(inputLinkedList.head);

            System.out.print("\n\n\twe will get: ");
            PrintList.display(reverseEvenLengthGroups(inputLinkedList.head));
            System.out.println();
            System.out.println(new String(new char[100]).replace('\0', '-'));
        }

    }

}
