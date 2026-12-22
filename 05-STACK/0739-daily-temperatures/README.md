# 739. Daily Temperatures

- **Difficulty:** Medium
- **LeetCode:** https://leetcode.com/problems/daily-temperatures/

## Approach

Use a monotonic decreasing stack of indices. When a warmer day appears, pop earlier indices and record the wait in days.

## Complexity

- **Time:** O(n)
- **Space:** O(n)

## Java solution

See [0739-daily-temperatures.java](./0739-daily-temperatures.java).
