package p05_inplacemanipulationoflinkedlist;

import common.LinkedList;
import common.ListNode;
import common.PrintList;

import java.util.Arrays;
import java.util.List;

public class P004_Medium_SwappingNodesOnALinkedList {

    /*

    Solution
Swapping the
k
t
h
k
th

 node from the start and the
k
t
h
k
th

 node from the end in a singly linked list can be done using different methods. We’ll explore the three-pass, two-pass, and one-pass approaches in detail.

The three-pass approach
The three-pass approach uses two pointers to find and swap the
k
t
h
k
th

 node from the start and end of a linked list. In the first pass, we traverse the list from the head to locate the
k
t
h
k
th

 node from the beginning. To determine the
k
t
h
k
th

 node from the end, we must first find the total length of the list. We traverse the entire list to calculate its length in the second pass. In the third pass, we identify the
k
t
h
k
th

 node from the end by moving to the
(
l
e
n
g
t
h
−
k
)
t
h
(length−k)
th

 position. Once both nodes are found, we swap their values to complete the process.

Let’s use two pointers, front and end, to traverse and find the
k
t
h
k
th

 node from the start and end of the linked list. Initially, both pointers point to the head of the linked list:

First pass: To find the
k
t
h
k
th

 node from the start of the linked list, we traverse the linked list from the head to the
k
t
h
k
th

 node using the front pointer.

 To find the
k
t
h
k
th

 node at the end of the linked list, we need to traverse the linked list two times.

Second pass: We must find the length of the linked list to find the exact position of the end node. We traverse the linked list from the head to the last node using the curr pointer, counting each node along the way to determine the total length of the list.

Third pass: The
k
t
h
k
th

 node from the end will be located at the
(
l
e
n
g
t
h
−
k
)
t
h
(length−k)
th

 position from the start. To find it, we traverse the linked list again from the head using the end pointer, stopping at the
(
l
e
n
g
t
h
−
k
)
t
h
(length−k)
th

 node, which represents the
k
t
h
k
th

 node from the end.

 After finding the front and end nodes, we can swap the values of the nodes.

The two-pass approach
We can optimize the approach above by finding the front node (the
k
t
h
k
th

 node from the start) and the length of the linked list in a single pass and then finding the end node (the
k
t
h
k
th

 node from the end) in another pass. In the first pass, we iterate through the list, when we reach the
k
t
h
k
th

 node, we store its reference as the front node. We continue traversing until we reach the last node, counting the total number of nodes in the process. This eliminates the need for a separate pass to calculate the length. In the second pass, we find the
k
t
h
k
th

 node from the end by moving to the
(
l
e
n
g
t
h
−
k
)
t
h
(length−k)
th

 position from the head. Once both nodes are identified, we swap their values.

The one-pass approach
In the two-pass approach, before finding the end node (the
k
t
h
k
th

 node from the end), we first need to find the length of the linked list by traversing the complete list. The one-pass approach optimizes node swapping by eliminating the need to determine the linked list's length. It uses two pointers, curr and end, maintaining a gap of
k
k
 nodes. First, curr moves k steps ahead, and when it reaches the
k
t
h
k
th

 node, the end starts from the head while front stores curr's position. Both pointers move together until curr reaches the list's end, ensuring end points to the
k
t
h
k
th

 node from the end. Finally, we swap the values of front and end.

Let’s look at the algorithm of the approach discussed above:

Initialize the count variable with 0.

Set the front and end pointers to NULL and the curr pointer to the head node.

Traverse the linked list using the curr pointer and increment count on every step.

When count becomes equal to k, it means that we’ve reached kth node from the start. At this point, perform the following two steps:

Set the front pointer to the curr node.

Set the end pointer to the head node. After doing this, the end node is exactly
k
k
 nodes behind the curr node.

We continue traversing the linked list and moving the curr pointer along with the end pointer.

When curr reaches the end of the linked list, the end pointer will be pointing to the kth node from the end of the linked list.

We swap the values of the front and end nodes and return the head of the linked list.


Solution summary
Let’s summarize the steps we performed to solve the problem:

Initialize a count variable with
0
0
, the front and end pointers with NULL, and point the curr pointer to the head of the linked list.
Iterate the linked list using curr, and increment the count variable at each step.
When count becomes equal to
k
k
, set front equal to the curr pointer and move the end pointer to the head.
Continue moving the end and curr pointers forward until curr reaches the last node.
Swap the values of these front and end nodes.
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
 is the number of nodes in the linked list.

Space complexity
The space complexity of the solution is
O
(
1
)
O(1)
.

 public static void swap(ListNode node1, ListNode node2) {
        // Store the value of the first node in a temporary storage variable.
        // Update the value of the first node with the value of the second node.
        // Update the value of the second node with the temporary storage variable's value.
    }

    public static ListNode swapNodes(ListNode head, int k) {
        // Check if the head is null; if the list is empty, return the head as no swap is possible.

        // Initialize a counter to track the current node position starting from zero.
        // Create pointers to identify the kth node from the start and the kth node from the end.
        // Create a traversal pointer initialized to the head of the linked list.

        // Iterate through the linked list until the traversal pointer reaches the end:
            // Increment the node position counter.
            // If the pointer for the kth node from the end has been initialized:
                // Advance the kth-from-end pointer to its next node.
            // If the current counter matches the target integer k:
                // Identify the current traversal node as the kth node from the beginning.
                // Initialize the pointer for the kth node from the end at the head of the list.
            // Move the traversal pointer to the next node in the list.

        // After identifying both nodes, call the swap helper to exchange their data values.
        // Return the head of the modified linked list.
    }
}

     */


    private static void swap(ListNode node1 , ListNode node2) {

        int temp = node1.val;
        node1.val = node2.val;
        node2.val = temp;

    }

    private static ListNode swapNodes(ListNode head, int k) {

        if(head == null) {
            return null;
        }


        ListNode front = null;
        ListNode end = null;
        ListNode current = head;

        int count = 0;

        while(current != null) {

            count++;

            if(end != null) {

                end =  end.next;
            }

            if(count == k) {

                front = current;
                end = head;
            }

            current = current.next;
        }

        swap(front, end);

        return head;
    }

    public static void main(String[] args) {

        List<List<Integer>> input = Arrays.asList(
                Arrays.asList(1, 2, 3, 4, 5, 6, 7),
                Arrays.asList(6, 9, 3, 10, 7, 4, 6),
                Arrays.asList(6, 9, 3, 4),
                Arrays.asList(6, 2, 3, 6, 9),
                Arrays.asList(6, 2)
        );
        int[] k = {
                2, 3, 2, 3, 1
        };

        for(int i=0; i<input.size(); i++){
            System.out.print(i+1);
            LinkedList list = new LinkedList(input.get(i));
            System.out.print(".\tOriginal linked list is: ");
            PrintList.display(list.head);
            System.out.println("\tk: "+k[i]);
            System.out.print("\tLinked list with swapped values: ");
            PrintList.display(swapNodes(list.head,k[i]));
            System.out.println(new String(new char[100]).replace('\0', '-'));
        }

    }

}
