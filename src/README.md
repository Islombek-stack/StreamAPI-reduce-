# Day 23 - Stream API: reduce()

In this lesson we learn how to use the reduce() method to combine elements of a stream into a single result.

## Topics
- reduce(identity, accumulator)
- Sum of elements
- Product of elements
- Finding max value

## Examples

### 1. Sum
```java
int sum = numbers.stream().reduce(0, Integer::sum);
