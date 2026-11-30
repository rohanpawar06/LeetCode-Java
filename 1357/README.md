# 1357. Apply Discount Every n Orders

**Difficulty:** Medium  
**LeetCode:** [1357. Apply Discount Every n Orders](https://leetcode.com/problems/apply-discount-every-n-orders/)  
**Topics:** Hash Table, Design

---

## Problem Statement

Design a cashier system that applies a discount to every `n`-th customer.

The constructor receives:
- `n`: the number of customers between discounts.
- `discount`: the discount percentage.
- `products`: product IDs.
- `prices`: the corresponding prices of those products.

For each customer, `getBill()` receives product IDs and their quantities. Calculate the total bill and apply the discount when the customer is the `n`-th customer, or a multiple of `n`.

---

## Intuition

We need two things:

1. A `HashMap` to quickly find the price of each product using its ID.
2. A counter to track how many customers have placed an order.

Whenever the counter is divisible by `n`, apply the discount to the bill.

---

## Approach

1. Store every product ID and its price in a HashMap.
2. Initialize the customer counter to zero.
3. Whenever `getBill()` is called, increase the counter.
4. Calculate the bill by multiplying each product's price by its quantity.
5. If `count % n == 0`, apply the discount.
6. Return the final bill as a double.

---

## Java Solution

```java
import java.util.HashMap;
import java.util.Map;

class Cashier {

    private int n;
    private int discount;
    private int count;
    private Map<Integer, Integer> prices;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.count = 0;
        this.prices = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            this.prices.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        count++;

        double total = 0;

        for (int i = 0; i < product.length; i++) {
            total += prices.get(product[i]) * amount[i];
        }

        if (count % n == 0) {
            total = total * (100 - discount) / 100.0;
        }

        return total;
    }
}
```

---

## Example

Suppose:
- `n = 3`
- `discount = 50`
- A customer's bill before discount is `500`.

If this is the third customer, the discount is applied:

```
Final Bill = 500 * (100 - 50) / 100
           = 250.0
```

**Output:** `250.0`

---

## Key Learning

- Use a HashMap when values need to be accessed using unique IDs.
- Use a counter to track repeated operations.
- Use the modulo operator (`%`) to identify every `n`-th operation.

---

## Complexity Analysis

Let:
- `P` = number of products in the constructor.
- `K` = number of product entries in one customer's bill.

**Time Complexity:**
- Constructor: `O(P)` average time to build the HashMap.
- `getBill()`: `O(K)` average time for price lookups and bill calculation.

**Space Complexity:** `O(P)` for storing product prices in the HashMap.

---

## Language

Java
