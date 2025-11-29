# LeetCode Preparation

This repository is dedicated to preparing for LeetCode algorithm problems, with a focus on questions asked by specific companies in recent months.

## Structure

The repository is organized by company. Each company has its own directory under `src/main/java/com/leetcode` and `src/test/java/com/leetcode`.

-   **`src/main/java/com/leetcode/{company}`**: Contains the solutions to the problems.
-   **`src/test/java/com/leetcode/{company}`**: Contains the unit tests for the solutions.

## How to Add a New Problem

1.  **Create a new Java file for the solution:**
    -   The file should be named after the problem (e.g., `TwoSum.java`).
    -   Place it in the appropriate company's directory under `src/main/java/com/leetcode`.
2.  **Create a corresponding test file:**
    -   The test file should be named after the problem with a `Test` suffix (e.g., `TwoSumTest.java`).
    -   Place it in the appropriate company's directory under `src/test/java/com/leetcode`.
    -   Add unit tests to verify the solution.

## How to Build and Run Tests

This project uses Maven. You can use the following commands to build the project and run the tests:

-   **Build the project:**
    ```bash
    mvn clean install
    ```
-   **Run the tests:**
    ```bash
    mvn test
    ```
