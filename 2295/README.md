# 2295. Replace Elements in an Array

**Difficulty:** Medium  
**LeetCode:** [2295. Replace Elements in an Array](https://leetcode.com/problems/replace-elements-in-an-array/)  
**Topics:** Array, Hash Table

---

## Problem Statement

You are given a 0-indexed integer array `nums` and a 2D integer array `operations`, where each operation is represented as `[oldValue, newValue]`.

For each operation:
- Find the index where `oldValue` occurs in `nums`.
- Replace the value at that index with `newValue`.

It is guaranteed that `oldValue` exists in the array and `newValue` does not exist in the array before the operation.

Return the array after performing all operations in order.

---

## Intuition

Searching the array for `oldValue` during every operation would take linear time per operation.

Instead, use a HashMap to store the current position of each value:
- Key: array value.
- Value: index where that value is located.

When a value is replaced, update both the array and the HashMap. This makes each operation efficient.

---

## Approach: HashMap

1. Create a HashMap to store each number and its index.
2. Traverse `nums` and insert every value with its index.
3. Process each operation `[oldValue, newValue]`:
   - Get the index of `oldValue` from the map.
   - Update `nums[index]` to `newValue`.
   - Remove `oldValue` from the map.
   - Insert `newValue` with the same index.
4. Return the modified array.

---

## Java Solution

```java
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int[] op : operations) {
            int index = map.get(op[0]);

            nums[index] = op[1];

            map.remove(op[0]);
            map.put(op[1], index);
        }

        return nums;
    }
}
```

---

## Example

**Input:**
```
nums = [1, 2, 4, 6]
operations = [[1, 3], [4, 7], [6, 1]]
```

**Output:**
```
[3, 2, 7, 1]
```

**Explanation:**

- Initial array: `[1, 2, 4, 6]`
- After `[1, 3]`: `[3, 2, 4, 6]`
- After `[4, 7]`: `[3, 2, 7, 6]`
- After `[6, 1]`: `[3, 2, 7, 1]`

---

## Key Learning

When array values change but their positions remain fixed, maintaining a value-to-index HashMap avoids repeatedly searching the array. Remember to update the map after every replacement so it always represents the current array.

---

## Complexity Analysis

Let:
- `n` be the length of `nums`.
- `m` be the number of operations.

- **Time Complexity:** `O(n + m)` average — building the map takes `O(n)`, and each operation takes `O(1)` average time.
- **Space Complexity:** `O(n)` — the HashMap stores one entry for each array element.

---

## Language

Java
