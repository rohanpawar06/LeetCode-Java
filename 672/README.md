# 672. Bulb Switcher II

**Difficulty:** Medium

**LeetCode:** https://leetcode.com/problems/bulb-switcher-ii/

**Tags:** Math, Bit Manipulation, Enumeration

## Problem Statement

There are `n` bulbs, initially turned on. You are given an integer `presses` and four buttons:

1. Toggle all bulbs.
2. Toggle bulbs at even positions.
3. Toggle bulbs at odd positions.
4. Toggle bulbs at positions `1, 4, 7, ...`.

Return the number of different configurations that can appear after exactly `presses` button presses.

## Intuition

Pressing the same button twice cancels its effect. Therefore, only whether each button is pressed an odd or even number of times matters.

There are four buttons, so there are only `2^4 = 16` possible odd/even combinations. We can enumerate these combinations and store the resulting bulb configurations in a set to count only unique states.

Only the first six bulbs need to be represented because the toggle patterns repeat every six positions.

## Approach

1. Represent the initially ON bulbs with a bitmask.
2. Store the four button patterns as bitmasks.
3. Enumerate all 16 subsets of buttons.
4. Count the selected buttons. A subset is possible after exactly `presses` operations if its selected count is no greater than `presses` and the difference is even. The remaining presses can then be performed in cancelling pairs.
5. Apply the selected button masks using XOR.
6. Add the resulting configuration to a set.
7. Return the number of unique configurations.

## Algorithm

- Limit the represented bulb count to `min(n, 6)`.
- Set the initial mask to `(1 << n) - 1`.
- Use button masks `{63, 42, 21, 9}`.
- For each subset from 0 to 15:
  - Check the exact-press parity condition.
  - Start from the initial ON state.
  - XOR the masks of the selected buttons.
  - Keep only the first `n` bulb bits and add the state to the set.
- Return the set size.

## Example

**Input:** `n = 3, presses = 1`

Initially, the state is `111`.

The four possible single-button presses produce four different configurations:

- All bulbs: `000`
- Even positions: `101`
- Odd positions: `010`
- Positions 1, 4, ...: `110`

**Output:** `4`

## Key Learning

A toggle operation can be represented with XOR. When an operation is applied twice, its effect cancels. This allows us to enumerate button parity combinations instead of simulating every press.

## Complexity

- **Time Complexity:** `O(1)`, because only 16 button combinations and four buttons per combination are checked.
- **Space Complexity:** `O(1)`, because the set can contain at most 16 configurations.

## Language

Java
