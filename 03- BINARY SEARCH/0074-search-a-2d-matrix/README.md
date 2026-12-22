# 74. Search a 2D Matrix

- **Difficulty:** Medium
- **LeetCode:** https://leetcode.com/problems/search-a-2d-matrix/

## Approach

Treat the row-wise sorted matrix as one sorted array. Convert a flattened index to row and column using division and remainder.

## Complexity

- **Time:** O(log(m × n))
- **Space:** O(1)

## Java solution

See [0074-search-a-2d-matrix.java](./0074-search-a-2d-matrix.java).
