# Cognifyz Technologies – Software Development Internship

## Level 1 – Task 2: Number Pattern Generator

### 1. Project overview
A Java console application that lets the user select and print one of four number patterns.

### 2. Objective
Generate and print simple number patterns using loops to control the structure of each pattern.

### 3. Available patterns
1. Number Triangle
2. Inverted Number Triangle
3. Number Pyramid
4. Repeated Number Pattern

### 4. Technologies and Java concepts
- Java
- `Scanner` for console input
- `for` loops and nested loops
- `switch` statement for pattern selection
- `if` statement for row-range validation
- `System.out.print()` and `System.out.println()` for formatting

### 5. How to run
1. Open the project in IntelliJ IDEA.
2. Open `NumberPatternGenerator.java`.
3. Run the `main` method.
4. Enter a pattern choice from 1 to 4.
5. Enter a row count from 1 to 9.
6. View the generated pattern in the Run console.

### 6. Expected patterns for 5 rows

#### Pattern 1 – Number Triangle
```text
1
12
123
1234
12345
```

#### Pattern 2 – Inverted Number Triangle
```text
12345
1234
123
12
1
```

#### Pattern 3 – Number Pyramid
```text
    1
   121
  12321
 1234321
123454321
```

#### Pattern 4 – Repeated Number Pattern
```text
1
22
333
4444
55555
```

### 7. Testing checklist
Mark each item only after running it:
- [ ] Select pattern 1 with 5 rows; verify the number triangle.
- [ ] Select pattern 2 with 5 rows; verify the inverted triangle.
- [ ] Select pattern 3 with 5 rows; verify the centered number pyramid.
- [ ] Select pattern 4 with 5 rows; verify repeated numbers per row.
- [ ] Enter row count `1`; verify a single-row pattern.
- [ ] Enter row count `9`; verify the maximum accepted row count.
- [ ] Enter row count `0`; verify the range-validation message.
- [ ] Enter row count `10`; verify the range-validation message.
- [ ] Enter an invalid pattern choice such as `5`; verify the invalid-choice message.

### 8. Conclusion
This project demonstrates how `for` loops, nested loops, selection statements, and console output formatting can be used to generate different number patterns.

**Internship:** Cognifyz Technologies  
**Domain:** Software Development  
**Level:** Level 1 – Beginner  
**Task:** Task 2 – Generate and print simple number patterns  
**Language:** Java
