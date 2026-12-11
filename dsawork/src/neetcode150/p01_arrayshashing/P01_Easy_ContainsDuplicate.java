package neetcode150.p01_arrayshashing;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class P01_Easy_ContainsDuplicate {

    /*

    Given an integer array nums, return true if any value appears more than once in the array, otherwise return false.


    Example 1:

    Input: nums = [1, 2, 3, 3]

    Output: true

    Example 2:

    Input: nums = [1, 2, 3, 4]

    Output: false

    Hint 1
    A brute force solution would be to check every element against every other element in the array. This would be an O(n^2) solution. Can you think of a better way?

    Hint 2
    Is there a way to check if an element is a duplicate without comparing it to every other element? Maybe there's a data structure that is useful here.

    Hint 3
    We can use a hash data structure like a hash set or hash map to store elements we've already seen. This will allow us to check if an element is a duplicate in constant time.


    */

    public boolean hasDuplicate_bruteForce(int[] nums) {

        /*
        Time & Space Complexity
        Time complexity:  O(n2) Space complexity: O(1)
        */

        for(int i = 0; i < nums.length; i++) {
            for(int j = i + 1; j < nums.length; j++) {

                if( nums[i] == nums[j]) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean hasDuplicate_sorted(int[] nums) {

        /*
        Time & Space Complexity
        Time complexity:  O(nlogn) Space complexity: O(1) or O(n)
        */

        Arrays.sort(nums);

        for(int i = 1; i < nums.length; i++) {

            if( nums[i] == nums[i-1]) {
                return true;
            }
        }
        return false;
    }

    public boolean hasDuplicate_hashset(int[] nums) {

        /*

        We can use a hash set to efficiently keep track of the values we have already encountered.
        As we iterate through the array, we check whether the current value is already present in the set.
        If it is, that means we've seen this value before, so a duplicate exists.
        Using a hash set allows constant-time lookups, making this approach much more efficient than comparing every pair.

        Algorithm
        Initialize an empty hash set to store seen values.
        Iterate through each number in the array.
        For each number:
        If it is already in the set, return true because a duplicate has been found.
        Otherwise, add it to the set.
        If the loop finishes without finding any duplicates, return false.

        Time & Space Complexity
        Time complexity:  O(n) Space complexity: O(n)
        */


        Set<Integer> set = new HashSet<>();

        for(int num : nums) {

            if(set.contains(num)) {
                return true;
            }

            set.add(num);
        }
        return false;
    }

    public static void main(String[] args) {

        P01_Easy_ContainsDuplicate p01EasyContainsDuplicate = new P01_Easy_ContainsDuplicate();


        int[] arr = new int[] {1,2,3,4,5};
        int[] arr1 = new int[] {1,2,2,4,5};

        System.out.println("Array " + Arrays.toString(arr) + " has duplicate : " + p01EasyContainsDuplicate.hasDuplicate_bruteForce(arr) );
        System.out.println("Array " + Arrays.toString(arr1) + " has duplicate : " + p01EasyContainsDuplicate.hasDuplicate_bruteForce(arr1) );
        System.out.println("Array " + Arrays.toString(arr) + " has duplicate : " + p01EasyContainsDuplicate.hasDuplicate_sorted(arr) );
        System.out.println("Array " + Arrays.toString(arr1) + " has duplicate : " + p01EasyContainsDuplicate.hasDuplicate_sorted(arr1) );
        System.out.println("Array " + Arrays.toString(arr) + " has duplicate : " + p01EasyContainsDuplicate.hasDuplicate_hashset(arr) );
        System.out.println("Array " + Arrays.toString(arr1) + " has duplicate : " + p01EasyContainsDuplicate.hasDuplicate_hashset(arr1) );

    }

}
