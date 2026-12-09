# 937. Check if the Number is Armstrong

## Problem Statement

You are given an integer `n`. You need to check whether it is an Armstrong number or not. Return `true` if it is an Armstrong number, otherwise return `false`.

An **Armstrong number** is a number which is equal to the sum of the digits of the number, raised to the power of the number of digits.
---

## Examples

### Example 1
* **Input:** `n = 153`
* **Output:** `true`
* **Explanation:** Number of digits = 3.  
  $$1^3 + 5^3 + 3^3 = 1 + 125 + 27 = 153$$  
  Therefore, it is an Armstrong number.

### Example 2
* **Input:** `n = 12`
* **Output:** `false`
* **Explanation:** Number of digits = 2.  
  $$1^2 + 2^2 = 1 + 4 = 5$$  
  Therefore, it is not an Armstrong number.

### Practice Input
* **Input:** `n = 370`
* **Output:** `true`
* **Explanation:** Number of digits = 3.  
  $$3^3 + 7^3 + 0^3 = 27 + 343 + 0 = 370$$

---

## Solution (Java)

### Approach
1. **Handle Edge Cases:** Return `false` if `n < 0`, and `true` if `n == 0` (since $0^1 = 0$).
2. **Count Digits:** Use a temporary variable `temp = n` to count the total number of digits (`totalDigitInNumber`) without modifying the original `n`.
3. **Calculate Armstrong Sum:** Reset `temp = n`, extract each digit using `temp % 10`, raise it to `totalDigitInNumber`, and add it to `armstrong`.
4. **Compare:** Check if the calculated sum equals the original `n`.

### Code
```java
class Solution {
    public boolean isArmstrong(int n) {
        if (n < 0) return false;
        if (n == 0) return true;

        int armstrong = 0;
        int totalDigitInNumber = 0;
        int temp = n;

        while (temp > 0) {
            totalDigitInNumber++;
            temp /= 10;
        }

        temp = n;
        while (temp > 0) {
            int lastDigit = temp % 10;
            armstrong += (int) Math.pow(lastDigit, totalDigitInNumber);
            temp /= 10;
        }

        return armstrong == n;
    }
}
```

### Complexity Analysis
* **Time Complexity:** $O(\log_{10} n)$ — Both loops iterate once per digit in `n`.
* **Space Complexity:** $O(1)$ — Only a constant amount of extra variables is used.
