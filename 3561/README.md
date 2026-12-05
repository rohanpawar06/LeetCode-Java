# 3561. Resulting String After Adjacent Removals

**Difficulty:** Medium  
**LeetCode:** [3561. Resulting String After Adjacent Removals](https://leetcode.com/problems/resulting-string-after-adjacent-removals/)  
**Topics:** String, Stack, Simulation

---

## Problem Statement

You are given a string `s`. Repeatedly remove any adjacent pair of characters that are consecutive in the alphabet. The alphabet is circular, so `a` and `z` are also considered consecutive.

Continue until no more valid adjacent pairs can be removed, and return the resulting string.

---

## Intuition

When two adjacent characters are removed, the characters on either side may become adjacent and form another removable pair.

A stack is suitable for this process. It stores the characters that have not been removed. For each new character, compare it with the last character in the stack:

- If they are consecutive, remove the stack's last character and skip the current character.
- Otherwise, add the current character to the stack.

This automatically handles newly adjacent pairs as the string is processed.

---

## Approach

1. Create a `StringBuilder` to use as a stack.
2. Traverse the input string from left to right.
3. If the stack is not empty, compare its last character with the current character.
4. Calculate the absolute difference between the two characters.
5. If the difference is `1` or `25`, remove the last character from the stack and do not add the current character.
6. Otherwise, append the current character.
7. Return the remaining characters.

The difference `25` handles the circular alphabet pair `a` and `z`.

---

## Java Solution

```java
class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (stack.length() > 0) {
                char top = stack.charAt(stack.length() - 1);
                int diff = Math.abs(top - c);

                if (diff == 1 || diff == 25) {
                    stack.deleteCharAt(stack.length() - 1);
                    continue;
                }
            }

            stack.append(c);
        }

        return stack.toString();
    }
}
```

---

## Example

**Input:**
```
s = "abc"
```

**Processing:**
- The characters `a` and `b` are consecutive, so they are removed.
- The remaining character is `c`.

**Output:**
```
"c"
```

Another example:

**Input:** `"adcb"`  
**Output:** `""`

The pair `d,c` is removed, and then `a,b` become adjacent and are also removed.

---

## Key Learning

A stack is useful when removing adjacent elements can create new adjacent pairs. Instead of repeatedly scanning the whole string, process each character once and compare it with the most recently retained character.

---

## Complexity Analysis

Let `n` be the length of the input string.

- **Time Complexity:** `O(n)). Each character is processed once, and each stack operation takes constant time.
- **Space Complexity:** `O(n)). In the worst case, all characters remain in the stack.

---

## Language

Java
