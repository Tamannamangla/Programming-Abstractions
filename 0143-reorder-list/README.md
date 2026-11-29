# 143. Reorder List

**Difficulty:** `Medium`  
**Topics:** `Linked List, Two Pointers, Stack, Recursion`  
**LeetCode URL:** [Problem Link](https://leetcode.com/problems/reorder-list/)

## Problem Statement

You are given the head of a singly linked-list. The list can be represented as:

L<sub>0</sub> &rarr; L<sub>1</sub> &rarr; &hellip; &rarr; L<sub>n - 1</sub> &rarr; L<sub>n</sub>

*Reorder the list to be on the following form:*

L<sub>0</sub> &rarr; L<sub>n</sub> &rarr; L<sub>1</sub> &rarr; L<sub>n - 1</sub> &rarr; L<sub>2</sub> &rarr; L<sub>n - 2</sub> &rarr; &hellip;

You may not modify the values in the list&#39;s nodes. Only nodes themselves may be changed.

 

<strong class="example">Example 1:</strong>

<img alt="" src="https://assets.leetcode.com/uploads/2021/03/04/reorder1linked-list.jpg" style="width: 422px; height: 222px;" />

**Input:** head = [1,2,3,4]
**Output:** [1,4,2,3]

<strong class="example">Example 2:</strong>

<img alt="" src="https://assets.leetcode.com/uploads/2021/03/09/reorder2-linked-list.jpg" style="width: 542px; height: 222px;" />

**Input:** head = [1,2,3,4,5]
**Output:** [1,5,2,4,3]

 

**Constraints:**

	
The number of nodes in the list is in the range `[1, 5 * 10<sup>4</sup>]`.

	
`1 <= Node.val <= 1000`

## Solution

Refer to `0143-reorder-list.java` in this directory.
