# 92. Reverse Linked List II

- **Difficulty:** Medium
- **LeetCode:** https://leetcode.com/problems/reverse-linked-list-ii/

## Approach

Use a dummy node and move before the reversal segment. Repeatedly remove the next node and insert it at the segment front.

## Complexity

- **Time:** O(n)
- **Space:** O(1)

## Java solution

See [0092-reverse-linked-list-ii.java](./0092-reverse-linked-list-ii.java).
