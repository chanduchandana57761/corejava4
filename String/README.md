# MTIET Mock Drive IC — Set 1: Java Programming

Ten standalone Java solutions for the written test. Each file contains its own `main` method and reads input from standard input. The programs print the requested result without prompts.

## Compile and run

Open a terminal in this folder, then compile an individual program:

```text
javac ReverseNumber.java
java ReverseNumber
```

Replace `ReverseNumber` with the class name you want to run. You can compile all files together with `javac *.java`.

## Input formats

- `ReverseNumber`, `PalindromeNumber`, `ArmstrongNumber`, `LongestUniqueSubstring`: one number or one full line of text.
- `PrimeNumbers`: two integers, lower bound and upper bound (whitespace separated).
- `SecondLargest`, `RemoveDuplicates`: array length followed by that many integers.
- `CharacterFrequency`: one full line; spaces are counted as characters.
- `AnagramStrings`: first string on one line and second string on the next. Whitespace and letter case are ignored.
- `SubarrayGivenSum`: array length, array integers, then target. The input array must contain positive integers.

`SecondLargest` prints a message when fewer than two distinct values exist. `SubarrayGivenSum` prints a message when no matching subarray exists. Duplicate removal preserves the first occurrence and does not use a collection.
