# 142. Linked List Cycle II

**Difficulty:** `Medium`  
**Topics:** `Hash Table, Linked List, Two Pointers, Floyd's Cycle Finding Algorithm`  
**LeetCode URL:** [Problem Link](https://leetcode.com/problems/linked-list-cycle-ii/)

## Problem Statement

Given the `head` of a linked list, return *the node where the cycle begins. If there is no cycle, return *`null`.

There is a cycle in a linked list if there is some node in the list that can be reached again by continuously following the `next` pointer. Internally, `pos` is used to denote the index of the node that tail&#39;s `next` pointer is connected to (**0-indexed**). It is `-1` if there is no cycle. **Note that** `pos` **is not passed as a parameter**.

**Do not modify** the linked list.

 

<strong class="example">Example 1:</strong>

<img alt="" src="https://assets.leetcode.com/uploads/2018/12/07/circularlinkedlist.png" style="height: 145px; width: 450px;" />

**Input:** head = [3,2,0,-4], pos = 1
**Output:** tail connects to node index 1
**Explanation:** There is a cycle in the linked list, where tail connects to the second node.

<strong class="example">Example 2:</strong>

<img alt="" src="https://assets.leetcode.com/uploads/2018/12/07/circularlinkedlist_test2.png" style="height: 105px; width: 201px;" />

**Input:** head = [1,2], pos = 0
**Output:** tail connects to node index 0
**Explanation:** There is a cycle in the linked list, where tail connects to the first node.

<strong class="example">Example 3:</strong>

<img alt="" src="https://assets.leetcode.com/uploads/2018/12/07/circularlinkedlist_test3.png" style="height: 65px; width: 65px;" />

**Input:** head = [1], pos = -1
**Output:** no cycle
**Explanation:** There is no cycle in the linked list.

 

**Constraints:**

	
The number of the nodes in the list is in the range `[0, 10<sup>4</sup>]`.

	
`-10<sup>5</sup> <= Node.val <= 10<sup>5</sup>`

	
`pos` is `-1` or a **valid index** in the linked-list.

 

**Follow up:** Can you solve it using `O(1)` (i.e. constant) memory?

## Solution

Refer to `0142-linked-list-cycle-ii.java` in this directory.
