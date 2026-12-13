# MTIET Mock Drive IC — Set 4: Java Programming

Ten standalone Java solutions. Each file has its own `main` method. Compile and run one program from this folder, for example:

```text
javac DecimalToBinary.java
java DecimalToBinary
```

Replace the class name with the program to run. Inputs are whitespace-separated unless a full line is specified.

## Input formats

- `DecimalToBinary`: one decimal integer.
- `PowerOfNumber`: base `X`, then integer exponent `N`. Negative exponents produce a decimal result.
- `Sort012`, `NextGreaterElement`, `TrappingRainWater`, `LongestIncreasingSubsequence`: array length followed by the array values. `Sort012` accepts only 0, 1, and 2.
- `SpiralMatrix`: row count, column count, then matrix values row by row.
- `GroupAnagrams`: number of words followed by that many whitespace-separated strings.
- `WordBreak`: input string, dictionary size, then dictionary words.
- `MinimumCoins`: number of denominations, the coin values, then the target amount. Denominations should be positive integers.

All results are printed to standard output. Word break prints `true` or `false`; minimum coins prints `-1` when the amount cannot be formed.
