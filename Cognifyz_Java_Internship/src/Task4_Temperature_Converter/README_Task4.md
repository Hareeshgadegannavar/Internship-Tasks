# Task 4: Temperature Converter

## 1. Project Overview

The Temperature Converter is a Java console-based application that converts temperatures between Celsius and Fahrenheit.

Users can select the conversion direction, enter a temperature, and view the converted result.

## 2. Objective

The objective of this project is to develop a program that accepts temperature input and allows users to choose the conversion direction between Fahrenheit and Celsius.

## 3. Features

- Convert Celsius to Fahrenheit.
- Convert Fahrenheit to Celsius.
- Accept decimal temperature values.
- Display results up to two decimal places.
- Validate menu choices.
- Handle invalid temperature input.

## 4. Technologies Used

- Programming Language: Java
- IDE: IntelliJ IDEA
- JDK: Java Development Kit 25
- Interface: Console-based

## 5. Conversion Formulas

**Celsius to Fahrenheit**

Fahrenheit = (Celsius × 9/5) + 32

**Fahrenheit to Celsius**

Celsius = (Fahrenheit − 32) × 5/9

## 6. Java Concepts Used

- Classes and Objects
- Scanner Class
- Conditional Statements
- Variables and Data Types
- Arithmetic Operations
- Input Validation
- printf() Formatting

## 7. Project Structure

```text
Task4_TemperatureConverter/
│
├── src/
│   └── task4_temperatureconverter/
│       └── TemperatureConverter.java
│
├── Screenshots/
│   ├── 01_Celsius_to_Fahrenheit.png
│   ├── 02_Fahrenheit_to_Celsius.png
│   ├── 03_Invalid_Choice.png
│   └── 04_Source_Code.png
│
└── README.md
```

## 8. How to Run the Program

1. Open IntelliJ IDEA.
2. Open the Task4_TemperatureConverter project.
3. Navigate to the task4_temperatureconverter package.
4. Open TemperatureConverter.java.
5. Run the main() method.
6. Choose a conversion direction.
7. Enter the temperature.
8. View the converted result.

## 9. Testing

The following test cases were successfully completed:

| Test | Input | Expected Result |
|---|---|---|
| Celsius to Fahrenheit | 100 | 212.00 Fahrenheit |
| Fahrenheit to Celsius | 98.6 | 37.00 Celsius |
| Invalid choice | 5 | Invalid choice message |

## 10. Conclusion

The Temperature Converter project demonstrates how Java can be used to perform temperature conversions through a simple console application.

Through this project, I practised conditional statements, user input handling, arithmetic operations, and input validation.