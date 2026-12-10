# Java DSA Practice

A collection of 170 Java source files for practicing programming fundamentals, data structures, and algorithms. The exercises are grouped by topic and include both runnable examples and method-based solutions.

## Start here

| Exercise | What it demonstrates |
| --- | --- |
| [Binary search](binary-search/binary_search.java) | Searching a sorted array by narrowing the range around its midpoint |
| [Merge sort](sorting/merge-sort/by_recursion.java) | Recursively dividing an array, then merging sorted halves |
| [Matrix transpose](matrices/transpose.java) | Working with row and column indices in a two-dimensional array |
| [Singly linked list](linked-lists/singly-linked/LinkedListDSA.java) | Implementing insertion, deletion, and traversal with node references |
| [Balanced parentheses](recursion/generate_parantheses.java) | Building valid strings recursively using counts of open and closed parentheses |

## Browse by topic

- [Arrays](arrays), [matrices](matrices), and [strings](strings)
- [Binary search](binary-search), [sorting](sorting), and [recursion](recursion)
- [Singly and doubly linked lists](linked-lists)
- [Java basics](java-basics) and [object-oriented Java](object-oriented-java)
- [Additional practice problems](practice-problems)

## Compile and run an example

From the repository root, use a JDK with `javac` and `java` on your path. This example prints `Found at index 10`.

```sh
javac -d out binary-search/binary_search.java
java -cp out binary_search
```

The examples use Java's default package. Compile one exercise at a time into a fresh output folder because some exercises reuse class names. Exercises that use `Scanner` expect input in the terminal. Files without a `main` method can be called from a driver or a test harness.

Some singly linked-list exercises share types. Compile `DisplayList.java` together with `LinkedListDSA.java` for `Node`. For an exercise that uses `ListNode`, such as `Merge_Sorted_lists.java`, compile it with `SwapNodes.java` from the same folder.

## Verification

All 170 source files compiled with JDK 23. Of those, 161 compiled individually and nine linked-list files compiled with the companion sources described above. The binary search and merge sort demos were also run with their built-in inputs. Compilation alone does not check an exercise's correctness for every input.
