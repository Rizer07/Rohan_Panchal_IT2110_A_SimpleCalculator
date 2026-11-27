# Simple Calculator (Java Swing)

**Student:** Rohan Panchal
**Roll No.:** IT2110
**Division:** A
**Topic:** Simple Calculator

## Description

A desktop calculator built with Java Swing. The user enters two numbers, selects an operator, and clicks **Calculate** to see the result. Every calculation is saved in a history table. The program validates the input and prevents division by zero.

## Features

- Addition (+), subtraction (-), multiplication (*), division (/), and remainder (%)
- Read-only result field
- History table of all calculations
- Input validation:
  - Both numbers are required
  - Inputs must be valid numbers
  - Division or remainder by zero is blocked
- **Clear** button to reset the form

## Files

| File | Description |
|------|-------------|
| `SimpleCalculator.java` | Java Swing source code |
| `Rohan_Panchal_SimpleCalculator.docx` | Practical file (aim, theory, algorithm, source code, output, conclusion) |
| `Rohan_Panchal_SimpleCalculator_CMD_Output.docx` | Command Prompt and GUI output screenshot |
| `SimpleCalculator_Output.png` | Output image of the calculator window |

## Requirements

- Java JDK 8 or later

## How to Run

1. Open a terminal (Command Prompt on Windows) in the folder containing `SimpleCalculator.java`.
2. Compile the program:

   ```
   javac SimpleCalculator.java
   ```

3. Run the program:

   ```
   java SimpleCalculator
   ```

## Usage

1. Type the first number in **First Number**.
2. Choose an operator from the **Operator** dropdown.
3. Type the second number in **Second Number**.
4. Click **Calculate**. The result appears in **Result** and is added to the history table.
5. Click **Clear** to start a new calculation.

## Sample Calculations

| Expression | Result |
|------------|--------|
| 12 + 8 | 20 |
| 25 * 4 | 100 |
| 10 / 4 | 2.5 |
| 17 % 5 | 2 |
| 45 / 9 | 5 |
