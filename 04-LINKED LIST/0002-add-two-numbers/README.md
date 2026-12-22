# 2. Add Two Numbers

- **Difficulty:** Medium
- **LeetCode:** https://leetcode.com/problems/add-two-numbers/

## Approach

Traverse both reversed-digit lists. Add digits and carry, append sum % 10, and carry sum / 10.

## Complexity

- **Time:** O(max(m, n))
- **Space:** O(max(m, n)) for the result list

## Java solution

See [0002-add-two-numbers.java](./0002-add-two-numbers.java).
