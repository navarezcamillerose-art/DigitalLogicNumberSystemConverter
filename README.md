# Digital Logic Number System & Two's Complement Converter

**Name:** Camille Navarez  
**Course:** Programming Logic and Design  
**Project:** Individual Final Project

## About the Project

This project is a simple Java console program that converts numbers between Binary, Octal, Decimal, and Hexadecimal. It also includes a Two's Complement converter and an overflow checker for 8-bit and 16-bit signed numbers.

The user can choose a number system, enter a value, and select the bit width. The program will show the converted values, check if the number is within the allowed range, and display a table of nearby values.

I created this project to apply what I have learned in Java programming and understand more about how number systems work, especially in digital logic and computer engineering.

## What the Program Can Do

- Convert numbers between Binary, Octal, Decimal, and Hexadecimal.
- Display the Two's Complement representation of a number.
- Check if a number fits in an 8-bit or 16-bit signed range.
- Validate user input to avoid invalid values.
- Generate five nearby values using an array and display them in a formatted table.

## Java Files

The project contains two Java files:

- **Main.java** – Handles the menu, user input, and displays the results using Scanner.
- **NumberSystemConverter.java** – Contains the calculations, constructors, private attributes, getters, setters, and conversion methods. It does not use Scanner.

Both files work together to perform the conversions and calculations.

## OOP Concepts Used

I applied the following concepts in my project:

- **Encapsulation** – I used private attributes to protect the data.
- **Constructors** – I used default and parameterized constructors to initialize objects.
- **Getters and Setters** – These are used to access and validate the values.
- **Methods** – I separated the calculations into different methods to make the code organized and easier to understand.

## Formulas Used

**Number System Conversion**

Decimal value = Σ (digit × base^position)

**Signed Integer Range**

Minimum = -2^(n-1)

Maximum = 2^(n-1) - 1

Where `n` is the bit width.

**Overflow Checking**

A number is valid if it is between the minimum and maximum values of the selected bit width.

**Two's Complement**

For negative numbers:
1. Convert the positive value to binary.
2. Invert the bits.
3. Add 1.

## Sample Testing

These are some sample values that can be used to check the program:

| Input | Expected Result |
|---|---|
| Binary 1010 | Decimal 10 |
| Decimal 25 | Binary 11001 |
| Decimal -5 | 8-bit: 11111011 |
| Decimal 128 | 8-bit Overflow |
| Decimal 32768 | 16-bit Overflow |

## How to Run

1. Open the project in NetBeans.
2. Make sure both Java files are included in the same project and package.
3. Run `Main.java`.
4. Follow the instructions shown in the console.
5. Enter your chosen number system, value, and bit width.

## AI Disclosure

I used AI as a learning and assistance tool while developing this project. It helped me understand some Java concepts, organize parts of the code, and fix programming errors. I also used it as a guide in understanding the formulas and calculations.

I am responsible for reviewing the code, testing the program, and understanding how it works so I can explain it during the project defense.

## Repository Contents

```text
DigitalLogicNumberSystemConverter/
│
├── Main.java
├── NumberSystemConverter.java
└── README.md
```

**GitHub Repository:** [Paste your repository link here]
