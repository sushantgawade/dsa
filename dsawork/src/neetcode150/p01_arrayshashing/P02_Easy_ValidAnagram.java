package neetcode150.p01_arrayshashing;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class P02_Easy_ValidAnagram {



    /*
    Given two strings s and t, return true if the two strings are anagrams of each other, otherwise return false.

    Two strings are anagrams if they contain the same characters, with each character appearing the same number of times, regardless of order.

    Example 1:

    Input: s = "racecar", t = "carrace"

    Output: true

    Example 2:

    Input: s = "jar", t = "jam"

    Output: false

    Example 3:

    Input: s = "x", t = "x"

    Output: true

    Hint 1
    A brute force solution would be to sort the given strings and check for their equality. This would be an O(nlogn + mlogm) solution.
    Though this solution is acceptable, can you think of a better way without sorting the given strings?

    Hint 2
    By the definition of the anagram, we can rearrange the characters. Does the order of characters matter in both the strings? Then what matters?

    Hint 3
    We can just consider maintaining the frequency of each character. We can do this by having two separate hash tables for the two strings.
    Then, we can check whether the frequency of each character in string s is equal to that in string t and vice versa.



     */

    public boolean isAnagram_sorting(String s, String t) {

        /*

        Hint 1
        A brute force solution would be to sort the given strings and check for their equality. This would be an O(nlogn + mlogm) solution.
        Though this solution is acceptable, can you think of a better way without sorting the given strings?


        Time complexity: O(nlogn+mlogm) Space complexity: O(n+m) depending on the sorting algorithm.
        */
        if(s.length() != t.length()) {
            return false;
        }

        char[] sChars = s.toCharArray();
        char[] tChars = t.toCharArray();

        Arrays.sort(sChars);
        Arrays.sort(tChars);

        return  Arrays.equals(sChars, tChars);

    }

    public boolean isAnagram_hashmap(String s, String t) {

        /*

        Hint 2
        By the definition of the anagram, we can rearrange the characters. Does the order of characters matter in both the strings? Then what matters?

        If two strings are anagrams, they must use the same characters with the same frequencies.
        Instead of sorting, we can count how many times each character appears in both strings.
        By using two hash maps (or dictionaries), we track the frequency of every character in each string.
        If both frequency maps match exactly, then the strings contain the same characters with same frequencies, meaning they are anagrams.

        Algorithm
        If the two strings have different lengths, return false immediately.
        Create two hash maps to store character frequencies for each string.
        Iterate through both strings at the same time:
        Increase the character count for s[i] in the first map.
        Increase the character count for t[i] in the second map.
        After building both maps, compare them:
        If the maps are equal, return true.
        Otherwise, return false.


        Time complexity: O(n + m) Space complexity: O(1) .
        */

        if(s.length() != t.length()) {
            return  false;
        }

        Map<Character, Integer> sMap = new HashMap<>();
        Map<Character, Integer> tMap = new HashMap<>();

        for(int i=0; i < s.length(); i++) {

            sMap.put(s.charAt(i), sMap.getOrDefault(s.charAt(i), 0) + 1);
            tMap.put(t.charAt(i), tMap.getOrDefault(t.charAt(i), 0) + 1);
        }

      return sMap.equals(tMap);
    }

    public boolean isAnagram_hashtable(String s, String t) {


        /*

        Intuition
        Since the problem guarantees lowercase English letters, we can use a fixed-size array of length 26 to count character frequencies instead of a hash map.
        As we iterate through both strings simultaneously, we increment the count for each character in s and decrement the count for each character in t.
        If the strings are anagrams, every increment will be matched by a corresponding decrement, and all values in the array will end at 0.
        This approach is efficient because it avoids hashing and uses constant space.

        Algorithm
        If the lengths of the strings differ, return false immediately.
        Create a frequency array count of size 26 initialized to 0.
        Iterate through both strings:
        Increment the count at the index corresponding to s[i].
        Decrement the count at the index corresponding to t[i].
        After processing both strings, scan through the count array:
        If any value is not 0, return false because the frequencies differ.
        If all values are 0, return true since the strings are anagrams.

        Time complexity: O(n + m) Space complexity: O(1) .

         */

        if(s.length() != t.length()) {
            return false;
        }

        int[] chars = new int[26];

        for(int i = 0; i < s.length(); i++) {
            chars[s.charAt(i) - 'a']++;
            chars[t.charAt(i) - 'a']--;
        }

        for(int val:  chars) {

            if(val != 0) {
                return false;
            }
        }

        return true;
    }



    public static void main(String[] args) {

        P02_Easy_ValidAnagram p02EasyValidAnagram = new P02_Easy_ValidAnagram();

        String s = "sat";
        String t = "tas";

        System.out.println("Strings " + s + "and "+ t +" are anagrams : " + p02EasyValidAnagram.isAnagram_sorting(s, t) );
        System.out.println("Strings " + s + "and "+ t +" are anagrams : " + p02EasyValidAnagram.isAnagram_hashmap(s, t) );
        System.out.println("Strings " + s + "and "+ t +" are anagrams : " + p02EasyValidAnagram.isAnagram_hashtable(s, t) );



    }


}
