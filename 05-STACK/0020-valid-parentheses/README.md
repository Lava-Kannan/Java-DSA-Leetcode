# 20. Valid Parentheses

- **Difficulty:** Easy
- **LeetCode:** https://leetcode.com/problems/valid-parentheses/

## Approach

Push opening brackets. For each closing bracket, verify the top is its matching opener. The stack must be empty at the end.

## Complexity

- **Time:** O(n)
- **Space:** O(n)

## Java solution

See [0020-valid-parentheses.java](./0020-valid-parentheses.java).
