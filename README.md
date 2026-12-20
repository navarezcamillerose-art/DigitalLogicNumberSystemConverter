# Digital Logic Number System & Two's Complement Converter

**NAVAREZ_FINALPROJECT**



This project is a simple Java console program that converts numbers between Binary, Octal, Decimal, and Hexadecimal. It also includes a Two's Complement converter and an overflow checker for 8-bit and 16-bit signed numbers.

The user can choose a number system, enter a value, and select the bit width. The program will show the converted values, check if the number is within the allowed range, and display a table of nearby values.

I created this project to apply what I have learned in Java programming and understand more about how number systems work, especially in digital logic and computer engineering.

## What the Program Can Do

- Convert numbers between Binary, Octal, Decimal, and Hexadecimal.
- Display the Two's Complement representation of a number.
- Check if a number fits in an 8-bit or 16-bit signed range.
- Validate user input to avoid invalid values.
- Generate five nearby values using an array and display them in a formatted table.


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
AI tools were used as assistance during the development of this project for understanding Java concepts, organizing code, explaining formulas, and troubleshooting programming errors. 

-Guidance in designing the NumberSystemConverter.java class, particularly in establishing its attributes, constructors, accessors, and computational operations.

-Support in developing the conversion procedures for Binary, Octal, Decimal, and Hexadecimal number systems.

-Guidance in utilizing Java's BigInteger class for number manipulation, base conversion, and fixed-width binary representation.

-Assistance in constructing the Two's Complement procedure for representing negative decimal values in 8-bit and 16-bit binary formats.

-Support in applying signed integer boundary calculations and establishing the conditions for detecting overflow.

-Guidance in creating input validation procedures to handle incorrect number formats, unsupported bases, empty entries, and invalid bit-width selections.

-Assistance in developing the parametric sweep feature through array manipulation and iteration to generate and display values surrounding the entered number.

-Support in refining the interaction between Main.java and NumberSystemConverter.java, including input processing and presentation of calculated results.

-Assistance in examining program behavior, locating logical inconsistencies, and improving the accuracy of conversion and validation operations.


