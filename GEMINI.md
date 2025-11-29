# 🚀 LeetCode Interview Preparation Tracker

**Goal:** Master the 8 high-frequency categories for coding interviews.  
**Total Problems:** ~170  
**Language:** Java  

---

## 📚 Table of Contents
1. [Sort](#1-sort)
2. [Linked List](#2-linked-list)
3. [Stack / Queue / Hash](#3-stack--queue--hash)
4. [Heap / Priority Queue](#4-heap--priority-queue)
5. [Binary Search](#5-binary-search)
6. [Two Pointers](#6-two-pointers)
7. [BFS (Breadth-First Search)](#7-bfs-breadth-first-search)
8. [DFS (Depth-First Search)](#8-dfs-depth-first-search)
9. [Prefix Sum](#9-prefix-sum)

---

## 🚀 Project Status
The project is organized by algorithm categories. Each category has its own directory under `src/main/java/com/leetcode/category` and `src/test/java/com/leetcode/category`.

---

## 1. Sort
*Time Complexity: O(NlogN) | Space Complexity: O(1) or O(N)*

- [ ] [148. Sort List](src/main/java/com/leetcode/category/sort/SortList.java) ([link](https://leetcode.com/problems/sort-list/)) (🟡 Medium)
- [ ] [56. Merge Intervals](src/main/java/com/leetcode/category/sort/MergeIntervals.java) ([link](https://leetcode.com/problems/merge-intervals/)) (🟡 Medium)
- [ ] [27. Remove Element](src/main/java/com/leetcode/category/sort/RemoveElement.java) ([link](https://leetcode.com/problems/remove-element/)) (🟢 Easy)
- [ ] [179. Largest Number](src/main/java/com/leetcode/category/sort/LargestNumber.java) ([link](https://leetcode.com/problems/largest-number/)) (🟡 Medium)
- [ ] [75. Sort Colors](src/main/java/com/leetcode/category/sort/SortColors.java) ([link](https://leetcode.com/problems/sort-colors/)) (🟡 Medium)
- [ ] [215. Kth Largest Element in an Array](src/main/java/com/leetcode/category/sort/KthLargestElementInAnArray.java) ([link](https://leetcode.com/problems/kth-largest-element-in-an-array/)) (🟡 Medium) *Tip: QuickSelect or Heap*
- [ ] [4. Median of Two Sorted Arrays](src/main/java/com/leetcode/category/sort/MedianOfTwoSortedArrays.java) ([link](https://leetcode.com/problems/median-of-two-sorted-arrays/)) (🔴 Hard)

## 2. Linked List
*Core Skills: Reverse, Dummy Node, Slow/Fast Pointers*

- [ ] [206. Reverse Linked List](src/main/java/com/leetcode/category/linkedlist/ReverseLinkedList.java) ([link](https://leetcode.com/problems/reverse-linked-list/)) (🟢 Easy) *Must Memorize*
- [ ] [876. Middle of the Linked List](src/main/java/com/leetcode/category/linkedlist/MiddleOfTheLinkedList.java) ([link](https://leetcode.com/problems/middle-of-the-linked-list/)) (🟢 Easy)
- [ ] [160. Intersection of Two Linked Lists](src/main/java/com/leetcode/category/linkedlist/IntersectionOfTwoLinkedLists.java) ([link](https://leetcode.com/problems/intersection-of-two-linked-lists/)) (🟢 Easy)
- [ ] [141. Linked List Cycle](src/main/java/com/leetcode/category/linkedlist/LinkedListCycle.java) ([link](https://leetcode.com/problems/linked-list-cycle/)) (🟢 Easy)
- [ ] [92. Reverse Linked List II](src/main/java/com/leetcode/category/linkedlist/ReverseLinkedListII.java) ([link](https://leetcode.com/problems/reverse-linked-list-ii/)) (🟡 Medium)
- [ ] [328. Odd Even Linked List](src/main/java/com/leetcode/category/linkedlist/OddEvenLinkedList.java) ([link](https://leetcode.com/problems/odd-even-linked-list/)) (🟡 Medium)

## 3. Stack / Queue / Hash
*Core Skills: Monotonic Stack, Sliding Window Max, HashMap design*

### Queue
- [ ] [225. Implement Stack using Queues](https://leetcode.com/problems/implement-stack-using-queues/) (🟢 Easy)
- [ ] [346. Moving Average from Data Stream](https://leetcode.com/problems/moving-average-from-data-stream/) (🟢 Easy)
- [ ] [281. Zigzag Iterator](https://leetcode.com/problems/zigzag-iterator/) (🟡 Medium)
- [ ] [1429. First Unique Number](https://leetcode.com/problems/first-unique-number/) (🟡 Medium)
- [ ] [54. Spiral Matrix](https://leetcode.com/problems/spiral-matrix/) (🟡 Medium)
- [ ] [362. Design Hit Counter](https://leetcode.com/problems/design-hit-counter/) (🟡 Medium)

### Stack
- [ ] [155. Min Stack](https://leetcode.com/problems/min-stack/) (🟡 Medium)
- [ ] [232. Implement Queue using Stacks](https://leetcode.com/problems/implement-queue-using-stacks/) (🟢 Easy)
- [ ] [150. Evaluate Reverse Polish Notation](https://leetcode.com/problems/evaluate-reverse-polish-notation/) (🟡 Medium)
- [ ] [224. Basic Calculator II](https://leetcode.com/problems/basic-calculator-ii/) (🟡 Medium)
- [ ] [20. Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) (🟢 Easy)
- [ ] [1472. Design Browser History](https://leetcode.com/problems/design-browser-history/) (🟡 Medium)
- [ ] [1209. Remove All Adjacent Duplicates in String II](https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string-ii/) (🟡 Medium)
- [ ] [1249. Minimum Remove to Make Valid Parentheses](https://leetcode.com/problems/minimum-remove-to-make-valid-parentheses/) (🟡 Medium)
- [ ] [735. Asteroid Collision](https://leetcode.com/problems/asteroid-collision/) (🟡 Medium)

### Hashmap / Set
- [ ] [1. Two Sum](https://leetcode.com/problems/two-sum/) (🟢 Easy)
- [ ] [146. LRU Cache](https://leetcode.com/problems/lru-cache/) (🟡 Medium) *Classic Design Question*
- [ ] [128. Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) (🟡 Medium)
- [ ] [73. Set Matrix Zeroes](https://leetcode.com/problems/set-matrix-zeroes/) (🟡 Medium)
- [ ] [380. Insert Delete GetRandom O(1)](https://leetcode.com/problems/insert-delete-getrandom-o1/) (🟡 Medium)
- [ ] [49. Group Anagrams](https://leetcode.com/problems/group-anagrams/) (🟡 Medium)
- [ ] [350. Intersection of Two Arrays II](https://leetcode.com/problems/intersection-of-two-arrays-ii/) (🟢 Easy)
- [ ] [299. Bulls and Cows](https://leetcode.com/problems/bulls-and-cows/) (🟡 Medium)
- [ ] [348. Design Tic-Tac-Toe](https://leetcode.com/problems/design-tic-tac-toe/) (🟡 Medium)

## 4. Heap / Priority Queue
*Core Skills: Top K, Merge K, Median finding*

- [ ] [973. K Closest Points to Origin](https://leetcode.com/problems/k-closest-points-to-origin/) (🟡 Medium)
- [ ] [347. Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) (🟡 Medium)
- [ ] [23. Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/) (🔴 Hard)
- [ ] [264. Ugly Number II](https://leetcode.com/problems/ugly-number-ii/) (🟡 Medium)
- [ ] [1086. High Five](https://leetcode.com/problems/high-five/) (🟢 Easy)
- [ ] [88. Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/) (🟢 Easy)
- [ ] [692. Top K Frequent Words](https://leetcode.com/problems/top-k-frequent-words/) (🟡 Medium)
- [ ] [378. Kth Smallest Element in a Sorted Matrix](https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/) (🟡 Medium)
- [ ] [295. Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/) (🔴 Hard)
- [ ] [767. Reorganize String](https://leetcode.com/problems/reorganize-string/) (🟡 Medium)
- [ ] [1438. Longest Continuous Subarray w/ Diff Limit](https://leetcode.com/problems/longest-continuous-subarray-with-absolute-diff-less-than-or-equal-to-limit/) (🟡 Medium)
- [ ] [895. Maximum Frequency Stack](https://leetcode.com/problems/maximum-frequency-stack/) (🔴 Hard)

## 5. Binary Search
*Core Skills: Search range, Rotated array, Implicit BS (answer range)*

- [ ] [34. Find First and Last Position of Element](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/) (🟡 Medium)
- [ ] [33. Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) (🟡 Medium)
- [ ] [1095. Find in Mountain Array](https://leetcode.com/problems/find-in-mountain-array/) (🔴 Hard)
- [ ] [162. Find Peak Element](https://leetcode.com/problems/find-peak-element/) (🟡 Medium)
- [ ] [278. First Bad Version](https://leetcode.com/problems/first-bad-version/) (🟢 Easy)
- [ ] [74. Search a 2D Matrix](https://leetcode.com/problems/search-a-2d-matrix/) (🟡 Medium)
- [ ] [240. Search a 2D Matrix II](https://leetcode.com/problems/search-a-2d-matrix-ii/) (🟡 Medium)
- [ ] [69. Sqrt(x)](https://leetcode.com/problems/sqrtx/) (🟢 Easy)
- [ ] [540. Single Element in a Sorted Array](https://leetcode.com/problems/single-element-in-a-sorted-array/) (🟡 Medium)
- [ ] [644. Maximum Average Subarray II](https://leetcode.com/problems/maximum-average-subarray-ii/) (🔴 Hard)
- [ ] [528. Random Pick with Weight](https://leetcode.com/problems/random-pick-with-weight/) (🟡 Medium)
- [ ] [1300. Sum of Mutated Array Closest to Target](https://leetcode.com/problems/sum-of-mutated-array-closest-to-target/) (🟡 Medium)
- [ ] [1060. Missing Element in Sorted Array](https://leetcode.com/problems/missing-element-in-sorted-array/) (🟡 Medium)
- [ ] [1062. Longest Repeating Substring](https://leetcode.com/problems/longest-repeating-substring/) (🟡 Medium)
- [ ] [1891. Cutting Ribbons](https://leetcode.com/problems/cutting-ribbons/) (🟡 Medium)
- [ ] [410. Split Array Largest Sum](https://leetcode.com/problems/split-array-largest-sum/) (🔴 Hard)

## 6. Two Pointers
*Core Skills: Face-to-face, Same direction (Sliding Window)*

### Opposite Direction
- [ ] [409. Longest Palindrome](https://leetcode.com/problems/longest-palindrome/) (🟢 Easy)
- [ ] [125. Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) (🟢 Easy)
- [ ] [5. Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring/) (🟡 Medium)
- [ ] [647. Palindromic Substrings](https://leetcode.com/problems/palindromic-substrings/) (🟡 Medium)

### Sum Problems (Face-to-Face)
- [ ] [1. Two Sum (Sorted ver.)](https://leetcode.com/problems/two-sum/) (🟢 Easy)
- [ ] [167. Two Sum II - Input array is sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) (🟡 Medium)
- [ ] [15. 3Sum](https://leetcode.com/problems/3sum/) (🟡 Medium)
- [ ] [16. 3Sum Closest](https://leetcode.com/problems/3sum-closest/) (🟡 Medium)
- [ ] [18. 4Sum](https://leetcode.com/problems/4sum/) (🟡 Medium)
- [ ] [454. 4Sum II](https://leetcode.com/problems/4sum-ii/) (🟡 Medium)
- [ ] [277. Find the Celebrity](https://leetcode.com/problems/find-the-celebrity/) (🟡 Medium)
- [ ] [11. Container With Most Water](https://leetcode.com/problems/container-with-most-water/) (🟡 Medium)
- [ ] [186. Reverse Words in a String II](https://leetcode.com/problems/reverse-words-in-a-string-ii/) (🟡 Medium)

### Sliding Window (Same Direction)
- [ ] [283. Move Zeroes](https://leetcode.com/problems/move-zeroes/) (🟢 Easy)
- [ ] [26. Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) (🟢 Easy)
- [ ] [395. Longest Substring with >= K Repeating Characters](https://leetcode.com/problems/longest-substring-with-at-least-k-repeating-characters/) (🟡 Medium)
- [ ] [340. Longest Substring with <= K Distinct Characters](https://leetcode.com/problems/longest-substring-with-at-most-k-distinct-characters/) (🟡 Medium)
- [ ] [424. Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/) (🟡 Medium)
- [ ] [76. Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) (🔴 Hard)
- [ ] [3. Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) (🟡 Medium)
- [ ] [1004. Max Consecutive Ones III](https://leetcode.com/problems/max-consecutive-ones-iii/) (🟡 Medium)
- [ ] [1658. Minimum Operations to Reduce X to Zero](https://leetcode.com/problems/minimum-operations-to-reduce-x-to-zero/) (🟡 Medium)

## 7. BFS (Breadth-First Search)
*Core Skills: Level order traversal, Shortest Path in Graph/Matrix*

- [ ] [102. Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/) (🟡 Medium)
- [ ] [103. Binary Tree Zigzag Level Order Traversal](https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/) (🟡 Medium)
- [ ] [297. Serialize and Deserialize Binary Tree](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/) (🔴 Hard)
- [ ] [314. Binary Tree Vertical Order Traversal](https://leetcode.com/problems/binary-tree-vertical-order-traversal/) (🟡 Medium)
- [ ] [200. Number of Islands](https://leetcode.com/problems/number-of-islands/) (🟡 Medium)
- [ ] [133. Clone Graph](https://leetcode.com/problems/clone-graph/) (🟡 Medium)
- [ ] [127. Word Ladder](https://leetcode.com/problems/word-ladder/) (🔴 Hard)
- [ ] [490. The Maze](https://leetcode.com/problems/the-maze/) (🟡 Medium)
- [ ] [323. Number of Connected Components](https://leetcode.com/problems/number-of-connected-components-in-an-undirected-graph/) (🟡 Medium)
- [ ] [130. Surrounded Regions](https://leetcode.com/problems/surrounded-regions/) (🟡 Medium)
- [ ] [752. Open the Lock](https://leetcode.com/problems/open-the-lock/) (🟡 Medium)
- [ ] [815. Bus Routes](https://leetcode.com/problems/bus-routes/) (🔴 Hard)
- [ ] [1091. Shortest Path in Binary Matrix](https://leetcode.com/problems/shortest-path-in-binary-matrix/) (🟡 Medium)
- [ ] [542. 01 Matrix](https://leetcode.com/problems/01-matrix/) (🟡 Medium)
- [ ] [1293. Shortest Path in a Grid with Obstacles](https://leetcode.com/problems/shortest-path-in-a-grid-with-obstacles-elimination/) (🔴 Hard)
- [ ] [417. Pacific Atlantic Water Flow](https://leetcode.com/problems/pacific-atlantic-water-flow/) (🟡 Medium)

### Topological Sort
- [ ] [207. Course Schedule](https://leetcode.com/problems/course-schedule/) (🟡 Medium)
- [ ] [444. Sequence Reconstruction](https://leetcode.com/problems/sequence-reconstruction/) (🟡 Medium)
- [ ] [269. Alien Dictionary](https://leetcode.com/problems/alien-dictionary/) (🔴 Hard)
- [ ] [310. Minimum Height Trees](https://leetcode.com/problems/minimum-height-trees/) (🟡 Medium)
- [ ] [366. Find Leaves of Binary Tree](https://leetcode.com/problems/find-leaves-of-binary-tree/) (🟡 Medium)

## 8. DFS (Depth-First Search)
*Core Skills: Recursion, Backtracking, Divide & Conquer*

### Tree DFS
- [ ] [543. Diameter of Binary Tree](https://leetcode.com/problems/diameter-of-binary-tree/) (🟢 Easy)
- [ ] [124. Binary Tree Maximum Path Sum](https://leetcode.com/problems/binary-tree-maximum-path-sum/) (🔴 Hard)
- [ ] [226. Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) (🟢 Easy)
- [ ] [101. Symmetric Tree](https://leetcode.com/problems/symmetric-tree/) (🟢 Easy)
- [ ] [951. Flip Equivalent Binary Trees](https://leetcode.com/problems/flip-equivalent-binary-trees/) (🟡 Medium)
- [ ] [236. Lowest Common Ancestor of a Binary Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/) (🟡 Medium)
- [ ] [105. Construct BT from Preorder and Inorder](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) (🟡 Medium)
- [ ] [104. Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) (🟢 Easy)
- [ ] [987. Vertical Order Traversal of a Binary Tree](https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/) (🔴 Hard)
- [ ] [1485. Clone Binary Tree With Random Pointer](https://leetcode.com/problems/clone-binary-tree-with-random-pointer/) (🟡 Medium)
- [ ] [572. Subtree of Another Tree](https://leetcode.com/problems/subtree-of-another-tree/) (🟢 Easy)
- [ ] [863. All Nodes Distance K in Binary Tree](https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree/) (🟡 Medium)
- [ ] [1110. Delete Nodes And Return Forest](https://leetcode.com/problems/delete-nodes-and-return-forest/) (🟡 Medium)

### BST (Binary Search Tree)
- [ ] [230. Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) (🟡 Medium)
- [ ] [98. Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) (🟡 Medium)
- [ ] [270. Closest Binary Search Tree Value](https://leetcode.com/problems/closest-binary-search-tree-value/) (🟢 Easy)
- [ ] [235. Lowest Common Ancestor of a BST](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/) (🟢 Easy)
- [ ] [669. Trim a Binary Search Tree](https://leetcode.com/problems/trim-a-binary-search-tree/) (🟡 Medium)
- [ ] [700. Search in a Binary Search Tree](https://leetcode.com/problems/search-in-a-binary-search-tree/) (🟢 Easy)
- [ ] [108. Convert Sorted Array to BST](https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/) (🟢 Easy)
- [ ] [333. Largest BST Subtree](https://leetcode.com/problems/largest-bst-subtree/) (🟡 Medium)
- [ ] [285. Inorder Successor in BST](https://leetcode.com/problems/inorder-successor-in-bst/) (🟡 Medium)

### Backtracking / Graph DFS
- [ ] [394. Decode String](https://leetcode.com/problems/decode-string/) (🟡 Medium)
- [ ] [51. N-Queens](https://leetcode.com/problems/n-queens/) (🔴 Hard)
- [ ] [291. Word Pattern II](https://leetcode.com/problems/word-pattern-ii/) (🟡 Medium)
- [ ] [126. Word Ladder II](https://leetcode.com/problems/word-ladder-ii/) (🔴 Hard)
- [ ] [93. Restore IP Addresses](https://leetcode.com/problems/restore-ip-addresses/) (🟡 Medium)
- [ ] [22. Generate Parentheses](https://leetcode.com/problems/generate-parentheses/) (🟡 Medium)
- [ ] [856. Score of Parentheses](https://leetcode.com/problems/score-of-parentheses/) (🟡 Medium)
- [ ] [301. Remove Invalid Parentheses](https://leetcode.com/problems/remove-invalid-parentheses/) (🔴 Hard)
- [ ] [37. Sudoku Solver](https://leetcode.com/problems/sudoku-solver/) (🔴 Hard)
- [ ] [212. Word Search II](https://leetcode.com/problems/word-search-ii/) (🔴 Hard)
- [ ] [1087. Brace Expansion](https://leetcode.com/problems/brace-expansion/) (🟡 Medium)
- [ ] [399. Evaluate Division](https://leetcode.com/problems/evaluate-division/) (🟡 Medium)
- [ ] [1274. Number of Ships in a Rectangle](https://leetcode.com/problems/number-of-ships-in-a-rectangle/) (🔴 Hard)
- [ ] [1376. Time Needed to Inform All Employees](https://leetcode.com/problems/time-needed-to-inform-all-employees/) (🟡 Medium)
- [ ] [694. Number of Distinct Islands](https://leetcode.com/problems/number-of-distinct-islands/) (🟡 Medium)
- [ ] [131. Palindrome Partitioning](https://leetcode.com/problems/palindrome-partitioning/) (🟡 Medium)
- [ ] [17. Letter Combinations of a Phone Number](https://leetcode.com/problems/letter-combinations-of-a-phone-number/) (🟡 Medium)
- [ ] [39. Combination Sum](https://leetcode.com/problems/combination-sum/) (🟡 Medium)
- [ ] [78. Subsets](https://leetcode.com/problems/subsets/) (🟡 Medium)
- [ ] [46. Permutations](https://leetcode.com/problems/permutations/) (🟡 Medium)
- [ ] [77. Combinations](https://leetcode.com/problems/combinations/) (🟡 Medium)
- [ ] [698. Partition to K Equal Sum Subsets](https://leetcode.com/problems/partition-to-k-equal-sum-subsets/) (🟡 Medium)
- [ ] [526. Beautiful Arrangement](https://leetcode.com/problems/beautiful-arrangement/) (🟡 Medium)

### Memoization
- [ ] [139. Word Break II](https://leetcode.com/problems/word-break-ii/) (🔴 Hard)
- [ ] [72. Edit Distance](https://leetcode.com/problems/edit-distance/) (🔴 Hard)
- [ ] [377. Combination Sum IV](https://leetcode.com/problems/combination-sum-iv/) (🟡 Medium)
- [ ] [1235. Maximum Profit in Job Scheduling](https://leetcode.com/problems/maximum-profit-in-job-scheduling/) (🔴 Hard)
- [ ] [1335. Minimum Difficulty of a Job Schedule](https://leetcode.com/problems/minimum-difficulty-of-a-job-schedule/) (🔴 Hard)
- [ ] [1216. Valid Palindrome III](https://leetcode.com/problems/valid-palindrome-iii/) (🔴 Hard)
- [ ] [97. Interleaving String](https://leetcode.com/problems/interleaving-string/) (🟡 Medium)
- [ ] [472. Concatenated Words](https://leetcode.com/problems/concatenated-words/) (🔴 Hard)
- [ ] [403. Frog Jump](https://leetcode.com/problems/frog-jump/) (🔴 Hard)
- [ ] [329. Longest Increasing Path in a Matrix](https://leetcode.com/problems/longest-increasing-path-in-a-matrix/) (🔴 Hard)

## 9. Prefix Sum
*Core Skills: Range Sum, Subarray Sum*

- [ ] [53. Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) (🟡 Medium)
- [ ] [1423. Maximum Points You Can Obtain from Cards](https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/) (🟡 Medium)
- [ ] [1031. Maximum Sum of Two Non-Overlapping Subarrays](https://leetcode.com/problems/maximum-sum-of-two-non-overlapping-subarrays/) (🟡 Medium)
- [ ] [523. Continuous Subarray Sum](https://leetcode.com/problems/continuous-subarray-sum/) (🟡 Medium)
- [ ] [304. Range Sum Query 2D - Immutable](https://leetcode.com/problems/range-sum-query-2d-immutable/) (🟡 Medium)

---

## 🛠 Java Template

Copy this template for each problem to get started quickly.

```java
package com.leetcode.category;

/**
 * Problem: [Problem Name]
 * URL: [Link]
 * Difficulty: [Easy/Medium/Hard]
 * Pattern: [Two Pointers / DFS / etc.]
 */
public class Solution {
    public static void main(String[] args) {
        Solution sol = new Solution();
        // Test cases here
    }

    public void solve() {
        // Implementation
    }
}
