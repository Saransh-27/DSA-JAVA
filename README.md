# 🚀 Data Structures & Algorithms in Java

A structured collection of Data Structures and Algorithms solutions, concept procedures, and visual ASCII diagrams.

---

## 📂 Repository Layout

```text
Exersise/
│
├── 📁 01-Arrays/
│   ├── 📁 01-Basics-And-Math/
│   │   ├── EvenOrNot.java           # Count elements with even digit lengths
│   │   ├── arm.java                 # Armstrong number check
│   │   ├── fibo.java                # Fibonacci sequence generation
│   │   └── isDivisible.java         # Divisibility check (sum + product of digits)
│   │
│   ├── 📁 02-Arrays-And-Pointers/
│   │   ├── Max.java                 # Maximum element in array
│   │   ├── Minimum.java             # Minimum element in array
│   │   ├── Reverse.java             # In-place array reversal (Two Pointers)
│   │   └── Twosum.java              # Two Sum problem
│   │
│   ├── 📁 03-Searching-Algorithms/
│   │   ├── LinearSearch.java        # 1D & 2D Linear Search
│   │   ├── LinearSearchInString.java# Character search in String
│   │   ├── BinarySearch.java        # Order-Agnostic Binary Search (Overflow Prevention)
│   │   ├── GreaterOrEqualTo.java    # Ceiling and Floor in sorted array
│   │   ├── RangeOfNum.java          # First and Last position of element (LeetCode 34)
│   │   ├── MountainArray.java       # Peak index in Mountain/Bitonic Array
│   │   ├── MountainFind.java        # Search in Mountain/Bitonic Array (LeetCode 1095)
│   │   └── InfiniteArray.java       # Search in Infinite Sorted Array (Exponential Box Growth)
│   │
│   ├── 📁 04-Sorting-Algorithms/
│   │   ├── BubbleSort.java          # Sinking / Exchange Sort (O(N) best case optimization)
│   │   ├── SelectionSort.java       # Select & Place Sort (O(N) minimum swaps)
│   │   ├── InsertionSort.java       # Adaptive Insertion Sort
│   │   └── CyclicSort.java          # Cyclic Sort (1 to N index mapping)
│   │
│   ├── 📁 05-Cyclic-Sort-Pattern/
│   │   ├── FindMissing.java         # Find missing number in 0..N (LeetCode 268)
│   │   ├── FindPositiveMissing.java # First missing positive (LeetCode 41)
│   │   ├── FindRepeated.java        # Find duplicate number (LeetCode 287)
│   │   └── MisMatched.java          # Set Mismatch duplicate & missing pair (LeetCode 645)
│   │
│   └── 📁 06-2D-Arrays-And-Matrix/
│       ├── Multiarray.java          # 2D Matrix traversal & printing
│       ├── Search2D.java            # Staircase Search in Row & Column sorted matrix
│       ├── SortedMatrix.java        # Binary Search in Strictly Sorted 2D Matrix (4 Quadrants)
│       └── SolutionArray.java            # LeetCode problems solved locally.
│
├── 📁 02-Strings/                   # Future Topic
├── 📁 03-Recursion/                 # Future Topic
├── 📁 04-Linked-List/               # Future Topic
├── 📁 05-Stacks-And-Queues/         # Future Topic
├── 📁 06-Trees/                     # Future Topic
├── 📁 07-Graphs/                    # Future Topic
│
└── 📁 Indivisual folder containing leetcode code and problem statements.
```

---

## 📌 Procedure & Visual Diagram Format

Every algorithm program includes a comprehensive block comment (`/* ... */`) containing:
1. **`VISUAL / SYMBOLIC DIAGRAM`** – ASCII representation of pointers (`start`, `mid`, `end`), matrix quadrants, or mountain peak slopes.
2. **`STEP-BY-STEP PROCEDURE`** – Clear theoretical execution flow.
3. **`POINTER / INDEX ADJUSTMENT RATIONALE`** – Detailed rationale for index updates (`start = mid + 1`, `end = mid - 1`) preventing infinite loops.
4. **`EDGE CASE HANDLING`** – Handling boundary checks, 0-indexing, empty arrays, and variable copies (`originalNum`).
5. **`UNIQUE FORMULA & LOGIC`** – Math formulas (`mid = start + (end - start)/2`, `rem = num % 10`, `end = end + (end - start + 1) * 2`).

