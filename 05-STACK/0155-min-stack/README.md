# 155. Min Stack

- **Difficulty:** Medium
- **LeetCode:** https://leetcode.com/problems/min-stack/

## Approach

Maintain a values stack and a second stack of minimums. Push a value onto the minimum stack when it is no greater than the current minimum.

## Complexity

- **Time:** O(1) per operation
- **Space:** O(n)

## Java solution

See [0155-min-stack.java](./0155-min-stack.java).
