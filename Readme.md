# Add Two Numbers - LeetCode Problem #2

This repository contains a Java solution for the LeetCode problem [Add Two Numbers](https://leetcode.com/problems/add-two-numbers/description/).

## Problem Description

You are given two **non-empty** linked lists representing two non-negative integers. The digits are stored in **reverse order**, and each of their nodes contains a single digit. Add the two numbers and return the sum as a linked list.

You may assume the two numbers do not contain any leading zero, except the number 0 itself.

### Example 1:
```
Input: l1 = [2,4,3], l2 = [5,6,4]
Output: [7,0,8]
Explanation: 342 + 465 = 807
```

### Example 2:
```
Input: l1 = [0], l2 = [0]
Output: [0]
```

### Example 3:
```
Input: l1 = [9,9,9,9,9,9,9], l2 = [9,9,9,9]
Output: [8,9,9,9,0,0,0,1]
```

## Solution

The solution uses a single pass algorithm that processes both linked lists simultaneously while handling carry values.

### Algorithm:
1. Initialize a dummy head node and a current pointer
2. Keep track of carry from previous digit addition
3. Iterate through both lists while either list has remaining nodes or carry exists
4. For each position, add corresponding digits plus carry
5. Update carry for next iteration and set current node value
6. Move to next nodes in both lists
7. Return the result starting from dummy.next

### Time Complexity: O(max(m, n))
Where m and n are the lengths of the two input linked lists.

### Space Complexity: O(max(m, n))
The output list can have at most max(m, n) + 1 nodes.

## Files

- `ListNode.java` - Definition of the ListNode class
- `Solution.java` - Main solution implementation
- `SolutionTest.java` - JUnit test cases

## Running Tests

To run the tests, make sure you have JUnit 5 in your classpath and execute:

```bash
javac -cp junit-platform-console-standalone-1.9.3.jar:. *.java
java -cp junit-platform-console-standalone-1.9.3.jar:. org.junit.platform.console.ConsoleLauncher --class-path . --select-class SolutionTest
```

## Test Cases Included

- Simple addition with carry
- Different length numbers
- Edge case with maximum carry

## LeetCode Link
[Problem #2 - Add Two Numbers](https://leetcode.com/problems/add-two-numbers/description/)