<!---LeetCode Topics Start-->
# LeetCode Topics
## Array
|  |
| ------- |
| [0001-two-sum](https://github.com/Saransh-27/DSA-JAVA/tree/master/0001-two-sum) |
| [0004-median-of-two-sorted-arrays](https://github.com/Saransh-27/DSA-JAVA/tree/master/0004-median-of-two-sorted-arrays) |
| [0014-longest-common-prefix](https://github.com/Saransh-27/DSA-JAVA/tree/master/0014-longest-common-prefix) |
| [0015-3sum](https://github.com/Saransh-27/DSA-JAVA/tree/master/0015-3sum) |
| [0016-3sum-closest](https://github.com/Saransh-27/DSA-JAVA/tree/master/0016-3sum-closest) |
| [0018-4sum](https://github.com/Saransh-27/DSA-JAVA/tree/master/0018-4sum) |
| [0026-remove-duplicates-from-sorted-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/0026-remove-duplicates-from-sorted-array) |
| [0027-remove-element](https://github.com/Saransh-27/DSA-JAVA/tree/master/0027-remove-element) |
| [0033-search-in-rotated-sorted-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/0033-search-in-rotated-sorted-array) |
| [0037-sudoku-solver](https://github.com/Saransh-27/DSA-JAVA/tree/master/0037-sudoku-solver) |
| [0039-combination-sum](https://github.com/Saransh-27/DSA-JAVA/tree/master/0039-combination-sum) |
| [0040-combination-sum-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0040-combination-sum-ii) |
| [0051-n-queens](https://github.com/Saransh-27/DSA-JAVA/tree/master/0051-n-queens) |
| [0053-maximum-subarray](https://github.com/Saransh-27/DSA-JAVA/tree/master/0053-maximum-subarray) |
| [0056-merge-intervals](https://github.com/Saransh-27/DSA-JAVA/tree/master/0056-merge-intervals) |
| [0059-spiral-matrix-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0059-spiral-matrix-ii) |
| [0063-unique-paths-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0063-unique-paths-ii) |
| [0066-plus-one](https://github.com/Saransh-27/DSA-JAVA/tree/master/0066-plus-one) |
| [0073-set-matrix-zeroes](https://github.com/Saransh-27/DSA-JAVA/tree/master/0073-set-matrix-zeroes) |
| [0075-sort-colors](https://github.com/Saransh-27/DSA-JAVA/tree/master/0075-sort-colors) |
| [0078-subsets](https://github.com/Saransh-27/DSA-JAVA/tree/master/0078-subsets) |
| [0079-word-search](https://github.com/Saransh-27/DSA-JAVA/tree/master/0079-word-search) |
| [0081-search-in-rotated-sorted-array-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0081-search-in-rotated-sorted-array-ii) |
| [0088-merge-sorted-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/0088-merge-sorted-array) |
| [0090-subsets-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0090-subsets-ii) |
| [0136-single-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0136-single-number) |
| [0137-single-number-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0137-single-number-ii) |
| [0154-find-minimum-in-rotated-sorted-array-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0154-find-minimum-in-rotated-sorted-array-ii) |
| [0162-find-peak-element](https://github.com/Saransh-27/DSA-JAVA/tree/master/0162-find-peak-element) |
| [0167-two-sum-ii-input-array-is-sorted](https://github.com/Saransh-27/DSA-JAVA/tree/master/0167-two-sum-ii-input-array-is-sorted) |
| [0189-rotate-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/0189-rotate-array) |
| [0198-house-robber](https://github.com/Saransh-27/DSA-JAVA/tree/master/0198-house-robber) |
| [0213-house-robber-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0213-house-robber-ii) |
| [0216-combination-sum-iii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0216-combination-sum-iii) |
| [0217-contains-duplicate](https://github.com/Saransh-27/DSA-JAVA/tree/master/0217-contains-duplicate) |
| [0238-product-of-array-except-self](https://github.com/Saransh-27/DSA-JAVA/tree/master/0238-product-of-array-except-self) |
| [0268-missing-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0268-missing-number) |
| [0287-find-the-duplicate-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0287-find-the-duplicate-number) |
| [0349-intersection-of-two-arrays](https://github.com/Saransh-27/DSA-JAVA/tree/master/0349-intersection-of-two-arrays) |
| [0414-third-maximum-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0414-third-maximum-number) |
| [0442-find-all-duplicates-in-an-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/0442-find-all-duplicates-in-an-array) |
| [0448-find-all-numbers-disappeared-in-an-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/0448-find-all-numbers-disappeared-in-an-array) |
| [0455-assign-cookies](https://github.com/Saransh-27/DSA-JAVA/tree/master/0455-assign-cookies) |
| [0540-single-element-in-a-sorted-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/0540-single-element-in-a-sorted-array) |
| [0566-reshape-the-matrix](https://github.com/Saransh-27/DSA-JAVA/tree/master/0566-reshape-the-matrix) |
| [0628-maximum-product-of-three-numbers](https://github.com/Saransh-27/DSA-JAVA/tree/master/0628-maximum-product-of-three-numbers) |
| [0645-set-mismatch](https://github.com/Saransh-27/DSA-JAVA/tree/master/0645-set-mismatch) |
| [0704-binary-search](https://github.com/Saransh-27/DSA-JAVA/tree/master/0704-binary-search) |
| [0832-flipping-an-image](https://github.com/Saransh-27/DSA-JAVA/tree/master/0832-flipping-an-image) |
| [0848-shifting-letters](https://github.com/Saransh-27/DSA-JAVA/tree/master/0848-shifting-letters) |
| [0852-peak-index-in-a-mountain-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/0852-peak-index-in-a-mountain-array) |
| [0867-transpose-matrix](https://github.com/Saransh-27/DSA-JAVA/tree/master/0867-transpose-matrix) |
| [0875-koko-eating-bananas](https://github.com/Saransh-27/DSA-JAVA/tree/master/0875-koko-eating-bananas) |
| [0905-sort-array-by-parity](https://github.com/Saransh-27/DSA-JAVA/tree/master/0905-sort-array-by-parity) |
| [0922-sort-array-by-parity-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0922-sort-array-by-parity-ii) |
| [0976-largest-perimeter-triangle](https://github.com/Saransh-27/DSA-JAVA/tree/master/0976-largest-perimeter-triangle) |
| [0977-squares-of-a-sorted-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/0977-squares-of-a-sorted-array) |
| [0980-unique-paths-iii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0980-unique-paths-iii) |
| [0989-add-to-array-form-of-integer](https://github.com/Saransh-27/DSA-JAVA/tree/master/0989-add-to-array-form-of-integer) |
| [1011-capacity-to-ship-packages-within-d-days](https://github.com/Saransh-27/DSA-JAVA/tree/master/1011-capacity-to-ship-packages-within-d-days) |
| [1023-camelcase-matching](https://github.com/Saransh-27/DSA-JAVA/tree/master/1023-camelcase-matching) |
| [1030-matrix-cells-in-distance-order](https://github.com/Saransh-27/DSA-JAVA/tree/master/1030-matrix-cells-in-distance-order) |
| [1051-height-checker](https://github.com/Saransh-27/DSA-JAVA/tree/master/1051-height-checker) |
| [1095-find-in-mountain-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/1095-find-in-mountain-array) |
| [1200-minimum-absolute-difference](https://github.com/Saransh-27/DSA-JAVA/tree/master/1200-minimum-absolute-difference) |
| [1217-minimum-cost-to-move-chips-to-the-same-position](https://github.com/Saransh-27/DSA-JAVA/tree/master/1217-minimum-cost-to-move-chips-to-the-same-position) |
| [1252-cells-with-odd-values-in-a-matrix](https://github.com/Saransh-27/DSA-JAVA/tree/master/1252-cells-with-odd-values-in-a-matrix) |
| [1295-find-numbers-with-even-number-of-digits](https://github.com/Saransh-27/DSA-JAVA/tree/master/1295-find-numbers-with-even-number-of-digits) |
| [1324-print-words-vertically](https://github.com/Saransh-27/DSA-JAVA/tree/master/1324-print-words-vertically) |
| [1351-count-negative-numbers-in-a-sorted-matrix](https://github.com/Saransh-27/DSA-JAVA/tree/master/1351-count-negative-numbers-in-a-sorted-matrix) |
| [1356-sort-integers-by-the-number-of-1-bits](https://github.com/Saransh-27/DSA-JAVA/tree/master/1356-sort-integers-by-the-number-of-1-bits) |
| [1380-lucky-numbers-in-a-matrix](https://github.com/Saransh-27/DSA-JAVA/tree/master/1380-lucky-numbers-in-a-matrix) |
| [1389-create-target-array-in-the-given-order](https://github.com/Saransh-27/DSA-JAVA/tree/master/1389-create-target-array-in-the-given-order) |
| [1431-kids-with-the-greatest-number-of-candies](https://github.com/Saransh-27/DSA-JAVA/tree/master/1431-kids-with-the-greatest-number-of-candies) |
| [1480-running-sum-of-1d-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/1480-running-sum-of-1d-array) |
| [1491-average-salary-excluding-the-minimum-and-maximum-salary](https://github.com/Saransh-27/DSA-JAVA/tree/master/1491-average-salary-excluding-the-minimum-and-maximum-salary) |
| [1502-can-make-arithmetic-progression-from-sequence](https://github.com/Saransh-27/DSA-JAVA/tree/master/1502-can-make-arithmetic-progression-from-sequence) |
| [1512-number-of-good-pairs](https://github.com/Saransh-27/DSA-JAVA/tree/master/1512-number-of-good-pairs) |
| [1528-shuffle-string](https://github.com/Saransh-27/DSA-JAVA/tree/master/1528-shuffle-string) |
| [1539-kth-missing-positive-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/1539-kth-missing-positive-number) |
| [1572-matrix-diagonal-sum](https://github.com/Saransh-27/DSA-JAVA/tree/master/1572-matrix-diagonal-sum) |
| [1608-special-array-with-x-elements-greater-than-or-equal-x](https://github.com/Saransh-27/DSA-JAVA/tree/master/1608-special-array-with-x-elements-greater-than-or-equal-x) |
| [1672-richest-customer-wealth](https://github.com/Saransh-27/DSA-JAVA/tree/master/1672-richest-customer-wealth) |
| [1684-count-the-number-of-consistent-strings](https://github.com/Saransh-27/DSA-JAVA/tree/master/1684-count-the-number-of-consistent-strings) |
| [1720-decode-xored-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/1720-decode-xored-array) |
| [1732-find-the-highest-altitude](https://github.com/Saransh-27/DSA-JAVA/tree/master/1732-find-the-highest-altitude) |
| [1773-count-items-matching-a-rule](https://github.com/Saransh-27/DSA-JAVA/tree/master/1773-count-items-matching-a-rule) |
| [1813-sentence-similarity-iii](https://github.com/Saransh-27/DSA-JAVA/tree/master/1813-sentence-similarity-iii) |
| [1835-find-xor-sum-of-all-pairs-bitwise-and](https://github.com/Saransh-27/DSA-JAVA/tree/master/1835-find-xor-sum-of-all-pairs-bitwise-and) |
| [1886-determine-whether-matrix-can-be-obtained-by-rotation](https://github.com/Saransh-27/DSA-JAVA/tree/master/1886-determine-whether-matrix-can-be-obtained-by-rotation) |
| [1898-maximum-number-of-removable-characters](https://github.com/Saransh-27/DSA-JAVA/tree/master/1898-maximum-number-of-removable-characters) |
| [1901-find-a-peak-element-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/1901-find-a-peak-element-ii) |
| [1920-build-array-from-permutation](https://github.com/Saransh-27/DSA-JAVA/tree/master/1920-build-array-from-permutation) |
| [1929-concatenation-of-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/1929-concatenation-of-array) |
| [1967-number-of-strings-that-appear-as-substrings-in-word](https://github.com/Saransh-27/DSA-JAVA/tree/master/1967-number-of-strings-that-appear-as-substrings-in-word) |
| [2148-count-elements-with-strictly-smaller-and-greater-elements](https://github.com/Saransh-27/DSA-JAVA/tree/master/2148-count-elements-with-strictly-smaller-and-greater-elements) |
## Hash Table
|  |
| ------- |
| [0001-two-sum](https://github.com/Saransh-27/DSA-JAVA/tree/master/0001-two-sum) |
| [0012-integer-to-roman](https://github.com/Saransh-27/DSA-JAVA/tree/master/0012-integer-to-roman) |
| [0013-roman-to-integer](https://github.com/Saransh-27/DSA-JAVA/tree/master/0013-roman-to-integer) |
| [0017-letter-combinations-of-a-phone-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0017-letter-combinations-of-a-phone-number) |
| [0037-sudoku-solver](https://github.com/Saransh-27/DSA-JAVA/tree/master/0037-sudoku-solver) |
| [0073-set-matrix-zeroes](https://github.com/Saransh-27/DSA-JAVA/tree/master/0073-set-matrix-zeroes) |
| [0217-contains-duplicate](https://github.com/Saransh-27/DSA-JAVA/tree/master/0217-contains-duplicate) |
| [0268-missing-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0268-missing-number) |
| [0349-intersection-of-two-arrays](https://github.com/Saransh-27/DSA-JAVA/tree/master/0349-intersection-of-two-arrays) |
| [0389-find-the-difference](https://github.com/Saransh-27/DSA-JAVA/tree/master/0389-find-the-difference) |
| [0442-find-all-duplicates-in-an-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/0442-find-all-duplicates-in-an-array) |
| [0448-find-all-numbers-disappeared-in-an-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/0448-find-all-numbers-disappeared-in-an-array) |
| [0645-set-mismatch](https://github.com/Saransh-27/DSA-JAVA/tree/master/0645-set-mismatch) |
| [1512-number-of-good-pairs](https://github.com/Saransh-27/DSA-JAVA/tree/master/1512-number-of-good-pairs) |
| [1684-count-the-number-of-consistent-strings](https://github.com/Saransh-27/DSA-JAVA/tree/master/1684-count-the-number-of-consistent-strings) |
| [1763-longest-nice-substring](https://github.com/Saransh-27/DSA-JAVA/tree/master/1763-longest-nice-substring) |
| [1832-check-if-the-sentence-is-pangram](https://github.com/Saransh-27/DSA-JAVA/tree/master/1832-check-if-the-sentence-is-pangram) |
## Bit Manipulation
|  |
| ------- |
| [0078-subsets](https://github.com/Saransh-27/DSA-JAVA/tree/master/0078-subsets) |
| [0089-gray-code](https://github.com/Saransh-27/DSA-JAVA/tree/master/0089-gray-code) |
| [0090-subsets-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0090-subsets-ii) |
| [0136-single-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0136-single-number) |
| [0137-single-number-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0137-single-number-ii) |
| [0190-reverse-bits](https://github.com/Saransh-27/DSA-JAVA/tree/master/0190-reverse-bits) |
| [0191-number-of-1-bits](https://github.com/Saransh-27/DSA-JAVA/tree/master/0191-number-of-1-bits) |
| [0231-power-of-two](https://github.com/Saransh-27/DSA-JAVA/tree/master/0231-power-of-two) |
| [0268-missing-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0268-missing-number) |
| [0287-find-the-duplicate-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0287-find-the-duplicate-number) |
| [0338-counting-bits](https://github.com/Saransh-27/DSA-JAVA/tree/master/0338-counting-bits) |
| [0342-power-of-four](https://github.com/Saransh-27/DSA-JAVA/tree/master/0342-power-of-four) |
| [0389-find-the-difference](https://github.com/Saransh-27/DSA-JAVA/tree/master/0389-find-the-difference) |
| [0461-hamming-distance](https://github.com/Saransh-27/DSA-JAVA/tree/master/0461-hamming-distance) |
| [0476-number-complement](https://github.com/Saransh-27/DSA-JAVA/tree/master/0476-number-complement) |
| [0645-set-mismatch](https://github.com/Saransh-27/DSA-JAVA/tree/master/0645-set-mismatch) |
| [0693-binary-number-with-alternating-bits](https://github.com/Saransh-27/DSA-JAVA/tree/master/0693-binary-number-with-alternating-bits) |
| [0762-prime-number-of-set-bits-in-binary-representation](https://github.com/Saransh-27/DSA-JAVA/tree/master/0762-prime-number-of-set-bits-in-binary-representation) |
| [0832-flipping-an-image](https://github.com/Saransh-27/DSA-JAVA/tree/master/0832-flipping-an-image) |
| [0868-binary-gap](https://github.com/Saransh-27/DSA-JAVA/tree/master/0868-binary-gap) |
| [0980-unique-paths-iii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0980-unique-paths-iii) |
| [1342-number-of-steps-to-reduce-a-number-to-zero](https://github.com/Saransh-27/DSA-JAVA/tree/master/1342-number-of-steps-to-reduce-a-number-to-zero) |
| [1356-sort-integers-by-the-number-of-1-bits](https://github.com/Saransh-27/DSA-JAVA/tree/master/1356-sort-integers-by-the-number-of-1-bits) |
| [1486-xor-operation-in-an-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/1486-xor-operation-in-an-array) |
| [1684-count-the-number-of-consistent-strings](https://github.com/Saransh-27/DSA-JAVA/tree/master/1684-count-the-number-of-consistent-strings) |
| [1720-decode-xored-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/1720-decode-xored-array) |
| [1763-longest-nice-substring](https://github.com/Saransh-27/DSA-JAVA/tree/master/1763-longest-nice-substring) |
| [1835-find-xor-sum-of-all-pairs-bitwise-and](https://github.com/Saransh-27/DSA-JAVA/tree/master/1835-find-xor-sum-of-all-pairs-bitwise-and) |
## Sorting
|  |
| ------- |
| [0015-3sum](https://github.com/Saransh-27/DSA-JAVA/tree/master/0015-3sum) |
| [0016-3sum-closest](https://github.com/Saransh-27/DSA-JAVA/tree/master/0016-3sum-closest) |
| [0018-4sum](https://github.com/Saransh-27/DSA-JAVA/tree/master/0018-4sum) |
| [0056-merge-intervals](https://github.com/Saransh-27/DSA-JAVA/tree/master/0056-merge-intervals) |
| [0075-sort-colors](https://github.com/Saransh-27/DSA-JAVA/tree/master/0075-sort-colors) |
| [0088-merge-sorted-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/0088-merge-sorted-array) |
| [0217-contains-duplicate](https://github.com/Saransh-27/DSA-JAVA/tree/master/0217-contains-duplicate) |
| [0268-missing-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0268-missing-number) |
| [0349-intersection-of-two-arrays](https://github.com/Saransh-27/DSA-JAVA/tree/master/0349-intersection-of-two-arrays) |
| [0389-find-the-difference](https://github.com/Saransh-27/DSA-JAVA/tree/master/0389-find-the-difference) |
| [0414-third-maximum-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0414-third-maximum-number) |
| [0442-find-all-duplicates-in-an-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/0442-find-all-duplicates-in-an-array) |
| [0455-assign-cookies](https://github.com/Saransh-27/DSA-JAVA/tree/master/0455-assign-cookies) |
| [0628-maximum-product-of-three-numbers](https://github.com/Saransh-27/DSA-JAVA/tree/master/0628-maximum-product-of-three-numbers) |
| [0645-set-mismatch](https://github.com/Saransh-27/DSA-JAVA/tree/master/0645-set-mismatch) |
| [0905-sort-array-by-parity](https://github.com/Saransh-27/DSA-JAVA/tree/master/0905-sort-array-by-parity) |
| [0922-sort-array-by-parity-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0922-sort-array-by-parity-ii) |
| [0976-largest-perimeter-triangle](https://github.com/Saransh-27/DSA-JAVA/tree/master/0976-largest-perimeter-triangle) |
| [0977-squares-of-a-sorted-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/0977-squares-of-a-sorted-array) |
| [1030-matrix-cells-in-distance-order](https://github.com/Saransh-27/DSA-JAVA/tree/master/1030-matrix-cells-in-distance-order) |
| [1051-height-checker](https://github.com/Saransh-27/DSA-JAVA/tree/master/1051-height-checker) |
| [1200-minimum-absolute-difference](https://github.com/Saransh-27/DSA-JAVA/tree/master/1200-minimum-absolute-difference) |
| [1356-sort-integers-by-the-number-of-1-bits](https://github.com/Saransh-27/DSA-JAVA/tree/master/1356-sort-integers-by-the-number-of-1-bits) |
| [1491-average-salary-excluding-the-minimum-and-maximum-salary](https://github.com/Saransh-27/DSA-JAVA/tree/master/1491-average-salary-excluding-the-minimum-and-maximum-salary) |
| [1502-can-make-arithmetic-progression-from-sequence](https://github.com/Saransh-27/DSA-JAVA/tree/master/1502-can-make-arithmetic-progression-from-sequence) |
| [1608-special-array-with-x-elements-greater-than-or-equal-x](https://github.com/Saransh-27/DSA-JAVA/tree/master/1608-special-array-with-x-elements-greater-than-or-equal-x) |
| [2148-count-elements-with-strictly-smaller-and-greater-elements](https://github.com/Saransh-27/DSA-JAVA/tree/master/2148-count-elements-with-strictly-smaller-and-greater-elements) |
## Two Pointers
|  |
| ------- |
| [0015-3sum](https://github.com/Saransh-27/DSA-JAVA/tree/master/0015-3sum) |
| [0016-3sum-closest](https://github.com/Saransh-27/DSA-JAVA/tree/master/0016-3sum-closest) |
| [0018-4sum](https://github.com/Saransh-27/DSA-JAVA/tree/master/0018-4sum) |
| [0026-remove-duplicates-from-sorted-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/0026-remove-duplicates-from-sorted-array) |
| [0027-remove-element](https://github.com/Saransh-27/DSA-JAVA/tree/master/0027-remove-element) |
| [0075-sort-colors](https://github.com/Saransh-27/DSA-JAVA/tree/master/0075-sort-colors) |
| [0088-merge-sorted-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/0088-merge-sorted-array) |
| [0125-valid-palindrome](https://github.com/Saransh-27/DSA-JAVA/tree/master/0125-valid-palindrome) |
| [0167-two-sum-ii-input-array-is-sorted](https://github.com/Saransh-27/DSA-JAVA/tree/master/0167-two-sum-ii-input-array-is-sorted) |
| [0189-rotate-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/0189-rotate-array) |
| [0287-find-the-duplicate-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0287-find-the-duplicate-number) |
| [0344-reverse-string](https://github.com/Saransh-27/DSA-JAVA/tree/master/0344-reverse-string) |
| [0349-intersection-of-two-arrays](https://github.com/Saransh-27/DSA-JAVA/tree/master/0349-intersection-of-two-arrays) |
| [0455-assign-cookies](https://github.com/Saransh-27/DSA-JAVA/tree/master/0455-assign-cookies) |
| [0556-next-greater-element-iii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0556-next-greater-element-iii) |
| [0557-reverse-words-in-a-string-iii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0557-reverse-words-in-a-string-iii) |
| [0680-valid-palindrome-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0680-valid-palindrome-ii) |
| [0777-swap-adjacent-in-lr-string](https://github.com/Saransh-27/DSA-JAVA/tree/master/0777-swap-adjacent-in-lr-string) |
| [0832-flipping-an-image](https://github.com/Saransh-27/DSA-JAVA/tree/master/0832-flipping-an-image) |
| [0905-sort-array-by-parity](https://github.com/Saransh-27/DSA-JAVA/tree/master/0905-sort-array-by-parity) |
| [0922-sort-array-by-parity-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0922-sort-array-by-parity-ii) |
| [0925-long-pressed-name](https://github.com/Saransh-27/DSA-JAVA/tree/master/0925-long-pressed-name) |
| [0977-squares-of-a-sorted-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/0977-squares-of-a-sorted-array) |
| [1023-camelcase-matching](https://github.com/Saransh-27/DSA-JAVA/tree/master/1023-camelcase-matching) |
| [1616-split-two-strings-to-make-palindrome](https://github.com/Saransh-27/DSA-JAVA/tree/master/1616-split-two-strings-to-make-palindrome) |
| [1768-merge-strings-alternately](https://github.com/Saransh-27/DSA-JAVA/tree/master/1768-merge-strings-alternately) |
| [1813-sentence-similarity-iii](https://github.com/Saransh-27/DSA-JAVA/tree/master/1813-sentence-similarity-iii) |
| [1898-maximum-number-of-removable-characters](https://github.com/Saransh-27/DSA-JAVA/tree/master/1898-maximum-number-of-removable-characters) |
| [2000-reverse-prefix-of-word](https://github.com/Saransh-27/DSA-JAVA/tree/master/2000-reverse-prefix-of-word) |
## Binary Search
|  |
| ------- |
| [0004-median-of-two-sorted-arrays](https://github.com/Saransh-27/DSA-JAVA/tree/master/0004-median-of-two-sorted-arrays) |
| [0033-search-in-rotated-sorted-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/0033-search-in-rotated-sorted-array) |
| [0069-sqrtx](https://github.com/Saransh-27/DSA-JAVA/tree/master/0069-sqrtx) |
| [0081-search-in-rotated-sorted-array-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0081-search-in-rotated-sorted-array-ii) |
| [0154-find-minimum-in-rotated-sorted-array-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0154-find-minimum-in-rotated-sorted-array-ii) |
| [0162-find-peak-element](https://github.com/Saransh-27/DSA-JAVA/tree/master/0162-find-peak-element) |
| [0167-two-sum-ii-input-array-is-sorted](https://github.com/Saransh-27/DSA-JAVA/tree/master/0167-two-sum-ii-input-array-is-sorted) |
| [0268-missing-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0268-missing-number) |
| [0278-first-bad-version](https://github.com/Saransh-27/DSA-JAVA/tree/master/0278-first-bad-version) |
| [0287-find-the-duplicate-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0287-find-the-duplicate-number) |
| [0349-intersection-of-two-arrays](https://github.com/Saransh-27/DSA-JAVA/tree/master/0349-intersection-of-two-arrays) |
| [0367-valid-perfect-square](https://github.com/Saransh-27/DSA-JAVA/tree/master/0367-valid-perfect-square) |
| [0374-guess-number-higher-or-lower](https://github.com/Saransh-27/DSA-JAVA/tree/master/0374-guess-number-higher-or-lower) |
| [0540-single-element-in-a-sorted-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/0540-single-element-in-a-sorted-array) |
| [0704-binary-search](https://github.com/Saransh-27/DSA-JAVA/tree/master/0704-binary-search) |
| [0754-reach-a-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0754-reach-a-number) |
| [0852-peak-index-in-a-mountain-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/0852-peak-index-in-a-mountain-array) |
| [0875-koko-eating-bananas](https://github.com/Saransh-27/DSA-JAVA/tree/master/0875-koko-eating-bananas) |
| [1011-capacity-to-ship-packages-within-d-days](https://github.com/Saransh-27/DSA-JAVA/tree/master/1011-capacity-to-ship-packages-within-d-days) |
| [1095-find-in-mountain-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/1095-find-in-mountain-array) |
| [1351-count-negative-numbers-in-a-sorted-matrix](https://github.com/Saransh-27/DSA-JAVA/tree/master/1351-count-negative-numbers-in-a-sorted-matrix) |
| [1539-kth-missing-positive-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/1539-kth-missing-positive-number) |
| [1608-special-array-with-x-elements-greater-than-or-equal-x](https://github.com/Saransh-27/DSA-JAVA/tree/master/1608-special-array-with-x-elements-greater-than-or-equal-x) |
| [1898-maximum-number-of-removable-characters](https://github.com/Saransh-27/DSA-JAVA/tree/master/1898-maximum-number-of-removable-characters) |
| [1901-find-a-peak-element-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/1901-find-a-peak-element-ii) |
## Pigeonhole Principle
|  |
| ------- |
| [0287-find-the-duplicate-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0287-find-the-duplicate-number) |
## Floyd's Cycle Finding Algorithm
|  |
| ------- |
| [0287-find-the-duplicate-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0287-find-the-duplicate-number) |
## Math
|  |
| ------- |
| [0009-palindrome-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0009-palindrome-number) |
| [0012-integer-to-roman](https://github.com/Saransh-27/DSA-JAVA/tree/master/0012-integer-to-roman) |
| [0013-roman-to-integer](https://github.com/Saransh-27/DSA-JAVA/tree/master/0013-roman-to-integer) |
| [0050-powx-n](https://github.com/Saransh-27/DSA-JAVA/tree/master/0050-powx-n) |
| [0062-unique-paths](https://github.com/Saransh-27/DSA-JAVA/tree/master/0062-unique-paths) |
| [0066-plus-one](https://github.com/Saransh-27/DSA-JAVA/tree/master/0066-plus-one) |
| [0069-sqrtx](https://github.com/Saransh-27/DSA-JAVA/tree/master/0069-sqrtx) |
| [0089-gray-code](https://github.com/Saransh-27/DSA-JAVA/tree/master/0089-gray-code) |
| [0168-excel-sheet-column-title](https://github.com/Saransh-27/DSA-JAVA/tree/master/0168-excel-sheet-column-title) |
| [0171-excel-sheet-column-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0171-excel-sheet-column-number) |
| [0189-rotate-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/0189-rotate-array) |
| [0231-power-of-two](https://github.com/Saransh-27/DSA-JAVA/tree/master/0231-power-of-two) |
| [0268-missing-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0268-missing-number) |
| [0279-perfect-squares](https://github.com/Saransh-27/DSA-JAVA/tree/master/0279-perfect-squares) |
| [0326-power-of-three](https://github.com/Saransh-27/DSA-JAVA/tree/master/0326-power-of-three) |
| [0342-power-of-four](https://github.com/Saransh-27/DSA-JAVA/tree/master/0342-power-of-four) |
| [0343-integer-break](https://github.com/Saransh-27/DSA-JAVA/tree/master/0343-integer-break) |
| [0367-valid-perfect-square](https://github.com/Saransh-27/DSA-JAVA/tree/master/0367-valid-perfect-square) |
| [0509-fibonacci-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0509-fibonacci-number) |
| [0556-next-greater-element-iii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0556-next-greater-element-iii) |
| [0628-maximum-product-of-three-numbers](https://github.com/Saransh-27/DSA-JAVA/tree/master/0628-maximum-product-of-three-numbers) |
| [0728-self-dividing-numbers](https://github.com/Saransh-27/DSA-JAVA/tree/master/0728-self-dividing-numbers) |
| [0754-reach-a-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0754-reach-a-number) |
| [0762-prime-number-of-set-bits-in-binary-representation](https://github.com/Saransh-27/DSA-JAVA/tree/master/0762-prime-number-of-set-bits-in-binary-representation) |
| [0976-largest-perimeter-triangle](https://github.com/Saransh-27/DSA-JAVA/tree/master/0976-largest-perimeter-triangle) |
| [0989-add-to-array-form-of-integer](https://github.com/Saransh-27/DSA-JAVA/tree/master/0989-add-to-array-form-of-integer) |
| [1030-matrix-cells-in-distance-order](https://github.com/Saransh-27/DSA-JAVA/tree/master/1030-matrix-cells-in-distance-order) |
| [1217-minimum-cost-to-move-chips-to-the-same-position](https://github.com/Saransh-27/DSA-JAVA/tree/master/1217-minimum-cost-to-move-chips-to-the-same-position) |
| [1252-cells-with-odd-values-in-a-matrix](https://github.com/Saransh-27/DSA-JAVA/tree/master/1252-cells-with-odd-values-in-a-matrix) |
| [1295-find-numbers-with-even-number-of-digits](https://github.com/Saransh-27/DSA-JAVA/tree/master/1295-find-numbers-with-even-number-of-digits) |
| [1342-number-of-steps-to-reduce-a-number-to-zero](https://github.com/Saransh-27/DSA-JAVA/tree/master/1342-number-of-steps-to-reduce-a-number-to-zero) |
| [1486-xor-operation-in-an-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/1486-xor-operation-in-an-array) |
| [1492-the-kth-factor-of-n](https://github.com/Saransh-27/DSA-JAVA/tree/master/1492-the-kth-factor-of-n) |
| [1512-number-of-good-pairs](https://github.com/Saransh-27/DSA-JAVA/tree/master/1512-number-of-good-pairs) |
| [1513-number-of-substrings-with-only-1s](https://github.com/Saransh-27/DSA-JAVA/tree/master/1513-number-of-substrings-with-only-1s) |
| [1759-count-number-of-homogenous-substrings](https://github.com/Saransh-27/DSA-JAVA/tree/master/1759-count-number-of-homogenous-substrings) |
| [1835-find-xor-sum-of-all-pairs-bitwise-and](https://github.com/Saransh-27/DSA-JAVA/tree/master/1835-find-xor-sum-of-all-pairs-bitwise-and) |
## Interactive
|  |
| ------- |
| [0278-first-bad-version](https://github.com/Saransh-27/DSA-JAVA/tree/master/0278-first-bad-version) |
| [0374-guess-number-higher-or-lower](https://github.com/Saransh-27/DSA-JAVA/tree/master/0374-guess-number-higher-or-lower) |
| [1095-find-in-mountain-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/1095-find-in-mountain-array) |
## Ternary Search
|  |
| ------- |
| [0852-peak-index-in-a-mountain-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/0852-peak-index-in-a-mountain-array) |
| [1095-find-in-mountain-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/1095-find-in-mountain-array) |
## Counting
|  |
| ------- |
| [1356-sort-integers-by-the-number-of-1-bits](https://github.com/Saransh-27/DSA-JAVA/tree/master/1356-sort-integers-by-the-number-of-1-bits) |
| [1512-number-of-good-pairs](https://github.com/Saransh-27/DSA-JAVA/tree/master/1512-number-of-good-pairs) |
| [1684-count-the-number-of-consistent-strings](https://github.com/Saransh-27/DSA-JAVA/tree/master/1684-count-the-number-of-consistent-strings) |
| [1704-determine-if-string-halves-are-alike](https://github.com/Saransh-27/DSA-JAVA/tree/master/1704-determine-if-string-halves-are-alike) |
| [2148-count-elements-with-strictly-smaller-and-greater-elements](https://github.com/Saransh-27/DSA-JAVA/tree/master/2148-count-elements-with-strictly-smaller-and-greater-elements) |
## Simulation
|  |
| ------- |
| [0059-spiral-matrix-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0059-spiral-matrix-ii) |
| [0566-reshape-the-matrix](https://github.com/Saransh-27/DSA-JAVA/tree/master/0566-reshape-the-matrix) |
| [0657-robot-return-to-origin](https://github.com/Saransh-27/DSA-JAVA/tree/master/0657-robot-return-to-origin) |
| [0832-flipping-an-image](https://github.com/Saransh-27/DSA-JAVA/tree/master/0832-flipping-an-image) |
| [0867-transpose-matrix](https://github.com/Saransh-27/DSA-JAVA/tree/master/0867-transpose-matrix) |
| [1252-cells-with-odd-values-in-a-matrix](https://github.com/Saransh-27/DSA-JAVA/tree/master/1252-cells-with-odd-values-in-a-matrix) |
| [1324-print-words-vertically](https://github.com/Saransh-27/DSA-JAVA/tree/master/1324-print-words-vertically) |
| [1389-create-target-array-in-the-given-order](https://github.com/Saransh-27/DSA-JAVA/tree/master/1389-create-target-array-in-the-given-order) |
| [1920-build-array-from-permutation](https://github.com/Saransh-27/DSA-JAVA/tree/master/1920-build-array-from-permutation) |
| [1929-concatenation-of-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/1929-concatenation-of-array) |
## Prefix Sum
|  |
| ------- |
| [0238-product-of-array-except-self](https://github.com/Saransh-27/DSA-JAVA/tree/master/0238-product-of-array-except-self) |
| [0848-shifting-letters](https://github.com/Saransh-27/DSA-JAVA/tree/master/0848-shifting-letters) |
| [1480-running-sum-of-1d-array](https://github.com/Saransh-27/DSA-JAVA/tree/master/1480-running-sum-of-1d-array) |
| [1732-find-the-highest-altitude](https://github.com/Saransh-27/DSA-JAVA/tree/master/1732-find-the-highest-altitude) |
| [1871-jump-game-vii](https://github.com/Saransh-27/DSA-JAVA/tree/master/1871-jump-game-vii) |
## Matrix
|  |
| ------- |
| [0037-sudoku-solver](https://github.com/Saransh-27/DSA-JAVA/tree/master/0037-sudoku-solver) |
| [0059-spiral-matrix-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0059-spiral-matrix-ii) |
| [0063-unique-paths-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0063-unique-paths-ii) |
| [0073-set-matrix-zeroes](https://github.com/Saransh-27/DSA-JAVA/tree/master/0073-set-matrix-zeroes) |
| [0079-word-search](https://github.com/Saransh-27/DSA-JAVA/tree/master/0079-word-search) |
| [0566-reshape-the-matrix](https://github.com/Saransh-27/DSA-JAVA/tree/master/0566-reshape-the-matrix) |
| [0832-flipping-an-image](https://github.com/Saransh-27/DSA-JAVA/tree/master/0832-flipping-an-image) |
| [0867-transpose-matrix](https://github.com/Saransh-27/DSA-JAVA/tree/master/0867-transpose-matrix) |
| [0980-unique-paths-iii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0980-unique-paths-iii) |
| [1030-matrix-cells-in-distance-order](https://github.com/Saransh-27/DSA-JAVA/tree/master/1030-matrix-cells-in-distance-order) |
| [1351-count-negative-numbers-in-a-sorted-matrix](https://github.com/Saransh-27/DSA-JAVA/tree/master/1351-count-negative-numbers-in-a-sorted-matrix) |
| [1380-lucky-numbers-in-a-matrix](https://github.com/Saransh-27/DSA-JAVA/tree/master/1380-lucky-numbers-in-a-matrix) |
| [1572-matrix-diagonal-sum](https://github.com/Saransh-27/DSA-JAVA/tree/master/1572-matrix-diagonal-sum) |
| [1672-richest-customer-wealth](https://github.com/Saransh-27/DSA-JAVA/tree/master/1672-richest-customer-wealth) |
| [1886-determine-whether-matrix-can-be-obtained-by-rotation](https://github.com/Saransh-27/DSA-JAVA/tree/master/1886-determine-whether-matrix-can-be-obtained-by-rotation) |
| [1901-find-a-peak-element-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/1901-find-a-peak-element-ii) |
## String
|  |
| ------- |
| [0012-integer-to-roman](https://github.com/Saransh-27/DSA-JAVA/tree/master/0012-integer-to-roman) |
| [0013-roman-to-integer](https://github.com/Saransh-27/DSA-JAVA/tree/master/0013-roman-to-integer) |
| [0014-longest-common-prefix](https://github.com/Saransh-27/DSA-JAVA/tree/master/0014-longest-common-prefix) |
| [0017-letter-combinations-of-a-phone-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0017-letter-combinations-of-a-phone-number) |
| [0058-length-of-last-word](https://github.com/Saransh-27/DSA-JAVA/tree/master/0058-length-of-last-word) |
| [0079-word-search](https://github.com/Saransh-27/DSA-JAVA/tree/master/0079-word-search) |
| [0125-valid-palindrome](https://github.com/Saransh-27/DSA-JAVA/tree/master/0125-valid-palindrome) |
| [0168-excel-sheet-column-title](https://github.com/Saransh-27/DSA-JAVA/tree/master/0168-excel-sheet-column-title) |
| [0171-excel-sheet-column-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0171-excel-sheet-column-number) |
| [0344-reverse-string](https://github.com/Saransh-27/DSA-JAVA/tree/master/0344-reverse-string) |
| [0389-find-the-difference](https://github.com/Saransh-27/DSA-JAVA/tree/master/0389-find-the-difference) |
| [0556-next-greater-element-iii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0556-next-greater-element-iii) |
| [0557-reverse-words-in-a-string-iii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0557-reverse-words-in-a-string-iii) |
| [0657-robot-return-to-origin](https://github.com/Saransh-27/DSA-JAVA/tree/master/0657-robot-return-to-origin) |
| [0680-valid-palindrome-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0680-valid-palindrome-ii) |
| [0777-swap-adjacent-in-lr-string](https://github.com/Saransh-27/DSA-JAVA/tree/master/0777-swap-adjacent-in-lr-string) |
| [0848-shifting-letters](https://github.com/Saransh-27/DSA-JAVA/tree/master/0848-shifting-letters) |
| [0925-long-pressed-name](https://github.com/Saransh-27/DSA-JAVA/tree/master/0925-long-pressed-name) |
| [1023-camelcase-matching](https://github.com/Saransh-27/DSA-JAVA/tree/master/1023-camelcase-matching) |
| [1108-defanging-an-ip-address](https://github.com/Saransh-27/DSA-JAVA/tree/master/1108-defanging-an-ip-address) |
| [1309-decrypt-string-from-alphabet-to-integer-mapping](https://github.com/Saransh-27/DSA-JAVA/tree/master/1309-decrypt-string-from-alphabet-to-integer-mapping) |
| [1324-print-words-vertically](https://github.com/Saransh-27/DSA-JAVA/tree/master/1324-print-words-vertically) |
| [1513-number-of-substrings-with-only-1s](https://github.com/Saransh-27/DSA-JAVA/tree/master/1513-number-of-substrings-with-only-1s) |
| [1528-shuffle-string](https://github.com/Saransh-27/DSA-JAVA/tree/master/1528-shuffle-string) |
| [1616-split-two-strings-to-make-palindrome](https://github.com/Saransh-27/DSA-JAVA/tree/master/1616-split-two-strings-to-make-palindrome) |
| [1668-maximum-repeating-substring](https://github.com/Saransh-27/DSA-JAVA/tree/master/1668-maximum-repeating-substring) |
| [1678-goal-parser-interpretation](https://github.com/Saransh-27/DSA-JAVA/tree/master/1678-goal-parser-interpretation) |
| [1684-count-the-number-of-consistent-strings](https://github.com/Saransh-27/DSA-JAVA/tree/master/1684-count-the-number-of-consistent-strings) |
| [1704-determine-if-string-halves-are-alike](https://github.com/Saransh-27/DSA-JAVA/tree/master/1704-determine-if-string-halves-are-alike) |
| [1759-count-number-of-homogenous-substrings](https://github.com/Saransh-27/DSA-JAVA/tree/master/1759-count-number-of-homogenous-substrings) |
| [1763-longest-nice-substring](https://github.com/Saransh-27/DSA-JAVA/tree/master/1763-longest-nice-substring) |
| [1768-merge-strings-alternately](https://github.com/Saransh-27/DSA-JAVA/tree/master/1768-merge-strings-alternately) |
| [1773-count-items-matching-a-rule](https://github.com/Saransh-27/DSA-JAVA/tree/master/1773-count-items-matching-a-rule) |
| [1784-check-if-binary-string-has-at-most-one-segment-of-ones](https://github.com/Saransh-27/DSA-JAVA/tree/master/1784-check-if-binary-string-has-at-most-one-segment-of-ones) |
| [1813-sentence-similarity-iii](https://github.com/Saransh-27/DSA-JAVA/tree/master/1813-sentence-similarity-iii) |
| [1832-check-if-the-sentence-is-pangram](https://github.com/Saransh-27/DSA-JAVA/tree/master/1832-check-if-the-sentence-is-pangram) |
| [1871-jump-game-vii](https://github.com/Saransh-27/DSA-JAVA/tree/master/1871-jump-game-vii) |
| [1898-maximum-number-of-removable-characters](https://github.com/Saransh-27/DSA-JAVA/tree/master/1898-maximum-number-of-removable-characters) |
| [1967-number-of-strings-that-appear-as-substrings-in-word](https://github.com/Saransh-27/DSA-JAVA/tree/master/1967-number-of-strings-that-appear-as-substrings-in-word) |
| [2000-reverse-prefix-of-word](https://github.com/Saransh-27/DSA-JAVA/tree/master/2000-reverse-prefix-of-word) |
## Divide and Conquer
|  |
| ------- |
| [0004-median-of-two-sorted-arrays](https://github.com/Saransh-27/DSA-JAVA/tree/master/0004-median-of-two-sorted-arrays) |
| [0053-maximum-subarray](https://github.com/Saransh-27/DSA-JAVA/tree/master/0053-maximum-subarray) |
| [0190-reverse-bits](https://github.com/Saransh-27/DSA-JAVA/tree/master/0190-reverse-bits) |
| [0191-number-of-1-bits](https://github.com/Saransh-27/DSA-JAVA/tree/master/0191-number-of-1-bits) |
| [1763-longest-nice-substring](https://github.com/Saransh-27/DSA-JAVA/tree/master/1763-longest-nice-substring) |
## Dynamic Programming
|  |
| ------- |
| [0053-maximum-subarray](https://github.com/Saransh-27/DSA-JAVA/tree/master/0053-maximum-subarray) |
| [0062-unique-paths](https://github.com/Saransh-27/DSA-JAVA/tree/master/0062-unique-paths) |
| [0063-unique-paths-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0063-unique-paths-ii) |
| [0198-house-robber](https://github.com/Saransh-27/DSA-JAVA/tree/master/0198-house-robber) |
| [0213-house-robber-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0213-house-robber-ii) |
| [0279-perfect-squares](https://github.com/Saransh-27/DSA-JAVA/tree/master/0279-perfect-squares) |
| [0338-counting-bits](https://github.com/Saransh-27/DSA-JAVA/tree/master/0338-counting-bits) |
| [0343-integer-break](https://github.com/Saransh-27/DSA-JAVA/tree/master/0343-integer-break) |
| [0509-fibonacci-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0509-fibonacci-number) |
| [1668-maximum-repeating-substring](https://github.com/Saransh-27/DSA-JAVA/tree/master/1668-maximum-repeating-substring) |
| [1871-jump-game-vii](https://github.com/Saransh-27/DSA-JAVA/tree/master/1871-jump-game-vii) |
## Quicksort
|  |
| ------- |
| [0056-merge-intervals](https://github.com/Saransh-27/DSA-JAVA/tree/master/0056-merge-intervals) |
| [0075-sort-colors](https://github.com/Saransh-27/DSA-JAVA/tree/master/0075-sort-colors) |
| [0455-assign-cookies](https://github.com/Saransh-27/DSA-JAVA/tree/master/0455-assign-cookies) |
| [0976-largest-perimeter-triangle](https://github.com/Saransh-27/DSA-JAVA/tree/master/0976-largest-perimeter-triangle) |
## Bubble Sort
|  |
| ------- |
| [0075-sort-colors](https://github.com/Saransh-27/DSA-JAVA/tree/master/0075-sort-colors) |
| [1051-height-checker](https://github.com/Saransh-27/DSA-JAVA/tree/master/1051-height-checker) |
## Greedy
|  |
| ------- |
| [0455-assign-cookies](https://github.com/Saransh-27/DSA-JAVA/tree/master/0455-assign-cookies) |
| [0680-valid-palindrome-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0680-valid-palindrome-ii) |
| [0976-largest-perimeter-triangle](https://github.com/Saransh-27/DSA-JAVA/tree/master/0976-largest-perimeter-triangle) |
| [1217-minimum-cost-to-move-chips-to-the-same-position](https://github.com/Saransh-27/DSA-JAVA/tree/master/1217-minimum-cost-to-move-chips-to-the-same-position) |
## Counting Sort
|  |
| ------- |
| [1051-height-checker](https://github.com/Saransh-27/DSA-JAVA/tree/master/1051-height-checker) |
## Geometry
|  |
| ------- |
| [1030-matrix-cells-in-distance-order](https://github.com/Saransh-27/DSA-JAVA/tree/master/1030-matrix-cells-in-distance-order) |
## Polygons
|  |
| ------- |
| [0976-largest-perimeter-triangle](https://github.com/Saransh-27/DSA-JAVA/tree/master/0976-largest-perimeter-triangle) |
## Sliding Window
|  |
| ------- |
| [1763-longest-nice-substring](https://github.com/Saransh-27/DSA-JAVA/tree/master/1763-longest-nice-substring) |
| [1871-jump-game-vii](https://github.com/Saransh-27/DSA-JAVA/tree/master/1871-jump-game-vii) |
## Stack
|  |
| ------- |
| [2000-reverse-prefix-of-word](https://github.com/Saransh-27/DSA-JAVA/tree/master/2000-reverse-prefix-of-word) |
## String Matching
|  |
| ------- |
| [1023-camelcase-matching](https://github.com/Saransh-27/DSA-JAVA/tree/master/1023-camelcase-matching) |
| [1668-maximum-repeating-substring](https://github.com/Saransh-27/DSA-JAVA/tree/master/1668-maximum-repeating-substring) |
## Trie
|  |
| ------- |
| [0014-longest-common-prefix](https://github.com/Saransh-27/DSA-JAVA/tree/master/0014-longest-common-prefix) |
| [1023-camelcase-matching](https://github.com/Saransh-27/DSA-JAVA/tree/master/1023-camelcase-matching) |
## Recursion
|  |
| ------- |
| [0050-powx-n](https://github.com/Saransh-27/DSA-JAVA/tree/master/0050-powx-n) |
| [0231-power-of-two](https://github.com/Saransh-27/DSA-JAVA/tree/master/0231-power-of-two) |
| [0326-power-of-three](https://github.com/Saransh-27/DSA-JAVA/tree/master/0326-power-of-three) |
| [0342-power-of-four](https://github.com/Saransh-27/DSA-JAVA/tree/master/0342-power-of-four) |
| [0509-fibonacci-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0509-fibonacci-number) |
## Memoization
|  |
| ------- |
| [0509-fibonacci-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0509-fibonacci-number) |
## Backtracking
|  |
| ------- |
| [0017-letter-combinations-of-a-phone-number](https://github.com/Saransh-27/DSA-JAVA/tree/master/0017-letter-combinations-of-a-phone-number) |
| [0037-sudoku-solver](https://github.com/Saransh-27/DSA-JAVA/tree/master/0037-sudoku-solver) |
| [0039-combination-sum](https://github.com/Saransh-27/DSA-JAVA/tree/master/0039-combination-sum) |
| [0040-combination-sum-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0040-combination-sum-ii) |
| [0051-n-queens](https://github.com/Saransh-27/DSA-JAVA/tree/master/0051-n-queens) |
| [0052-n-queens-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0052-n-queens-ii) |
| [0078-subsets](https://github.com/Saransh-27/DSA-JAVA/tree/master/0078-subsets) |
| [0079-word-search](https://github.com/Saransh-27/DSA-JAVA/tree/master/0079-word-search) |
| [0089-gray-code](https://github.com/Saransh-27/DSA-JAVA/tree/master/0089-gray-code) |
| [0090-subsets-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0090-subsets-ii) |
| [0216-combination-sum-iii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0216-combination-sum-iii) |
| [0980-unique-paths-iii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0980-unique-paths-iii) |
## Primality Test
|  |
| ------- |
| [0762-prime-number-of-set-bits-in-binary-representation](https://github.com/Saransh-27/DSA-JAVA/tree/master/0762-prime-number-of-set-bits-in-binary-representation) |
## Newton's Method
|  |
| ------- |
| [0069-sqrtx](https://github.com/Saransh-27/DSA-JAVA/tree/master/0069-sqrtx) |
## Combinatorics
|  |
| ------- |
| [0062-unique-paths](https://github.com/Saransh-27/DSA-JAVA/tree/master/0062-unique-paths) |
## Number Theory
|  |
| ------- |
| [1492-the-kth-factor-of-n](https://github.com/Saransh-27/DSA-JAVA/tree/master/1492-the-kth-factor-of-n) |
## Prime Factorization
|  |
| ------- |
| [1492-the-kth-factor-of-n](https://github.com/Saransh-27/DSA-JAVA/tree/master/1492-the-kth-factor-of-n) |
## Depth-First Search
|  |
| ------- |
| [0079-word-search](https://github.com/Saransh-27/DSA-JAVA/tree/master/0079-word-search) |
## Algorithm X
|  |
| ------- |
| [0037-sudoku-solver](https://github.com/Saransh-27/DSA-JAVA/tree/master/0037-sudoku-solver) |
| [0051-n-queens](https://github.com/Saransh-27/DSA-JAVA/tree/master/0051-n-queens) |
| [0052-n-queens-ii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0052-n-queens-ii) |
## Dancing Links
|  |
| ------- |
| [0037-sudoku-solver](https://github.com/Saransh-27/DSA-JAVA/tree/master/0037-sudoku-solver) |
## Hamiltonian Path
|  |
| ------- |
| [0980-unique-paths-iii](https://github.com/Saransh-27/DSA-JAVA/tree/master/0980-unique-paths-iii) |
## Breadth-First Search
|  |
| ------- |
| [0279-perfect-squares](https://github.com/Saransh-27/DSA-JAVA/tree/master/0279-perfect-squares) |
## Knapsack Problem
|  |
| ------- |
| [0279-perfect-squares](https://github.com/Saransh-27/DSA-JAVA/tree/master/0279-perfect-squares) |
## Complete Knapsack
|  |
| ------- |
| [0279-perfect-squares](https://github.com/Saransh-27/DSA-JAVA/tree/master/0279-perfect-squares) |
<!---LeetCode Topics End-->